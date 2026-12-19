-- Migración V1.2.0: Agregar columnas de anulación a la tabla prestamo
ALTER TABLE prestamo
    ADD COLUMN motivo_anulacion VARCHAR(255) DEFAULT NULL AFTER estado,
    ADD COLUMN fecha_anulacion DATETIME DEFAULT NULL AFTER motivo_anulacion,
    ADD COLUMN id_usuario_anulacion INT DEFAULT NULL AFTER fecha_anulacion;

-- Llave foránea opcional hacia usuario para trazabilidad
ALTER TABLE prestamo
    ADD CONSTRAINT fk_prestamo_usuario_anulacion
        FOREIGN KEY (id_usuario_anulacion) REFERENCES usuario(id_usuario);

-- Registrar la migración en la tabla de control
INSERT IGNORE INTO historial_migraciones (version, descripcion, script_archivo)
VALUES ('1.2.0', 'Agregar motivo_anulacion, fecha_anulacion e id_usuario_anulacion a prestamo', 'V1_2_0__agregar_campos_anulacion_prestamo.sql');