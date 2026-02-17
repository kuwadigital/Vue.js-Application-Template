# Makefile for Vue.js Application Template
SHELL := /bin/bash

OS=$(shell uname)

PROJECT_SRC= $(PWD)/project-data/app
PROJECT_SQL_FILE= $(PWD)/project-data/db
PROJECT_INFRASTRUCTURE= $(PWD)/docker

include $(shell find ${PROJECT_INFRASTRUCTURE} -maxdepth 1 -name '.env*' ! -name '*.dist' | sort -n )

USER_UID=$(shell id -u)
USER_GID=$(shell id -g)


# set docker build environment based on env variable DOCKER_BUILD_ENVIRONMENT
DOCKER_COMPOSE_FILES=-f ${PROJECT_INFRASTRUCTURE}/docker-compose.yml
ifeq (${DOCKER_BUILD_ENVIRONMENT},DEV)
    ifeq (${OS},Darwin)
        DOCKER_COMPOSE_FILES=-f ${PROJECT_INFRASTRUCTURE}/docker-compose.yml  -f ${PROJECT_INFRASTRUCTURE}/docker-compose.dev.yml -f ${PROJECT_INFRASTRUCTURE}/docker-compose.dev.macos.yml
    else
        DOCKER_COMPOSE_FILES=-f ${PROJECT_INFRASTRUCTURE}/docker-compose.yml  -f ${PROJECT_INFRASTRUCTURE}/docker-compose.dev.yml
    endif
else ifeq (${DOCKER_BUILD_ENVIRONMENT},PROD)
    DOCKER_COMPOSE_FILES=-f ${PROJECT_INFRASTRUCTURE}/docker-compose.yml
else ifeq (${DOCKER_BUILD_ENVIRONMENT},JENKINS)
    DOCKER_COMPOSE_FILES=-f ${PROJECT_INFRASTRUCTURE}/docker-compose.yml -f ${PROJECT_INFRASTRUCTURE}/docker-compose.jenkins.yml
endif


help:
	@tabs 4
	@echo ""
	@echo ""
	@echo "usage: make COMMAND"
	@echo ""
	@echo "Application commands:"
	@echo "====================="
	@echo "  app-build-start			Create, start the docker containers and load the application dependencies and database."
	@echo "  app-destroy				Destroy the docker containers and delete the application dependencies."
	@echo "  app-rebuild-start			Execute app-destroy and app-build-start."
	@echo "  app-start					Start the docker containers and update the application dependencies."
	@echo "  app-stop					Stop the docker containers."
	@echo "  app-restart				Execute app-stop and app-start."
	@echo "  app-logs					Show logs of your application."
	@echo "  app-db-import				Import dev-data from SQL-File into the database."
	@echo "  app-db-export				Export dev-data from database into SQL-File."
	@echo "  app-component-init			Load the application dependencies."
	@echo "  app-component-clean		Delete the application dependencies."
	@echo "  app-component-recreate		Execute app-component-clean and app-component-init"
	@echo "  app-component-update		Update the application dependencies."
	@echo "  app-assets-init			Build application assets."
	@echo "  app-assets-clean			Delete the application assets."
	@echo "  app-assets-recreate		Execute app-assets-clean and app-assets-init"
	@echo "  app-clear-cache			Clear cache of your application."
	@echo "  app-cli					Run application command inside of web container: make app-cli param=\"help\"."
	@echo "  app-shell					Login into the web container"
	@echo "  app-codestyle				Run code style check"
	@echo "  app-functionaltest			Run app funcational test"
	@echo "  app-build-package-prod		Build application for prod system"
	@echo ""
	@echo ""
	@echo "Apache service:"
	@echo "====================="
	@echo "  apache-shell				Login into the docker container."
	@echo "  apache-logs				Show logs of apache service."
	@echo "  apache-cron-logs           Show logs of cronjob."
	@echo ""
	@echo ""
	@echo "Nodejs service:"
	@echo "====================="
	@echo "  nodejs-shell				Login into the docker container."
	@echo "  nodejs-logs				Show logs of apache service."
	@echo ""
	@echo ""
	@echo "JavaJRE service:"
	@echo "====================="
	@echo "  javajre-shell				Login into the docker container."
	@echo "  javajre-logs				Show logs of apache service."
	@echo ""
	@echo ""
	@echo "MacOS magicsync service:"
	@echo "====================="
	@echo "  macos-magicsync-start      Start docker containers for syncing."
	@echo "  macos-magicsync-stop       Stop docker containers for syncing."
	@echo "  macos-magicsync-clean      Destroy docker containers for syncing."
	@echo "  macos-magicsync-sync       Execute syncing processes."
	@echo "  macos-magicsync-logs       Prints last 100 lines of daemon log. Only for use with docker-sync started in background."
	@echo ""
	@echo ""
	@echo "Docker commands:"
	@echo "====================="
	@echo "  docker-build-start			Create and start the docker containers."
	@echo "  docker-destroy				Destroy the docker containers."
	@echo "  docker-rebuild-start		Execute docker-destroy and docker-build-start."
	@echo "  docker-start				Start the docker containers."
	@echo "  docker-stop				Stop the docker containers."
	@echo "  docker-restart				Execute docker-stop and docker-start."
	@echo "  docker-container-restart	Restart single docker container: make docker-container-restart container=docker-container-name"
	@echo "  docker-status				Show running status of the docker containers."
	@echo "  docker-logs				Show logs of the docker containers."
	@echo "  docker-container-logs		Show logs of the docker given container: make docker-container-logs container=\"docker-container-name\""
	@echo "  docker-cli					Execute a bash command on the given container: make docker-cli container=\"docker-container-name\" command=\"ls -la\""
	@echo "  docker-cli-root			Execute a bash command as root on the given container: make docker-cli container=\"docker-container-name\" command=\"ls -la\""
	@echo "  docker-config				Show docker container config"
	@echo ""


#####################
#### HELPER FUNCTION
#####################
create-init-folder:
	@if [ ! -d  "$(HOME)/.npm" ]; then mkdir $(HOME)/.npm; fi
	@if [ ! -d  "$(HOME)/.ssh" ]; then mkdir $(HOME)/.ssh; fi

macos-waiting-for-magicsync:
	@if [ "${OS}" == "Darwin" ]; then sleep ${MAGICSYNC_WAITINGTIME}; fi


macos-magicsync-start:
	@if [ "${OS}" == "Darwin" ]; then docker-sync start -c ${PROJECT_INFRASTRUCTURE}/docker-sync.yml; fi


macos-magicsync-stop:
	@if [ "${OS}" == "Darwin" ]; then docker-sync stop -c ${PROJECT_INFRASTRUCTURE}/docker-sync.yml; fi


macos-magicsync-clean:
	@if [ "${OS}" == "Darwin" ]; then docker-sync clean -c ${PROJECT_INFRASTRUCTURE}/docker-sync.yml; fi


macos-magicsync-sync:
	@if [ "${OS}" == "Darwin" ]; then docker-sync sync -c ${PROJECT_INFRASTRUCTURE}/docker-sync.yml; fi

macos-magicsync-list:
	@if [ "${OS}" == "Darwin" ]; then docker-sync list -c ${PROJECT_INFRASTRUCTURE}/docker-sync.yml; fi


macos-magicsync-logs:
	@if [ "${OS}" == "Darwin" ]; then docker-sync logs -c ${PROJECT_INFRASTRUCTURE}/docker-sync.yml; fi

####################################
### Pattern Library Application
####################################
app-build-start: docker-build-start app-component-init


app-destroy: docker-destroy app-component-clean


app-rebuild-start: app-destroy app-build-start


app-start: docker-start


app-stop: docker-stop


app-restart: app-stop app-start


app-logs:
	@docker-compose ${DOCKER_COMPOSE_FILES} logs -f ${NODEJS_SERVICE}


app-db-import: app-db-import-mysql


app-db-available-mysql:
	@echo "CHECK AVAILABILITY OF MYSQL-SERVICE ..."

	@while ! (docker-compose ${DOCKER_COMPOSE_FILES} exec -T ${MYSQL_SERVICE} mysql -u ${MYSQL_USER} -p${MYSQL_PASSWORD} --execute='show databases;'); do \
  		sleep 1; \
		WAIT=$$(($$WAIT + 1));  \
		echo  ">> Mysql service is not available - Waiting $${WAIT}s";  \
		if [ "$$WAIT" -gt 120 ]; then  \
			echo ">> Error: Timeout 120s by waiting for Mysql service";  \
			exit 1;  \
		fi  \
	done
	@echo ">> Mysql service is now available"
	@sleep 2;
	@echo
	@echo


app-db-import-mysql: app-db-available-mysql
	@echo "IMPORT MYSQL-DATABASE ..."
	@for dbName in ${MYSQL_DATABASE}; do  \
			if [ -f "${PROJECT_SQL_FILE}/$$dbName.sql" ]; then \
				echo ">> Import database ${PROJECT_SQL_FILE}/$$dbName.sql on ${MYSQL_SERVICE}"; \
				docker-compose ${DOCKER_COMPOSE_FILES} exec -T  ${MYSQL_SERVICE} sh -c "mysqldump -u${MYSQL_USER} -p${MYSQL_PASSWORD} --no-data --add-drop-table $$dbName | grep ^DROP | mysql --init-command='SET SESSION FOREIGN_KEY_CHECKS=0;' -u${MYSQL_USER} -p${MYSQL_PASSWORD} -v $$dbName";  \
				docker-compose ${DOCKER_COMPOSE_FILES} exec -T  ${MYSQL_SERVICE} mysql --init-command='SET SESSION FOREIGN_KEY_CHECKS=0;' -u root -p${MYSQL_ROOT_PASSWORD} --force $$dbName < "${PROJECT_SQL_FILE}/$$dbName.sql"; \
			fi \
	done
	@echo
	@echo ">> Import proccess is finished"
	@echo
	@echo


app-db-export: app-db-export-mysql


app-db-export-mysql: app-db-available-mysql
	@echo "EXPORT MYSQL-DATABASE ..."
	@for dbName in ${MYSQL_DATABASE}; do \
		docker-compose ${DOCKER_COMPOSE_FILES} exec -T  ${MYSQL_SERVICE} mysqldump --single-transaction -u${MYSQL_USER} -p${MYSQL_PASSWORD} $$dbName > "${PROJECT_SQL_FILE}/$$dbName.sql"; \
	done
	@echo ">> Export proccess is finished"
	@echo
	@echo


app-component-init:
	@echo "APP COMPONENT INITIALIZING ..."
	@docker-compose ${DOCKER_COMPOSE_FILES} exec -u ${USER_UID} -T ${NODEJS_SERVICE} npm install


app-component-clean:
	@echo "APP COMPONENT CLEANING ..."
	@FILES=( \
		"${PROJECT_SRC}/dist" \
		"${PROJECT_SRC}/node_modules" \
		); \
	for file in "$${FILES[@]}" ; do \
		echo "Deleting: $$file" ; \
		rm -rf $$file; \
	done
	@echo
	@echo


app-component-update:
	@echo "APP COMPONENT UPDATING ..."
	@docker-compose ${DOCKER_COMPOSE_FILES} exec -u ${USER_UID} -T ${NODEJS_SERVICE} npm update
	@echo
	@echo


app-component-recreate: app-component-clean app-component-init


app-assets-init:
	@echo "BUILDING ASSETS ..."
	@docker-compose ${DOCKER_COMPOSE_FILES} exec -u ${USER_UID} -T ${NODEJS_SERVICE} npm run build
	@echo
	@echo


app-assets-clean:
	@echo "So far there is no functionality here!"
	@echo
	@echo


app-clear-cache:


app-cli:
	@docker-compose ${DOCKER_COMPOSE_FILES} exec -u $(USER_UID) ${NODEJS_SERVICE} npm ${param}
	@echo
	@echo


app-shell:
	@docker-compose ${DOCKER_COMPOSE_FILES} exec -u $(USER_UID) ${NODEJS_SERVICE} $$SHELL
	@echo
	@echo


app-codestyle:
	@echo "RUNNING LINTER ..."
	@docker-compose ${DOCKER_COMPOSE_FILES} exec -u ${USER_UID} -T ${NODEJS_SERVICE} npm run lint
	@echo
	@echo


app-unittest:
	@echo "RUNNING UNIT TESTS ..."
	@docker-compose ${DOCKER_COMPOSE_FILES} exec -u ${USER_UID} -T ${NODEJS_SERVICE} npm run test:run
	@echo
	@echo


app-functionaltest:
	@echo "RUNNING TYPE CHECK ..."
	@docker-compose ${DOCKER_COMPOSE_FILES} exec -u ${USER_UID} -T ${NODEJS_SERVICE} npm run type-check
	@echo
	@echo


app-build-package-prod:
	@docker-compose ${DOCKER_COMPOSE_FILES} run -e START_PARAMETER=build-prod --rm ${NODEJS_SERVICE} project-entrypoint.sh
	sleep 4;
	@echo
	@echo


#####################
### APACHE SERVICE
#####################
apache-shell:
	@docker-compose ${DOCKER_COMPOSE_FILES} exec -u $(USER_UID) ${APACHE_SERVICE} $$SHELL
	@echo
	@echo


apache-logs:
	@docker-compose ${DOCKER_COMPOSE_FILES} exec -u ${USER_UID} -T ${APACHE_SERVICE} tail -f /var/log/supervisor/apache2.log
	@echo
	@echo


apache-cron-logs:
	@docker-compose ${DOCKER_COMPOSE_FILES} exec -u ${USER_UID} -T ${APACHE_SERVICE} tail -f /var/log/supervisor/cron/*.log


#####################
### NODEJS SERVICE
#####################
nodejs-shell:
	@docker-compose ${DOCKER_COMPOSE_FILES} exec -u $(USER_UID) ${NODEJS_SERVICE} $$SHELL
	@echo
	@echo


nodejs-logs:
	@docker-compose ${DOCKER_COMPOSE_FILES} logs -f ${NODEJS_SERVICE}
	@echo
	@echo


#####################
### DOCKER
#####################
docker-init:
	@if [ -z  $(shell docker ps -a -q) ]; then  \
		  echo "No docker container is running.";  \
	else  \
		  docker stop $(shell docker ps -a -q);  \
	fi


docker-build:
	@docker-compose ${DOCKER_COMPOSE_FILES} build


docker-build-start: create-init-folder docker-build docker-start


docker-destroy:
	@docker-compose ${DOCKER_COMPOSE_FILES} down --remove-orphans -v
	$(MAKE) macos-magicsync-clean


docker-images-destroy:
	@docker-compose ${DOCKER_COMPOSE_FILES} down --rmi all
	$(MAKE) macos-magicsync-clean


docker-rebuild-start: docker-destroy docker-build-start


docker-start: macos-magicsync-start
	@docker-compose ${DOCKER_COMPOSE_FILES} up -d


docker-stop:
	@docker-compose ${DOCKER_COMPOSE_FILES} stop
	$(MAKE) macos-magicsync-stop


docker-restart: docker-stop docker-start


docker-container-restart:
	@docker restart ${container}


docker-status:
	@docker ps
	@echo
	@echo '================================================='
	@echo 'DOCKER-SERVICE NAMES'
	@docker-compose ${DOCKER_COMPOSE_FILES} config --service


docker-logs:
	@docker-compose ${DOCKER_COMPOSE_FILES} logs -f


docker-container-logs:
	@docker logs -f $(container)
#	@docker-compose ${DOCKER_COMPOSE_FILES} logs -f ${service}


docker-cli:
	@docker exec -u $(USER_UID) -it $(container) ${command}
#	@docker-compose ${DOCKER_COMPOSE_FILES} exec -u $(USER_UID) -T ${service} ${command}


docker-cli-root:
	@docker exec -it $(container) ${command}
#	@docker-compose ${DOCKER_COMPOSE_FILES} exec -T ${service} ${command}


docker-config:
	@docker-compose ${DOCKER_COMPOSE_FILES} config


.PHONY: help

.EXPORT_ALL_VARIABLES:
