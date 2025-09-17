# Vue.js Application Template

> **Note :** Ce projet est un template générique. Vous devez remplacer toutes les valeurs marquées "YOUR-*" par vos propres informations avant utilisation.

## Getting Started
These instructions will get you a copy of the project up and running on your local machine for development and testing purposes. 
See deployment for notes on how to deploy the project on a live system.

Application URL in development environment:
 * http://localhost - Application (port configurable dans docker/.env.local) 

### Prerequisites
* docker
* docker-compose
* make
* [docker-sync](https://blog.kovah.de/en/2019/docker-sync/) (macOS only)

### Repository authentication (Optional)
If you are using a private repository, create an authentication file in your home folder
```bash
vim ~/.composer/auth.json

{
    "http-basic": {
        "YOUR-REPO-URL.com": {
            "username": "YOUR_USERNAME",
            "password": "YOUR_PASSWORD"
        }
    }
}

```
Set permission for the file ``~/.composer/auth.json``
```bash
chmod 0600 ~/.composer/auth.json
```

### Using Docker
#### Hostname definition

Put following lines  into /etc/hosts file 
```bash
127.0.0.1  YOUR-APP-NAME.local
```

#### Create local configuration file  (optional)
Create docker/.env.local files if you want to override default .env parameter (infrastructure and application) for your development environment 
```bash
cp docker/.env.local.dist docker/.env.local
```
Change docker exposed port
* To change exposed port number edit the variables ``*_EXPOSE`` in the file ``docker\.env.local``


#### Checking running dockercontainers 
Stop dockercontainers from other project before starting dockercontainers of this project, otherwise using ```docker/.env.local``` to change the exposed port. Use this command to show running dockercontainers and existing exposed port. 

**Notice:** one exposed port number can not using twice. 
```bash
docker ps
```

#### Starting docker and entering for installation 
Build the dockers and start application
```bash
make app-build-start
```

For more information about possible commands call
```bash
make help
```

### Development
#### Working with XDEBUG
* Activate enviroment variable **APACHE_XDEBUG_ENABLED=1** in the file docker/.env.local and restart the dockercontainers of this project
```bash
make app-restart
```
* Activate the PHP debug listener "Run -> Start Listening for PHP Debug Connections" in your PHPStorm 
* Install and activate XDEBUG Extension in your browser
    * Chrome XDebug Extension: [Xdebug helper](https://chrome.google.com/webstore/detail/xdebug-helper/eadndfjplgieldjbigjakmdgkmoaaaoc?hl=en)
    * Firefox XDebug Extension: [Xdebug helper](https://addons.mozilla.org/en-US/firefox/addon/xdebug-helper-for-firefox/)
* Activate debug option "Run -> Break at first line in PHP scripts"
* Reload the page in the browser and return to PhpStorm. In the Incoming Connection From <Debugging Engine> dialog, select the path mappings so that PhpStorm can map the remote files on the web server to the local files in your project. **Notice:** Choose the option "Manually choose local file or project" and click the button "Accept"
* Deactivate debug option "Run -> Break at first line in PHP scripts"
* Add additional debug path mappings
    * Open the debug settings "File -> Settings" and select "Languages & Frameworks -> PHP -> Servers" in the Settings dialog
    * Add following path mappings
        * project-data/app <=> /var/www/html

**Notice:** [more information for using xdebug with phpstorm](https://www.jetbrains.com/help/phpstorm/zero-configuration-debugging.html)



## Infrastructure for application
### Prod-Enviroment
* Apache2

### Dev-Enviroment
* Apache2
* Nodejs 10.15.1


## Deployment
###  Feature Branch Deployment
This jenkins pipeline is used to deyploy a feature branch to review environment.

1. Start the jenkins job "YOUR-APP-NAME-DFB-CI-Pipeline" via Jenkins Blue Ocean.
2. Select the feature branch to deploy. Notice: There is a timeout for 60s. If the timeout is over and to branch is selected, the job stops automatic. 
3. If Pipeline is finished, then click on the stage "deploy info" and open the entry "print message" to show the deployed url.
4. Go to browser and open the deployed url. 

### CI-Pipeline
1. todo.

### CD-Pipeline
1. todo.


## Configuration Required

### Variables à remplacer avant utilisation :

1. **Dans jenkins/parameters.yml :**
   - `YOUR-GITLAB-HOST.com` : votre serveur GitLab
   - `YOUR-USERNAME` : votre nom d'utilisateur GitLab
   - `YOUR-PROJECT` : nom de votre projet
   - `YOUR-APP-NAME` : nom de votre application
   - `YOUR-DOMAIN.com` : votre domaine
   - `YOUR-TELEGRAM-*-CHAT-ID` : vos IDs de chat Telegram
   - `YOUR-RANCHER-HOST.com` : votre serveur Rancher
   - `YOUR-DOCKER-REPO.com` : votre registre Docker
   - `YOUR-ORG` : votre organisation
   - `YOUR-NAMESPACE` : votre namespace Kubernetes
   - `YOUR-DEPLOYMENT-NAME` : nom de votre déploiement

2. **Dans project-data/app/src/components/Header.vue :**
   - `YOUR COMPANY NAME` : nom de votre entreprise
   - `Your Company Description` : description de votre entreprise
   - `Your Slogan Here` : votre slogan
   - Remplacer le placeholder du logo par votre propre logo

3. **Dans README.md :**
   - `YOUR-APP-NAME.local` : le nom local de votre application
   - `YOUR-REPO-URL.com` : l'URL de votre dépôt

4. **Dans .git/config :**
   - L'URL du dépôt Git a été mise à jour pour utiliser des placeholders

## Auteur

**Vermont Nandjou**
Email: kuwadigital2020@gmail.com

## FAQ
1. Problem with composer install or composer update (macOS only)
   * Set memory settings of docker to 8 GB under `preferences -> resources -> memory`
