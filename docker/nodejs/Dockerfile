ARG DOCKER_REPO_URL=registry.hub.docker.com/library
ARG DOCKERIMAGE=node:10.15.1-stretch
FROM $DOCKER_REPO_URL/$DOCKERIMAGE as PROD
ENV START_PARAMETER=build-prod

COPY project-entrypoint.sh /usr/local/bin/project-entrypoint.sh
RUN chmod 0755 /usr/local/bin/project-entrypoint.sh

CMD ["project-entrypoint.sh"]



FROM PROD as DEV
ENV START_PARAMETER=watcher

EXPOSE 8080