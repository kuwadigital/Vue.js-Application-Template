# Guide de Configuration - Template Vue.js

## Vue d'ensemble

Ce projet a été généricisé pour être utilisé comme template par tout développeur. Toutes les références spécifiques à des entreprises, utilisateurs ou projets particuliers ont été remplacées par des placeholders que vous devez personnaliser.

## Variables à personnaliser

### 1. Informations du projet

**Dans `project-data/app/package.json` :**
- `"name": "your-app-name"` → remplacer par le nom de votre application

**Dans `docker/.env` :**
- `COMPOSE_PROJECT_NAME=YOUR-APP-NAME` → nom de votre projet Docker
- `PRIVATE_DOCKER_REPO_URL=YOUR-DOCKER-REPO.com` → votre registre Docker privé
- `APACHE_CONTAINERNAME=web-YOUR-APP-NAME` → nom du conteneur Apache
- `NODEJS_CONTAINERNAME=nodejs-YOUR-APP-NAME` → nom du conteneur Node.js
- `MAGICSYNC_CONTAINERNAME=magicsync-YOUR-APP-NAME` → nom du conteneur MagicSync

### 2. Configuration Git et GitLab

**Dans `.git/config` :**
- `url = https://YOUR-GITLAB-HOST.com/YOUR-USERNAME/YOUR-PROJECT.git`

**Dans `jenkins/parameters.yml` :**
- `gitlabSourceRepoSshUrl: 'git@YOUR-GITLAB-HOST.com:YOUR-USERNAME/YOUR-PROJECT.git'`

**Dans `jenkins/ci-pipeline.jenkinsfile` :**
- `gitlabPipelineRepoSshUrl = 'git@YOUR-GITLAB-HOST.com:YOUR-USERNAME/YOUR-PROJECT.git'`

### 3. Configuration Jenkins et DevOps

**Dans `jenkins/parameters.yml` :**

**Général :**
- `nexusRepoUrl: 'https://your-nexus-repo.com/'` → votre serveur Nexus
- `name: 'YOUR-APP-NAME'` → nom de votre application

**Notifications :**
- `telegramDevOpsChatId: 'YOUR-TELEGRAM-DEV-CHAT-ID'` → ID du chat Telegram DevOps
- `telegramTeamChatId: 'YOUR-TELEGRAM-TEAM-CHAT-ID'` → ID du chat Telegram équipe

**Domaines et serveurs :**
- `applicationDomain: 'qat.YOUR-DOMAIN.com'` → domaine QAT
- `applicationDomain: 'uat.YOUR-DOMAIN.com'` → domaine UAT
- `applicationDomain: 'YOUR-DOMAIN.com'` → domaine production
- `serverPath: '/var/www/YOUR-DOMAIN/releases'` → chemin serveur
- `serverFailPath: '/var/www/YOUR-DOMAIN/releases-failed'` → chemin backup

**Infrastructure :**
- `rancherApiUrl: 'https://your-rancher.com'` → URL de votre serveur Rancher
- `deployBaseUrl: 'YOUR-RANCHER-HOST.com'` → domaine de base pour déploiement
- `nexusDockerRepoUrl: 'https://your-docker-repo.com'` → registre Docker Nexus
- `nexusDockerRepoRegistry: 'YOUR-DOCKER-REPO.com/YOUR-ORG'` → registre avec organisation

**Kubernetes :**
- `kubNamespace: 'YOUR-NAMESPACE'` → namespace Kubernetes
- `kubDeploymentName: 'YOUR-DEPLOYMENT-NAME'` → nom du déploiement
- `YOUR-APP-parameter.uat: './project-data/app/.env'` → configuration UAT
- `YOUR-APP-parameter.prod: './project-data/app/.env'` → configuration production

### 4. Interface utilisateur

**Dans `project-data/app/src/components/Header.vue` :**
- `src="https://via.placeholder.com/100x100/007bff/ffffff?text=YOUR-LOGO"` → remplacer par votre logo
- `<label>YOUR COMPANY NAME</label>` → nom de votre entreprise
- `<span>Your Company Description</span>` → description de votre entreprise
- `<span>Your Slogan Here.</span>` → votre slogan

### 5. Configuration locale

**Dans `README.md` :**
- `127.0.0.1  YOUR-APP-NAME.local` → nom local de votre application
- `"YOUR-REPO-URL.com"` → URL de votre dépôt
- `"YOUR-APP-NAME-DFB-CI-Pipeline"` → nom de votre pipeline Jenkins

## Instructions de démarrage

1. **Cloner le projet :**
   ```bash
   git clone https://YOUR-GITLAB-HOST.com/YOUR-USERNAME/YOUR-PROJECT.git
   cd YOUR-PROJECT
   ```

2. **Personnaliser toutes les variables :**
   - Utilisez un éditeur de texte pour remplacer toutes les occurrences de `YOUR-*` par vos valeurs
   - Ou utilisez une commande de remplacement global :
   ```bash
   find . -type f -name "*.yml" -o -name "*.md" -o -name "*.vue" -o -name "*.json" -o -name "*.env*" | xargs sed -i 's/YOUR-APP-NAME/mon-app/g'
   ```

3. **Configurer l'environnement Docker :**
   ```bash
   cp docker/.env.local.dist docker/.env.local
   # Éditer docker/.env.local avec vos paramètres spécifiques
   ```

4. **Ajouter le hostname local :**
   ```bash
   echo "127.0.0.1  mon-app.local" | sudo tee -a /etc/hosts
   ```

5. **Démarrer l'application :**
   ```bash
   make app-build-start
   ```

## Auteur

**Vermont Nandjou**
Email: kuwadigital2020@gmail.com

## Notes importantes

- Ce template a été nettoyé de toutes les références spécifiques à des entreprises tierces
- Toutes les URLs ont été remplacées par des placeholders explicites
- Les informations sensibles ont été supprimées
- Le projet est maintenant totalement générique et réutilisable

## Commandes utiles

- `make help` : afficher toutes les commandes disponibles
- `make app-restart` : redémarrer l'application
- `docker ps` : voir les conteneurs en cours d'exécution