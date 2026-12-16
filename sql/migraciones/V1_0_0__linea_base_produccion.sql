-- Línea base correspondiente a la versión v1.0.0 (Producción desde 25-08-2026)
-- Crea una tabla de auditoría de migraciones para saber qué versión tiene cada BD

CREATE TABLE IF NOT EXISTS historial_migraciones (
                                                     id_migracion INT AUTO_INCREMENT PRIMARY KEY,
                                                     version VARCHAR(20) NOT NULL UNIQUE,
    descripcion VARCHAR(200) NOT NULL,
    script_archivo VARCHAR(150) NOT NULL,
    fecha_aplicacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT IGNORE INTO historial_migraciones (version, descripcion, script_archivo)
VALUES ('1.0.0', 'Esquema base en produccion desde 25-08-2026', 'V1_0_0__linea_base_produccion.sql');