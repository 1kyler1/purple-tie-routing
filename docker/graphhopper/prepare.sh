#!/usr/bin/env bash
set -euo pipefail
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="${SCRIPT_DIR%/docker/graphhopper}"

# Prebuild the graph cache (CH) to speed up server starts
cd "$ROOT_DIR/docker"
docker compose run --rm graphhopper \
    /bin/bash -lc "graphhopper.sh import -c /data/config.yml"