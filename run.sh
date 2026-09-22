#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
mvn clean verify
exec java -jar target/bank-account-service-1.0.0.jar --server.port=8181
