#!/usr/bin/env bash

set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

if [ -z "${JAVA_HOME:-}" ]; then
  export JAVA_HOME="/Library/Java/JavaVirtualMachines/jdk-17.0.1.jdk/Contents/Home"
fi

if command -v mvn >/dev/null 2>&1; then
  MVN_BIN="mvn"
elif [ -x "${SCRIPT_DIR}/../tools/apache-maven-3.9.9/bin/mvn" ]; then
  MVN_BIN="${SCRIPT_DIR}/../tools/apache-maven-3.9.9/bin/mvn"
else
  echo "Maven not found. Install mvn or provide ../tools/apache-maven-3.9.9/bin/mvn." >&2
  exit 1
fi

"${MVN_BIN}" \
  -q \
  -f "${SCRIPT_DIR}/pom.xml" \
  install \
  -DskipTests

exec "${MVN_BIN}" \
  -q \
  -f "${SCRIPT_DIR}/demo/pom.xml" \
  exec:java
