-- Insertar Roles
INSERT INTO rol (nombre_rol, descripcion) VALUES ('ADMIN', 'Administrador del sistema');
INSERT INTO rol (nombre_rol, descripcion) VALUES ('SUPERVISOR', 'Supervisor de ventas');
INSERT INTO rol (nombre_rol, descripcion) VALUES ('EJECUTIVO', 'Ejecutivo de ventas');
INSERT INTO rol (nombre_rol, descripcion) VALUES ('BACKOFFICE', 'Gestión de desembolsos');
INSERT INTO rol (nombre_rol, descripcion) VALUES ('GERENCIA', 'Visualización de reportes y dashboard');

-- Insertar Configuración Inicial
INSERT INTO configuracion (clave, valor, descripcion) VALUES ('PORCENTAJE_COMISION', '3.5', 'Porcentaje base de comisión sobre el monto del préstamo');

-- Insertar Usuario Admin (password: admin123, cifrado con bcrypt)
INSERT INTO usuario (nombre, correo, password, rol_id, activo, created_at)
VALUES ('Admin TContakto', 'admin@tcontakto.com', '$2a$10$F6g/0.XQrjH9/6cv4WoaBO5xGEGjWBKjlSdJaHXlYDax0Nrjx7XAu', 1, 1, NOW());
