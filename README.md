# DevSecOps para desarrolladores Java — DatIACode

Material del alumno. Entrega 1: módulo 1 (30 minutos). Laboratorio local con datos ficticios. No desplegar ni exponer a Internet: la API base carece de autenticación.

## Preparación

1. Instala Docker con Compose, VS Code y la extensión Dev Containers.
2. Clona el repositorio:

   ```bash
   git clone https://github.com/jldatiacode/devsecops-java-training.git
   cd devsecops-java-training
   code .
   ```

3. En VS Code ejecuta **Dev Containers: Reopen in Container**.
4. Desde la terminal integrada del contenedor, ejecuta:

   ```bash
   bash scripts/check-environment.sh
   mvn -f securebank-api/pom.xml clean verify
   ```

   Esperado: tres clientes ficticios, tres pruebas correctas y BUILD SUCCESS.
5. Arranca la API en una terminal:

   ```bash
   mvn -f securebank-api/pom.xml spring-boot:run
   ```

   En otra terminal: `curl -i http://localhost:8080/api/health`.

## Material disponible

- [Módulo 1: DevSecOps y DORA](labs/01-devsecops-dora/manual.md).
- [Ficha de evaluación de seguridad](labs/01-devsecops-dora/ejemplos/ficha-evidencia.md).
- `securebank-api/requests.http`: peticiones del laboratorio.
- `securebank-api/target/site/jacoco/index.html`: informe de cobertura tras `clean verify`.

En el módulo 1 no se modifica código. El formador mostrará un informe SonarQube existente; para un análisis propio opcional utiliza `bash scripts/run-sonar.sh` con las credenciales de análisis asignadas individualmente. No compartas tokens ni contraseñas.

## Próximas entregas

Los demás módulos se incorporarán progresivamente. Para actualizar, desde la raíz y con los cambios locales guardados, ejecuta `git pull --ff-only origin main`. No publiques modificaciones ni credenciales. Mantén los puertos en acceso local.
