#!/usr/bin/env bash
set -euo pipefail
java -version
mvn -version
git --version
python3 --version
pre-commit --version
detect-secrets --version
pg_isready -h db -p 5432
PGPASSWORD="$DB_PASSWORD" psql -h db -U "$DB_USER" -d securebank -c 'SELECT count(*) FROM customers;'
echo 'Entorno base disponible.'
