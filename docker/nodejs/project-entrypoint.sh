#!/usr/bin/env sh

set -e

CMD=$START_PARAMETER

# Wait until package.json exists (timeout: 120s)
WAIT=0
while [ ! -f package.json ]; do
  sleep 1
  WAIT=$(($WAIT + 1))
  echo "Waiting for package.json: ${WAIT}s"
  if [ "$WAIT" -gt 120 ]; then
    echo "Error: Timeout waiting for package.json"
    exit 1
  fi
done

case "${CMD}" in

  "build-prod" )
    npm ci
    npm run build
    ;;

  "watcher" )
    npm install
    npm run dev -- --host 0.0.0.0
    ;;

  * )
    exec ${CMD} ${@:2}
    ;;

esac
