SHELL := /usr/bin/env bash

.PHONY: fetch prepare up smoke run-app

fetch:
	bash scripts/fetch_osm.sh

prepare:
	bash docker/graphhopper/prepare.sh

up:
	bash docker/graphhopper/run.sh

smoke:
	bash scripts/smoke_routes.sh

run-app:
	cd server && ./gradlew run