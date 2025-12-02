-- ==========================================
-- DATOS INICIALES PARA SPRING SECURITY
-- ==========================================

-- 1. CREAR ROLES (deben tener prefijo ROLE_)
INSERT INTO roles (nombre, descripcion) VALUES('ROLE_ADMIN','Administrador con acceso completo');
INSERT INTO roles (nombre, descripcion) VALUES('ROLE_VENDEDOR','Vendedor con acceso limitado');
INSERT INTO roles (nombre, descripcion) VALUES('ROLE_USER','Usuario con acceso básico');


-- 2. CREAR USUARIOS (contraseñas cifradas con BCrypt)
-- Contraseña para todos: "password" (sin el 1)
-- Hash BCrypt de "password": $2a$10$qTabdRk1nNa6fnERgAvwJ.wx..GJeRWDGxcWYuBR1cKll6ldpbv1y
INSERT INTO usuarios (rut, nombre, apellido, password, email, activo) VALUES('USR0001','Juan','Perez','$2a$10$qTabdRk1nNa6fnERgAvwJ.wx..GJeRWDGxcWYuBR1cKll6ldpbv1y','juan.perez@example.com',true);
INSERT INTO usuarios (rut, nombre, apellido, password, email, activo) VALUES('USR0002','Maria','Gomez','$2a$10$qTabdRk1nNa6fnERgAvwJ.wx..GJeRWDGxcWYuBR1cKll6ldpbv1y','maria.gomez@example.com',true);
INSERT INTO usuarios (rut, nombre, apellido, password, email, activo) VALUES('USR0003','Luis','Rodriguez','$2a$10$qTabdRk1nNa6fnERgAvwJ.wx..GJeRWDGxcWYuBR1cKll6ldpbv1y','luis.rodriguez@example.com',true);
INSERT INTO usuarios (rut, nombre, apellido, password, email, activo) VALUES('USR0004','Ana','Martinez','$2a$10$qTabdRk1nNa6fnERgAvwJ.wx..GJeRWDGxcWYuBR1cKll6ldpbv1y','ana.martinez@example.com',true);
INSERT INTO usuarios (rut, nombre, apellido, password, email, activo) VALUES('USR0005','Carlos','Sanchez','$2a$10$qTabdRk1nNa6fnERgAvwJ.wx..GJeRWDGxcWYuBR1cKll6ldpbv1y','carlos.sanchez@example.com',true);
INSERT INTO usuarios (rut, nombre, apellido, password, email, activo) VALUES('USR0006','Laura','Fernandez','$2a$10$qTabdRk1nNa6fnERgAvwJ.wx..GJeRWDGxcWYuBR1cKll6ldpbv1y','laura.fernandez@example.com',true);
INSERT INTO usuarios (rut, nombre, apellido, password, email, activo) VALUES('USR0007','Pedro','Lopez','$2a$10$qTabdRk1nNa6fnERgAvwJ.wx..GJeRWDGxcWYuBR1cKll6ldpbv1y','pedro.lopez@example.com',true);
INSERT INTO usuarios (rut, nombre, apellido, password, email, activo) VALUES('USR0008','Sofia','Diaz','$2a$10$qTabdRk1nNa6fnERgAvwJ.wx..GJeRWDGxcWYuBR1cKll6ldpbv1y','sofia.diaz@example.com',true);
INSERT INTO usuarios (rut, nombre, apellido, password, email, activo) VALUES('USR0009','Diego','Torres','$2a$10$qTabdRk1nNa6fnERgAvwJ.wx..GJeRWDGxcWYuBR1cKll6ldpbv1y','diego.torres@example.com',true);
INSERT INTO usuarios (rut, nombre, apellido, password, email, activo) VALUES('USR0010','Lucia','Ramirez','$2a$10$qTabdRk1nNa6fnERgAvwJ.wx..GJeRWDGxcWYuBR1cKll6ldpbv1y','lucia.ramirez@example.com',true);

-- 3. ASIGNAR ROLES A USUARIOS (tabla intermedia)
-- Usuario 1 (Juan) = ADMIN
INSERT INTO usuario_roles (usuario_id, rol_id) VALUES(1, 1);
-- Usuario 2 (Maria) = VENDEDOR
INSERT INTO usuario_roles (usuario_id, rol_id) VALUES(2, 2);
-- Usuario 3 (Luis) = VENDEDOR
INSERT INTO usuario_roles (usuario_id, rol_id) VALUES(3, 2);
-- Usuario 4 (Ana) = VENDEDOR
INSERT INTO usuario_roles (usuario_id, rol_id) VALUES(4, 2);
-- Usuario 5 (Carlos) = VENDEDOR
INSERT INTO usuario_roles (usuario_id, rol_id) VALUES(5, 2);
-- Usuario 6 (Laura) = ADMIN
INSERT INTO usuario_roles (usuario_id, rol_id) VALUES(6, 1);
-- Usuario 7 (Pedro) = VENDEDOR
INSERT INTO usuario_roles (usuario_id, rol_id) VALUES(7, 2);
-- Usuario 8 (Sofia) = VENDEDOR
INSERT INTO usuario_roles (usuario_id, rol_id) VALUES(8, 2);
-- Usuario 9 (Diego) = VENDEDOR
INSERT INTO usuario_roles (usuario_id, rol_id) VALUES(9, 2);
-- Usuario 10 (Lucia) = VENDEDOR
INSERT INTO usuario_roles (usuario_id, rol_id) VALUES(10, 2);
