ARG DOCKER_REPO_URL=registry.hub.docker.com/library
ARG DOCKERIMAGE=php:7.2.7-apache
FROM $DOCKER_REPO_URL/$DOCKERIMAGE as PROD

# add cronjob
ADD app-cron /etc/cron.d/app-cron

# Configure Apache2
ADD apache2-additional.conf /etc/apache2/sites-enabled/99-apache2-additional.conf
ADD php-additional.prod.ini /usr/local/etc/php/conf.d/98-php-additional.ini



FROM PROD as DEV
ADD php-additional.dev.ini /usr/local/etc/php/conf.d/99-php-additional.ini


FROM DEV as REVIEW
RUN rm -f /tmp/*.zip
COPY  dist/*.zip /tmp/
RUN unzip -qq /tmp/*.zip -d /var/www/html \
    && chown -R www-data:www-data /var/www/html
