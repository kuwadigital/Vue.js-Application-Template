# Configuration Guide

This project is a generic template. All environment-specific values use placeholders that must be replaced before deployment.

## Quick Setup

1. **Clone the repository**
2. **Replace all `YOUR-*` placeholders** using search-and-replace
3. **Configure Docker environment**
4. **Start the application**

## Placeholders Reference

### Application

| Placeholder | File(s) | Description |
|---|---|---|
| `your-app-name` | `project-data/app/package.json` | NPM package name |
| `Your App Name` | `project-data/app/index.html` | Browser tab title |

### Docker

| Placeholder | File(s) | Description |
|---|---|---|
| `YOUR-APP-NAME` | `docker/.env` | Docker Compose project name |
| `YOUR-DOCKER-REPO.com` | `docker/.env` | Private Docker registry URL |

### UI Branding

| Placeholder | File | Description |
|---|---|---|
| `YOUR COMPANY NAME` | `src/components/layout/AppHeader.vue` | Company name in header |
| `Your Company Description` | `src/components/layout/AppHeader.vue` | Company tagline |
| `Your Slogan Here.` | `src/components/layout/AppHeader.vue` | Company slogan |
| `YOUR-LOGO` | `src/components/layout/AppHeader.vue` | Logo image (replace placeholder URL) |

### CI/CD (Jenkins)

| Placeholder | File | Description |
|---|---|---|
| `YOUR-GITLAB-HOST.com` | `jenkins/parameters.yml` | GitLab server hostname |
| `YOUR-USERNAME` | `jenkins/parameters.yml` | GitLab username |
| `YOUR-PROJECT` | `jenkins/parameters.yml` | GitLab project name |
| `YOUR-DOMAIN.com` | `jenkins/parameters.yml` | Production domain |
| `YOUR-TELEGRAM-*-CHAT-ID` | `jenkins/parameters.yml` | Telegram notification chat IDs |
| `YOUR-RANCHER-HOST.com` | `jenkins/parameters.yml` | Rancher server hostname |
| `YOUR-DOCKER-REPO.com` | `jenkins/parameters.yml` | Docker registry URL |
| `YOUR-ORG` | `jenkins/parameters.yml` | Docker registry organization |
| `YOUR-NAMESPACE` | `jenkins/parameters.yml` | Kubernetes namespace |
| `YOUR-DEPLOYMENT-NAME` | `jenkins/parameters.yml` | Kubernetes deployment name |

### Local Development

| Placeholder | File | Description |
|---|---|---|
| `YOUR-APP-NAME.local` | `/etc/hosts` | Local hostname for Docker dev |
| `YOUR-REPO-URL.com` | `README.md` | Git repository URL |

## Bulk Replacement

To replace all occurrences of a placeholder at once:

```bash
# Example: Replace YOUR-APP-NAME with my-insurance-app
find . -type f \( -name "*.yml" -o -name "*.md" -o -name "*.vue" \
  -o -name "*.json" -o -name "*.ts" -o -name ".env*" \) \
  | xargs sed -i 's/YOUR-APP-NAME/my-insurance-app/g'
```

## Environment Files

| File | Purpose |
|---|---|
| `docker/.env` | Default Docker environment variables |
| `docker/.env.local` | Local overrides (not committed) |
| `docker/.env.local.dist` | Template for `.env.local` |

## Author

**Vermont Nandjou**
Email: kuwadigital2020@gmail.com
