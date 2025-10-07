#!/usr/bin/env bash
set -euo pipefail

# Default: California; override by passing a URL as arg 1
URL="${1:-https://download.geofabrik.de/north-america/us/california-latest.osm.pbf}"
mkdir -p data/osm
curl -L "$URL" -o data/osm/region.osm.pbf
sha256sum data/osm/region.osm.pbf || true
echo "Downloaded OSM → data/osm/region.osm.pbf"