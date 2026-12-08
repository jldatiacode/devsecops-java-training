-- Rol de aplicación deliberadamente limitado. Nunca usar estas claves fuera del laboratorio.
CREATE ROLE securebank_app LOGIN PASSWORD 'lab_app_only';
REVOKE CREATE ON SCHEMA public FROM PUBLIC;
GRANT USAGE ON SCHEMA public TO securebank_app;
GRANT SELECT, INSERT ON customers TO securebank_app;
GRANT SELECT ON accounts TO securebank_app;
GRANT USAGE, SELECT ON SEQUENCE customers_id_seq TO securebank_app;
