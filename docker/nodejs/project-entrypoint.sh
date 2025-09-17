#!/usr/bin/env sh

set -e

# $0 is a script name,
# $1, $2, $3 etc are passed arguments
# $1 is our command
CMD=$START_PARAMETER


# wait until file package.json exists.
# timeout is 120s
while [ ! -f package.json ]; do
  sleep 1;
  WAIT=$(($WAIT + 1));
  echo  "Wait until file package.json exist: " $WAIT;
  if [ "$WAIT" -gt 120 ]; then
    echo "Error: Timeout waiting for file package.json";
    exit 1;
  fi
done

case "${CMD}" in

  "build-prod" )
    yarn install --network-timeout 10000000
    yarn run build
    ;;

  "watcher" )
    yarn install --network-timeout 10000000
    yarn run start
    #tail -f /var/log/faillog
    ;;

   * )
    # Run custom command. Thanks to this line we can still use
    # "docker run our_image /bin/bash" and it will work
    exec ${CMD} ${@:2}
    ;;

esac
