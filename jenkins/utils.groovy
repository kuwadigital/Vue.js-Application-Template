#!/usr/bin/env groovy

/**
 *
 * Notice:
 * the variable "config" is already loaded and contains values, which are definied in parameters.yml
 *
 */



def buildStage() {
	// set environment variable for starting docker container
	sh "echo DOCKER_BUILD_ENVIRONMENT=JENKINS > ${config.general.dockerPath}/.env.jenkins"
	sh "echo COMPOSE_PROJECT_NAME=${env.JOB_NAME}_${env.BUILD_ID} >> ${config.general.dockerPath}/.env.jenkins"

	// start docker container to build application
	sh "make app-build-package-prod"

	// create zip artifact without app-configuration
	config.artifact.name = env.BUILD_TIMESTAMP + "_" + env.BUILD_ID

	// create zip artifact. use environment variable JSL_ARTIFACTFILEPATH for zip filename with path
	// or use environment variable JSL_ARTIFACTFILENAME for zip filename
	artifact.createZip(config.artifact.name, config.general.artifactBuildPath, config.general.sourcePath, config.artifact.files2Delete)

	// set artifact global parameter
	config.artifact.pathWithNameExtension = env.JSL_ARTIFACTFILEPATH
	config.artifact.nameExtension = env.JSL_ARTIFACTFILENAME
}




def preDeploymentStage(deploymentTarget, pipelineType){
	def deploymentTargetConfig = config[deploymentTarget]
	def sshConnectCommand = "ssh -p ${deploymentTargetConfig.deployServer.port} -o StrictHostKeyChecking=no ${deploymentTargetConfig.deployServer.deployUser}@${deploymentTargetConfig.deployServer.host}"


	sshagent(credentials : [config.general.devopsCredentialId]) {
		// create backup of current symlink
		sh "${sshConnectCommand} mv ${deploymentTargetConfig.deployServer.serverPath}/../current ${deploymentTargetConfig.deployServer.serverPath}/../current.prev"

		// activate maintenance webpage
		sh "${sshConnectCommand} ln -sfn app-data/wartung ${deploymentTargetConfig.deployServer.serverPath}/../current"
	}

	// only artifact for prod contains the right application configuration
	// otherwise (dev / stage) the application configuration have to update.
	if (!deploymentTarget.equals('prod')) {
		// load application configuration from config provider
		loadConfigFileForDeploymentEnv(deploymentTargetConfig.appConfigurations);

		// add application configuration in zip artifact
		artifactZipPathAbsolute = env.WORKSPACE + '/' + config.artifact.pathWithNameExtension
		artifact.updateZip(artifactZipPathAbsolute, config.general.sourcePath, deploymentTargetConfig.appConfigurationsArtifact)
	}


	if( (deploymentTarget.equals('uat') && pipelineType.equals('ci')) ) {

		// create artifact version from gitlab branch
		// (build id: 234 | gitlab branch: rc/v1.0.0 | artifact version: rc-v1.0.0-b234)
		artifactVersion = gitlabBranch.replaceAll('/','-') + '-b' + env.BUILD_ID

		// upload artifact into nexus repo, which is created in the build stage
		nexus.uploadMavenArtifact( config.general.nexusRepoCredentialId, config.general.nexusRepoUrl,
								config.artifact.repoName, config.application.group,
								config.application.name, artifactVersion,
								[
									[
										file: config.artifact.pathWithNameExtension,
										extension: config.artifact.fileExtension,
										classifier: config.artifact.classifier,
									]
								])
		// remove artifact after upload to nexus
		sh "rm -f ${config.artifact.pathWithNameExtension}"


		// download artifact from nexus
		config.artifact.version = artifactVersion
		config.artifact.name = env.BUILD_TIMESTAMP + "_" + artifactVersion
		config.artifact.nameExtension = config.artifact.name + '.' + config.artifact.fileExtension
		config.artifact.pathWithNameExtension = config.general.artifactBuildPath + '/' + config.artifact.nameExtension
		nexus.downloadMavenArtifact(  config.general.nexusRepoCredentialId, config.general.nexusRepoUrl,
										config.artifact.repoName, config.application.group,
										config.application.name, config.artifact.fileExtension,
										config.artifact.classifier, config.artifact.version,
										config.artifact.pathWithNameExtension )
	}



//	// create mysql dump files based on dbNameMap
//	withCredentials([usernamePassword(credentialsId: deploymentTargetConfig.database.credentialId, usernameVariable: 'DB_USERNAME', passwordVariable: 'DB_PASSWORD')]){
//		mysql.createBackup(deploymentTargetConfig.database.host,
//							env.DB_USERNAME, env.DB_PASSWORD,
//							deploymentTargetConfig.database.dbNameMap,
//							config.general.backupPathBeforeDeployment)
//	}

//	sshagent(credentials : [config.general.devopsCredentialId]) {
//		// copy database dump to current release folder
//		sh "scp -P ${deploymentTargetConfig.deployServer.port} -o StrictHostKeyChecking=no -r ${config.general.backupPathBeforeDeployment} ${deploymentTargetConfig.deployServer.deployUser}@${deploymentTargetConfig.deployServer.host}:${deploymentTargetConfig.deployServer.serverPath}/../current.prev/"
//
//		// backup config files (optional)
//		sh "${sshConnectCommand} tar --exclude=${deploymentTargetConfig.deployServer.serverPath}/../app-data/var/logs -zcf ${deploymentTargetConfig.deployServer.serverPath}/../current.prev/${config.general.backupPathBeforeDeployment}/config.tar.gz ${deploymentTargetConfig.deployServer.serverPath}/../app-data/var"
//	}
}




def preDeploymentStage2RancherKubernetes(deploymentTarget, pipelineType){
	def deploymentTargetConfig = config[deploymentTarget]

	// login to rancher
	withCredentials([usernamePassword(credentialsId: deploymentTargetConfig.deployServer.rancherCredentialId, usernameVariable: 'RANCHER_USERNAME', passwordVariable: 'RANCHER_TOKEN')]){
		rancher.loginViaCli(deploymentTargetConfig.deployServer.rancherApiUrl, env.RANCHER_TOKEN, deploymentTargetConfig.deployServer.rancherClusterId, deploymentTargetConfig.deployServer.rancherProjectId)
	}

	// create backup of current symlink
	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
								deploymentTargetConfig.deployServer.kubDeploymentName,
								"mv ${deploymentTargetConfig.deployServer.serverPath}/../current ${deploymentTargetConfig.deployServer.serverPath}/../current.prev")


	// activate maintenance webpage
	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
								deploymentTargetConfig.deployServer.kubDeploymentName,
								"ln -sfn app-data/wartung ${deploymentTargetConfig.deployServer.serverPath}/../current")

	// only artifact for prod contains the right application configuration
	// otherwise (dev / stage) the application configuration have to update.
	if (!deploymentTarget.equals('prod')) {
		// load application configuration from config provider
		loadConfigFileForDeploymentEnv(deploymentTargetConfig.appConfigurations);

		// add application configuration in zip artifact
		artifactZipPathAbsolute = env.WORKSPACE + '/' + config.artifact.pathWithNameExtension
		artifact.updateZip(artifactZipPathAbsolute, config.general.sourcePath, deploymentTargetConfig.appConfigurationsArtifact)
	}

	if( (deploymentTarget.equals('uat') && pipelineType.equals('ci')) ) {

		// create artifact version from gitlab branch
		// (build id: 234 | gitlab branch: rc/v1.0.0 | artifact version: rc-v1.0.0-b234)
		artifactVersion = gitlabBranch.replaceAll('/','-') + '-b' + env.BUILD_ID

		// upload artifact into nexus repo, which is created in the build stage
		nexus.uploadMavenArtifact( config.general.nexusRepoCredentialId, config.general.nexusRepoUrl,
								config.artifact.repoName, config.application.group,
								config.application.name, artifactVersion,
								[
									[
										file: config.artifact.pathWithNameExtension,
										extension: config.artifact.fileExtension,
										classifier: config.artifact.classifier,
									]
								])
		// remove artifact after upload to nexus
		sh "rm -f ${config.artifact.pathWithNameExtension}"


		// download artifact from nexus
		config.artifact.version = artifactVersion
		config.artifact.name = env.BUILD_TIMESTAMP + "_" + artifactVersion
		config.artifact.nameExtension = config.artifact.name + '.' + config.artifact.fileExtension
		config.artifact.pathWithNameExtension = config.general.artifactBuildPath + '/' + config.artifact.nameExtension
		nexus.downloadMavenArtifact(  config.general.nexusRepoCredentialId, config.general.nexusRepoUrl,
										config.artifact.repoName, config.application.group,
										config.application.name, config.artifact.fileExtension,
										config.artifact.classifier, config.artifact.version,
										config.artifact.pathWithNameExtension )
	}

// TODO: create routine to backup mariadb in kubernetes for deployment pipeline
//	// create mysql dump files based on dbNameMap
//	withCredentials([usernamePassword(credentialsId: deploymentTargetConfig.database.credentialId, usernameVariable: 'DB_USERNAME', passwordVariable: 'DB_PASSWORD')]){
//		mysql.createBackup(deploymentTargetConfig.database.host,
//							env.DB_USERNAME, env.DB_PASSWORD,
//							deploymentTargetConfig.database.dbNameMap,
//							config.general.backupPathBeforeDeployment)
//	}

//	// copy database dump to current release folder
//	rancher.uploadFilesInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
//										deploymentTargetConfig.deployServer.kubDeploymentName,
//										config.general.backupPathBeforeDeployment,
//										"${deploymentTargetConfig.deployServer.serverPath}/../current.prev/")


//	// backup config files (optional)
//	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
//								deploymentTargetConfig.deployServer.kubDeploymentName,
//								"tar --exclude=${deploymentTargetConfig.deployServer.serverPath}/../app-data/var/logs -zcf ${deploymentTargetConfig.deployServer.serverPath}/../current.prev/${config.general.backupPathBeforeDeployment}/config.tar.gz ${deploymentTargetConfig.deployServer.serverPath}/../app-data/var")

}




def deploymentStage(deploymentTarget) {
	def deploymentTargetConfig = config[deploymentTarget]
	def sshConnectCommand = "ssh -p ${deploymentTargetConfig.deployServer.port} -o StrictHostKeyChecking=no ${deploymentTargetConfig.deployServer.deployUser}@${deploymentTargetConfig.deployServer.host}"
	def clearOpCacheExec = "sudo /mnt/administration/scripts/deployment-tools/opcache-clear.sh ${deploymentTargetConfig.deployServer.phpExec} ${deploymentTargetConfig.deployServer.applicationDomain}  ${deploymentTargetConfig.deployServer.phpFpmSocketPath}"

	sshagent(credentials : [config.general.devopsCredentialId]) {
		// copy the zip artifact to the deployment target server
		sh "scp -P ${deploymentTargetConfig.deployServer.port} -o StrictHostKeyChecking=no ${config.artifact.pathWithNameExtension} ${deploymentTargetConfig.deployServer.deployUser}@${deploymentTargetConfig.deployServer.host}:${deploymentTargetConfig.deployServer.serverPath}"

		// unzip the zip artifact into the release folder
		sh "${sshConnectCommand}  unzip -qq ${deploymentTargetConfig.deployServer.serverPath}/${config.artifact.nameExtension} -d ${deploymentTargetConfig.deployServer.serverPath}/${config.artifact.name}"

		// remove the zip artifact
		sh "${sshConnectCommand}  rm -f ${deploymentTargetConfig.deployServer.serverPath}/${config.artifact.nameExtension}"

		// create symlink to the new release folder
		sh "${sshConnectCommand}  ln -sfn ../../../app-data/var/log ${deploymentTargetConfig.deployServer.serverPath}/${config.artifact.name}/var/log/"

		// clear OpCache
		sh "${sshConnectCommand}  '${clearOpCacheExec}' "
	}
}



def deploymentStage2RancherKubernetes(deploymentTarget) {
	def deploymentTargetConfig = config[deploymentTarget]

	// login to rancher
	withCredentials([usernamePassword(credentialsId: deploymentTargetConfig.deployServer.rancherCredentialId, usernameVariable: 'RANCHER_USERNAME', passwordVariable: 'RANCHER_TOKEN')]){
		rancher.loginViaCli(deploymentTargetConfig.deployServer.rancherApiUrl, env.RANCHER_TOKEN, deploymentTargetConfig.deployServer.rancherClusterId, deploymentTargetConfig.deployServer.rancherProjectId)
	}

	// copy the zip artifact to the kubernetes pod
	rancher.uploadFilesInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
										deploymentTargetConfig.deployServer.kubDeploymentName,
										config.artifact.pathWithNameExtension,
										deploymentTargetConfig.deployServer.serverPath+'/')

	// unzip the zip artifact into the release folder
	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
								deploymentTargetConfig.deployServer.kubDeploymentName,
								"unzip -qq ${deploymentTargetConfig.deployServer.serverPath}/${config.artifact.nameExtension} -d ${deploymentTargetConfig.deployServer.serverPath}/${config.artifact.name}")

	// remove the zip artifact
	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
								deploymentTargetConfig.deployServer.kubDeploymentName,
								"rm -f ${deploymentTargetConfig.deployServer.serverPath}/${config.artifact.nameExtension}")


	// create symlink to persistent data in new releaes folder
	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
								deploymentTargetConfig.deployServer.kubDeploymentName,
								"ln -s ../../../app-data/log ${deploymentTargetConfig.deployServer.serverPath}/${config.artifact.name}/var/log")

	// clear opcache
	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
								deploymentTargetConfig.deployServer.kubDeploymentName,
								"supervisorctl restart apache2")
}



def postDeploymentStage(deploymentTarget) {
	def deploymentTargetConfig = config[deploymentTarget]
	def sshConnectCommand = "ssh -p ${deploymentTargetConfig.deployServer.port} -o StrictHostKeyChecking=no ${deploymentTargetConfig.deployServer.deployUser}@${deploymentTargetConfig.deployServer.host}"

	sshagent(credentials : [config.general.devopsCredentialId]) {
		// execute app migration command
		sh "${sshConnectCommand} ${deploymentTargetConfig.deployServer.phpExec} ${deploymentTargetConfig.deployServer.serverPath}/${config.artifact.name}/bin/console doctrine:migrations:migrate --no-interaction"

		// set permission
		sh "${sshConnectCommand} chown ${deploymentTargetConfig.deployServer.webspaceUser}:${deploymentTargetConfig.deployServer.webspaceGroup} -R ${deploymentTargetConfig.deployServer.serverPath}/${config.artifact.name}"

//		// execute smoke test
//		sh "${sshConnectCommand} ${deploymentTargetConfig.deployServer.phpExec} ${deploymentTargetConfig.deployServer.serverPath}/${config.artifact.name}/bin/console monitor:health"

		// delete old releases and keep the latest three releases
		sh "${sshConnectCommand} 'ls -d -t1 ${deploymentTargetConfig.deployServer.serverPath}/* | tail -n +\$((${deploymentTargetConfig.deployServer.numberOfKeepingOldReleases}+1)) | xargs rm -rf' "

		// change current symlink
		sh "${sshConnectCommand} ln -sfn releases/${config.artifact.name} ${deploymentTargetConfig.deployServer.serverPath}/../current"

	}
}





def postDeploymentStage2RancherKubernetes(deploymentTarget) {
	def deploymentTargetConfig = config[deploymentTarget]

	// login to rancher
	withCredentials([usernamePassword(credentialsId: deploymentTargetConfig.deployServer.rancherCredentialId, usernameVariable: 'RANCHER_USERNAME', passwordVariable: 'RANCHER_TOKEN')]){
		rancher.loginViaCli(deploymentTargetConfig.deployServer.rancherApiUrl, env.RANCHER_TOKEN, deploymentTargetConfig.deployServer.rancherClusterId, deploymentTargetConfig.deployServer.rancherProjectId)
	}

	// execute app migration command
	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
								deploymentTargetConfig.deployServer.kubDeploymentName,
								"${deploymentTargetConfig.deployServer.phpExec} ${deploymentTargetConfig.deployServer.serverPath}/${config.artifact.name}/bin/console doctrine:migrations:migrate --allow-no-migration --no-interaction")

	// set permission
	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
								deploymentTargetConfig.deployServer.kubDeploymentName,
								"chown ${deploymentTargetConfig.deployServer.webspaceUser}:${deploymentTargetConfig.deployServer.webspaceGroup} -R ${deploymentTargetConfig.deployServer.serverPath}/${config.artifact.name}")

//	// execute smoke test
//	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
//								deploymentTargetConfig.deployServer.kubDeploymentName,
//								"${deploymentTargetConfig.deployServer.phpExec} ${deploymentTargetConfig.deployServer.serverPath}/${config.artifact.name}/bin/console monitor:health")

	// delete old releases and keep the latest three releases
	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
								deploymentTargetConfig.deployServer.kubDeploymentName,
								"sh -c \"ls -d -t1 ${deploymentTargetConfig.deployServer.serverPath}/* | tail -n +\$((${deploymentTargetConfig.deployServer.numberOfKeepingOldReleases}+1)) | xargs rm -rf\" ")

	// create symlink to the new release folder
	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
								deploymentTargetConfig.deployServer.kubDeploymentName,
								"ln -sfn releases/${config.artifact.name} ${deploymentTargetConfig.deployServer.serverPath}/../current")
}




def rollbackDeploymentFailedByPostDeploymentStage(deploymentTarget) {
	def deploymentTargetConfig = config[deploymentTarget]
	def sshConnectCommand = "ssh -p ${deploymentTargetConfig.deployServer.port} -o StrictHostKeyChecking=no ${deploymentTargetConfig.deployServer.deployUser}@${deploymentTargetConfig.deployServer.host}"

//	// restore database from created dump file in pre-deployment stage
//	withCredentials([usernamePassword(credentialsId: deploymentTargetConfig.database.credentialId, usernameVariable: 'DB_USERNAME', passwordVariable: 'DB_PASSWORD')]){
//		mysql.restoreDatabase(deploymentTargetConfig.database.host,
//								env.DB_USERNAME, env.DB_PASSWORD,
//								deploymentTargetConfig.database.dbNameMap,
//								config.general.backupPathBeforeDeployment)
//	}


//	sshagent(credentials : ["${env.devopsCredentialId}"]) {
//		// restore config files
//		sh "${sshConnectCommand} tar -xf ${deploymentTargetConfig.deployServer.serverPath}/../current.prev/${config.general.backupPathBeforeDeployment}/config.tar.gz -C ${deploymentTargetConfig.deployServer.serverPath}/../current.prev/${config.general.backupPathBeforeDeployment}"
//		sh "${sshConnectCommand} mv ${deploymentTargetConfig.deployServer.serverPath}/../app-data/var/logs  ${deploymentTargetConfig.deployServer.serverPath}/../current.prev/${config.general.backupPathBeforeDeployment}/app-data/var/"
//		sh "${sshConnectCommand} rm -rf ${deploymentTargetConfig.deployServer.serverPath}/../app-data/var"
//		sh "${sshConnectCommand} mv ${deploymentTargetConfig.deployServer.serverPath}/../current.prev/${config.general.backupPathBeforeDeployment}/app-data/var ${deploymentTargetConfig.deployServer.serverPath}/../app-data/"
//	}
}




def rollbackDeploymentFailedByPostDeploymentStage2RancherKubernetes(deploymentTarget) {
	def deploymentTargetConfig = config[deploymentTarget]

//	// restore database from created dump file in pre-deployment stage
//	withCredentials([usernamePassword(credentialsId: deploymentTargetConfig.database.credentialId, usernameVariable: 'DB_USERNAME', passwordVariable: 'DB_PASSWORD')]){
//		mysql.restoreDatabase(deploymentTargetConfig.database.host,
//								env.DB_USERNAME, env.DB_PASSWORD,
//								deploymentTargetConfig.database.dbNameMap,
//								config.general.backupPathBeforeDeployment)
//	}


//	// login to rancher
//	withCredentials([usernamePassword(credentialsId: deploymentTargetConfig.deployServer.rancherCredentialId, usernameVariable: 'RANCHER_USERNAME', passwordVariable: 'RANCHER_TOKEN')]){
//		rancher.loginViaCli(deploymentTargetConfig.deployServer.rancherApiUrl, env.RANCHER_TOKEN, deploymentTargetConfig.deployServer.rancherClusterId, deploymentTargetConfig.deployServer.rancherProjectId)
//	}

//	// restore config files
//	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
//									deploymentTargetConfig.deployServer.kubDeploymentName,
//									"tar -xf ${deploymentTargetConfig.deployServer.serverPath}/../current.prev/${config.general.backupPathBeforeDeployment}/config.tar.gz -C ${deploymentTargetConfig.deployServer.serverPath}/../current.prev/${config.general.backupPathBeforeDeployment}")
//	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
//									deploymentTargetConfig.deployServer.kubDeploymentName,
//									"mv ${deploymentTargetConfig.deployServer.serverPath}/../app-data/var/logs  ${deploymentTargetConfig.deployServer.serverPath}/../current.prev/${config.general.backupPathBeforeDeployment}/app-data/var/")
//	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
//									deploymentTargetConfig.deployServer.kubDeploymentName,
//									"rm -rf ${deploymentTargetConfig.deployServer.serverPath}/../app-data/var")
//	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
//									deploymentTargetConfig.deployServer.kubDeploymentName,
//									"mv ${deploymentTargetConfig.deployServer.serverPath}/../current.prev/${config.general.backupPathBeforeDeployment}/app-data/var ${deploymentTargetConfig.deployServer.serverPath}/../app-data/")
}





def rollbackDeploymentFailedByCompleteDeployment(deploymentTarget) {
	def deploymentTargetConfig = config[deploymentTarget]
	def sshConnectCommand = "ssh -p ${deploymentTargetConfig.deployServer.port} -o StrictHostKeyChecking=no ${deploymentTargetConfig.deployServer.deployUser}@${deploymentTargetConfig.deployServer.host}"

	sshagent(credentials : [config.general.devopsCredentialId]) {
		// remove symlink to maintenance webpage
		sh "${sshConnectCommand} \"[ -L ${deploymentTargetConfig.deployServer.serverPath}/../current.prev ] && rm -f ${deploymentTargetConfig.deployServer.serverPath}/../current\" "

		// restore symlink backup
		sh "${sshConnectCommand} \"[ -L ${deploymentTargetConfig.deployServer.serverPath}/../current.prev ] && mv ${deploymentTargetConfig.deployServer.serverPath}/../current.prev ${deploymentTargetConfig.deployServer.serverPath}/../current\" "

		// move failed deployment source code
		sh "${sshConnectCommand} mv ${deploymentTargetConfig.deployServer.serverPath}/${config.artifact.name}* ${deploymentTargetConfig.deployServer.serverFailPath}"
	}
}





def rollbackDeploymentFailedByCompleteDeployment2RancherKubernetes(deploymentTarget) {
	def deploymentTargetConfig = config[deploymentTarget]

	// login to rancher
	withCredentials([usernamePassword(credentialsId: deploymentTargetConfig.deployServer.rancherCredentialId, usernameVariable: 'RANCHER_USERNAME', passwordVariable: 'RANCHER_TOKEN')]){
		rancher.loginViaCli(deploymentTargetConfig.deployServer.rancherApiUrl, env.RANCHER_TOKEN, deploymentTargetConfig.deployServer.rancherClusterId, deploymentTargetConfig.deployServer.rancherProjectId)
	}

	// remove symlink to maintenance webpage
	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
								deploymentTargetConfig.deployServer.kubDeploymentName,
								"sh -c \"[ -L ${deploymentTargetConfig.deployServer.serverPath}/../current.prev ] && rm -f ${deploymentTargetConfig.deployServer.serverPath}/../current\" ")

	// restore symlink backup
	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
								deploymentTargetConfig.deployServer.kubDeploymentName,
								"sh -c \"[ -L ${deploymentTargetConfig.deployServer.serverPath}/../current.prev ] && mv ${deploymentTargetConfig.deployServer.serverPath}/../current.prev ${deploymentTargetConfig.deployServer.serverPath}/../current\" ")

	// move failed deployment source code
	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
								deploymentTargetConfig.deployServer.kubDeploymentName,
								"mv ${deploymentTargetConfig.deployServer.serverPath}/${config.artifact.name}* ${deploymentTargetConfig.deployServer.serverFailPath}")
}



def completeDeploymentSuccess(deploymentTarget) {
	def deploymentTargetConfig = config[deploymentTarget]
	def sshConnectCommand = "ssh -p ${deploymentTargetConfig.deployServer.port} -o StrictHostKeyChecking=no ${deploymentTargetConfig.deployServer.deployUser}@${deploymentTargetConfig.deployServer.host}"

	sshagent(credentials : [config.general.devopsCredentialId]) {
		// remove current symlink backup
		sh "${sshConnectCommand} rm -f ${deploymentTargetConfig.deployServer.serverPath}/../current.prev"
	}
}





def completeDeploymentSuccess2RancherKubernetes(deploymentTarget) {
	def deploymentTargetConfig = config[deploymentTarget]

	// login to rancher
	withCredentials([usernamePassword(credentialsId: deploymentTargetConfig.deployServer.rancherCredentialId, usernameVariable: 'RANCHER_USERNAME', passwordVariable: 'RANCHER_TOKEN')]){
		rancher.loginViaCli(deploymentTargetConfig.deployServer.rancherApiUrl, env.RANCHER_TOKEN, deploymentTargetConfig.deployServer.rancherClusterId, deploymentTargetConfig.deployServer.rancherProjectId)
	}

	// remove symlink to maintenance webpage
	rancher.execCmdInPodViaCli(deploymentTargetConfig.deployServer.kubNamespace,
								deploymentTargetConfig.deployServer.kubDeploymentName,
								"rm -f ${deploymentTargetConfig.deployServer.serverPath}/../current.prev")
}






def createReleaseArtifactStage(deploymentTarget, fromLatestRc) {
	def deploymentTargetConfig = config[deploymentTarget]

	// get tag name of current commit. use enviroment variable JSL_GITTAGNAME
	gitTagName()
	config.artifact.name = env.JSL_GITTAGNAME
	config.artifact.version = env.JSL_GITTAGNAME


	if(fromLatestRc) {
		// git tag: v1.0.0 | rcBaseVersion: rc-v1.0.0*
		rcBaseVersion = 'rc-' + config.artifact.version + '*'

		// artifactname: v1.0.0.zip
		config.artifact.nameExtension = config.artifact.name + '.' + config.artifact.fileExtension

		// path: ./tmp/v1.0.0.zip
		config.artifact.pathWithNameExtension = config.general.artifactBuildPath + '/' + config.artifact.nameExtension


		// download lastest rc release
		nexus.downloadMavenLastestRcArtifact(config.general.nexusRepoCredentialId, config.general.nexusRepoUrl,
												config.artifact.repoName, config.application.group,
												config.application.name, config.artifact.fileExtension,
												rcBaseVersion, config.artifact.pathWithNameExtension)
    }


	// load application configuration from config provider
	loadConfigFileForDeploymentEnv(deploymentTargetConfig.appConfigurations);

	// add application configuration in zip artifact
	artifactZipPathAbsolute = env.WORKSPACE + '/' + config.artifact.pathWithNameExtension
	artifact.updateZip(artifactZipPathAbsolute, config.general.sourcePath, deploymentTargetConfig.appConfigurationsArtifact)

	// upload artifact into nexus repo
	nexus.uploadMavenArtifact( config.general.nexusRepoCredentialId, config.general.nexusRepoUrl,
							config.artifact.repoName, config.application.group,
							config.application.name, config.artifact.name,
							[
								[
									file: config.artifact.pathWithNameExtension,
									extension: config.artifact.fileExtension,
									classifier: config.artifact.classifier,
								]
							])
}


return this
