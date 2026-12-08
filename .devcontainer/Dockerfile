FROM mcr.microsoft.com/devcontainers/java:1-21-bookworm
USER root

# Yarn no se utiliza en este laboratorio Java. Retiramos su fuente APT
# heredada sin desactivar la verificación de firmas de los demás repositorios.
RUN rm -f /etc/apt/sources.list.d/yarn*.list /etc/apt/sources.list.d/yarn*.sources \
    && apt-get update \
    && apt-get install -y --no-install-recommends maven postgresql-client python3-venv curl \
    && rm -rf /var/lib/apt/lists/*

RUN python3 -m venv /opt/security-tools && /opt/security-tools/bin/pip install --no-cache-dir pre-commit==4.3.0 detect-secrets==1.5.0
ENV PATH="/opt/security-tools/bin:${PATH}"
USER vscode
