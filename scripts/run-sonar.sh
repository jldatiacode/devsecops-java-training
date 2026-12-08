#!/usr/bin/env bash
# Ejecutar con bash scripts/run-sonar.sh desde el Dev Container.
set -euo pipefail
ROOT="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)"
export SONAR_HOST_URL="${SONAR_HOST_URL:-https://sonar.datiacode.com}"
if [[ -z "${SONAR_PROJECT_KEY:-}" ]]; then
  read -r -p "Clave del proyecto SonarQube: " SONAR_PROJECT_KEY
fi
if [[ -z "${SONAR_PROJECT_NAME:-}" ]]; then
  read -r -p "Nombre del proyecto asignado (tal como se creó): " SONAR_PROJECT_NAME
fi
if [[ -z "${SONAR_TOKEN:-}" ]]; then
  read -rs -p "Token de análisis del alumno: " SONAR_TOKEN
  echo
fi
: "${SONAR_PROJECT_KEY:?Clave obligatoria}"
: "${SONAR_PROJECT_NAME:?Nombre obligatorio}"
: "${SONAR_TOKEN:?Token obligatorio}"
[[ "$SONAR_HOST_URL" == https://* ]] || { echo "Se requiere HTTPS" >&2; exit 1; }
export SONAR_TOKEN
mvn -B -f "$ROOT/securebank-api/pom.xml" clean verify \
  org.sonarsource.scanner.maven:sonar-maven-plugin:5.9.0.7382:sonar \
  -Dsonar.projectKey="$SONAR_PROJECT_KEY" \
  -Dsonar.projectName="$SONAR_PROJECT_NAME" \
  -Dsonar.host.url="$SONAR_HOST_URL"
