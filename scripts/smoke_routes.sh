#!/usr/bin/env bash
set -euo pipefail
BASE="${1:-http://localhost:8989}"

curl -fsS "$BASE/health" >/dev/null
curl -fsS "$BASE/route?profile=car&points=37.7749,-122.4194&points=37.8044,-122.2712&points_encoded=false" >/dev/null

echo "GraphHopper smoke OK"