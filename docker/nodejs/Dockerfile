ARG DOCKER_REPO_URL=registry.hub.docker.com/library
ARG DOCKERIMAGE=node:22-slim
FROM $DOCKER_REPO_URL/$DOCKERIMAGE AS prod
ENV START_PARAMETER=build-prod

COPY project-entrypoint.sh /usr/local/bin/project-entrypoint.sh
RUN chmod 0755 /usr/local/bin/project-entrypoint.sh

CMD ["project-entrypoint.sh"]


FROM prod AS dev
ENV START_PARAMETER=watcher

EXPOSE 5173
