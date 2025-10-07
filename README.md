# PurpleTie Routing

A minimal starter for building PurpleTie's daily driver maps using:

- **GraphHopper** (routing engine + HTTP server)
- **jsprit** (VRP/TSP optimizer)
- Java 21 (Temurin) + Gradle

## Quickstart

### 1) Prereqs
- Docker + Docker Compose
- JDK 21 for the `server/` app

### 2) Get OSM data
```bash
make fetch # or: bash scripts/fetch_osm.sh https://download.geofabrik.de/north-america/us/california-latest.osm.pbf