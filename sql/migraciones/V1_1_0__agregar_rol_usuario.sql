-- Migración V1.1.0: Agregar columna rol a la tabla usuario
-- Permite diferenciar permisos entre ADMIN y EMPLEADO

ALTER TABLE usuario
    ADD COLUMN rol VARCHAR(20) NOT NULL DEFAULT 'EMPLEADO' AFTER correo;

-- Asignar rol ADMIN a las cuentas principales existentes
UPDATE usuario
SET rol = 'ADMIN'
WHERE usuario IN ('admin', 'elronny');

-- Restricción opcional de integridad (MySQL 8+)
ALTER TABLE usuario
    ADD CONSTRAINT chk_usuario_rol CHECK (rol IN ('ADMIN', 'EMPLEADO'));

-- Registrar la migración en la tabla de control
INSERT IGNORE INTO historial_migraciones (version, descripcion, script_archivo)
VALUES ('1.1.0', 'Agregar columna rol (ADMIN, EMPLEADO) a tabla usuario', 'V1_1_0__agregar_rol_usuario.sql');