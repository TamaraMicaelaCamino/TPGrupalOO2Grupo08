-- =====================================================================
-- EPICENTRO GOURMET - DATOS DE PRUEBA PARA DICIEMBRE DE 2026
--
-- Ejecutar una vez en un esquema epicentro_gourmet vacío, con las
-- tablas ya creadas por Hibernate. Los INSERT usan IDs fijos.
-- Se conservan los usuarios de prueba y la contraseña del script base.
-- Contraseña de los dos nuevos cajeros: la misma del script base.
--
-- FESTIVALES Y UNIDADES
--   1 Sabores de Primavera         01/11/2026 - 14/12/2026 | Finalizado
--     1 Don Parrilla, 2 Sabores del Sur
--   2 Feria Gourmet de Diciembre   15/12/2026 - 26/12/2026 | Activo
--     3 Empanadas Express, 4 Dulces del Valle
--   3 Noche de Food Trucks         15/12/2026 - 23/12/2026 | Activo
--     5 Sopa Caliente, 6 Panes Calientes
--   4 Sabores de la Costa          17/12/2026 - 27/12/2026 | Activo
--     7 Costa al Wok (Food Truck), cajero: lucas.cajero@mail.com
--   5 Noches de Verano             17/12/2026 - 10/01/2027 | Activo
--     8 Patio Dulce (Puesto Desarmable), cajera: martina.cajero@mail.com
--
-- Las 8 unidades pertenecen al responsable de prueba `maria gomez`.
-- Los festivales de verano comienzan el 17/12 y quedan sin pedidos
-- precargados para probar tanto una búsqueda vacía como una nueva venta.
-- La unidad 3 tiene 2 pedidos del 15/12 y 3 del 16/12.
-- Liquidaciones y cierres de caja se generan desde la aplicación.
-- =====================================================================
USE epicentro_gourmet;

-- ROLES
INSERT INTO rol (id_rol, tipo) VALUES
(1, 'ADMINISTRADOR'),
(2, 'RESPONSABLE'),
(3, 'EMPLEADO');

-- USUARIOS (1 administrador, 1 responsable y 26 empleados)
INSERT INTO usuario (id_usuario, created_at, habilitado, password, updated_at, username, id_rol) VALUES
(1, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'admin', 1),
(2, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'maria gomez', 2),
(3, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'matias.cocinero@mail.com', 3),
(4, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'luciana.ayudante@mail.com', 3),
(5, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'nicolas.lavaplatos@mail.com', 3),
(6, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'carolina.cajero@mail.com', 3),
(7, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'santiago.cocinero@mail.com', 3),
(8, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'camila.ayudante@mail.com', 3),
(9, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'diego.lavaplatos@mail.com', 3),
(10, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'sofia.cajero@mail.com', 3),
(11, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'renato.cocinero@mail.com', 3),
(12, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'micaela.ayudante@mail.com', 3),
(13, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'cristian.lavaplatos@mail.com', 3),
(14, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'rocio.cajero@mail.com', 3),
(15, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'alan.cocinero@mail.com', 3),
(16, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'pilar.ayudante@mail.com', 3),
(17, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'oscar.lavaplatos@mail.com', 3),
(18, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'vanesa.cajero@mail.com', 3),
(19, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'gaston.cocinero@mail.com', 3),
(20, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'julieta.ayudante@mail.com', 3),
(21, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'leandro.lavaplatos@mail.com', 3),
(22, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'gabriela.cajero@mail.com', 3),
(23, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'ramiro.cocinero@mail.com', 3),
(24, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'brenda.ayudante@mail.com', 3),
(25, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'hernan.lavaplatos@mail.com', 3),
(26, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'silvia.cajero@mail.com', 3),
(27, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'lucas.cajero@mail.com', 3),
(28, NOW(), 1, '$2a$10$EoDrMgaJywQ/vibb1EsZFOq6RUEUxLqb1slw4/WDAi9ljGGMCGoge', NOW(), 'martina.cajero@mail.com', 3);

-- COSTOS (uno por festival)
INSERT INTO costo (id_costo, costo_superficie, costo_montaje, plus_electricidad, sueldo_base,
                   plus_cocinero, plus_ayudante, plus_lavaplatos, plus_antiguedad) VALUES
(1, 500, 10, 2000, 100000, 150000, 100000, 50000, 5000),
(2, 500, 10, 2000, 100000, 150000, 100000, 50000, 5000),
(3, 500, 10, 2000, 100000, 150000, 100000, 50000, 5000),
(4, 500, 10, 2000, 100000, 150000, 100000, 50000, 5000),
(5, 500, 10, 2000, 100000, 150000, 100000, 50000, 5000);

-- FESTIVALES
INSERT INTO festival (id_festival, nombre, temporada, fecha_inicio, fecha_fin, activo, costo_id) VALUES
(1, 'Sabores de Primavera', 'Primavera', '2026-11-01', '2026-12-14', 0, 1),
(2, 'Feria Gourmet de Diciembre', 'Primavera', '2026-12-15', '2026-12-26', 1, 2),
(3, 'Noche de Food Trucks', 'Primavera', '2026-12-15', '2026-12-23', 1, 3),
(4, 'Sabores de la Costa', 'Verano', '2026-12-17', '2026-12-27', 1, 4),
(5, 'Noches de Verano', 'Verano', '2026-12-17', '2027-01-10', 1, 5);

-- UNIDADES DE VENTA (responsable_id 2 = maria gomez)
INSERT INTO unidad_de_venta (id_unidad_de_venta, nombre, superficie_ocupada, codigo, festival_id, responsable_id) VALUES
(1, 'Don Parrilla', 20, 'DonParril1', 1, 2),
(2, 'Sabores del Sur', 30, 'SaboresSu2', 1, 2),
(3, 'Empanadas Express', 18, 'Empanadas0', 2, 2),
(4, 'Dulces del Valle', 24, 'DulcesVal1', 2, 2),
(5, 'Sopa Caliente', 16, 'SopaCalie8', 3, 2),
(6, 'Panes Calientes', 20, 'PanesCali9', 3, 2),
(7, 'Costa al Wok', 22, 'CostaAlWo7', 4, 2),
(8, 'Patio Dulce', 18, 'PatioDulc8', 5, 2);

-- FOOD TRUCKS (unidades 1, 3, 5 y 7)
INSERT INTO food_truck (id_unidad_de_venta, patente, requiere_electricidad) VALUES
(1, 'AB123CD', 1),
(3, 'AF345JK', 1),
(5, 'AG678LM', 1),
(7, 'AJ456RT', 1);

-- PUESTOS DESARMABLES (unidades 2, 4, 6 y 8)
INSERT INTO puesto_desarmable (id_unidad_de_venta, cant_carpas, tiempo_de_montaje) VALUES
(2, 3, 45),
(4, 2, 25),
(6, 3, 40),
(8, 2, 35);

-- PLATOS (18)
INSERT INTO plato (id_plato, nombre, costo_produccion, precio_venta, unidad_de_venta_id) VALUES
(1, 'Plato principal', 3100, 6700, 1),
(2, 'Bebida', 800, 2000, 1),
(3, 'Plato principal', 3200, 6900, 2),
(4, 'Bebida', 800, 2000, 2),
(5, 'Plato principal', 4000, 8500, 3),
(6, 'Bebida', 800, 2000, 3),
(7, 'Postre', 1200, 3200, 3),
(8, 'Plato principal', 4100, 8700, 4),
(9, 'Bebida', 800, 2000, 4),
(10, 'Postre', 1200, 3200, 4),
(11, 'Plato principal', 3800, 8100, 5),
(12, 'Bebida', 800, 2000, 5),
(13, 'Plato principal', 3900, 8300, 6),
(14, 'Bebida', 800, 2000, 6),
(15, 'Arroz salteado con verduras', 3700, 8500, 7),
(16, 'Limonada con menta', 950, 2400, 7),
(17, 'Churros con dulce de leche', 1800, 4500, 8),
(18, 'Licuado de frutilla', 1500, 3900, 8);

-- PEDIDOS (30)
INSERT INTO pedido (id_pedido, fecha_transaccion, unidad_de_venta_id) VALUES
(1, '2026-12-10', 1),
(2, '2026-12-11', 1),
(3, '2026-12-12', 1),
(4, '2026-12-13', 1),
(5, '2026-12-14', 1),
(6, '2026-12-10', 2),
(7, '2026-12-11', 2),
(8, '2026-12-12', 2),
(9, '2026-12-13', 2),
(10, '2026-12-14', 2),
(11, '2026-12-15', 3),
(12, '2026-12-15', 3),
(13, '2026-12-16', 3),
(14, '2026-12-16', 3),
(15, '2026-12-16', 3),
(16, '2026-12-15', 4),
(17, '2026-12-15', 4),
(18, '2026-12-15', 4),
(19, '2026-12-16', 4),
(20, '2026-12-16', 4),
(21, '2026-12-15', 5),
(22, '2026-12-15', 5),
(23, '2026-12-16', 5),
(24, '2026-12-16', 5),
(25, '2026-12-16', 5),
(26, '2026-12-15', 6),
(27, '2026-12-16', 6),
(28, '2026-12-16', 6),
(29, '2026-12-16', 6),
(30, '2026-12-16', 6);

-- DETALLES DE PEDIDO (70)
INSERT INTO detalle_pedido (cantidad, precio_venta, plato_id, pedido_id) VALUES
(3, 6700, 1, 1),
(5, 2000, 2, 1),
(4, 6700, 1, 2),
(6, 2000, 2, 2),
(5, 6700, 1, 3),
(7, 2000, 2, 3),
(6, 6700, 1, 4),
(1, 2000, 2, 4),
(7, 6700, 1, 5),
(2, 2000, 2, 5),
(2, 6900, 3, 6),
(4, 2000, 4, 6),
(3, 6900, 3, 7),
(5, 2000, 4, 7),
(4, 6900, 3, 8),
(6, 2000, 4, 8),
(5, 6900, 3, 9),
(7, 2000, 4, 9),
(6, 6900, 3, 10),
(1, 2000, 4, 10),
(5, 8500, 5, 11),
(1, 2000, 6, 11),
(4, 3200, 7, 11),
(6, 8500, 5, 12),
(2, 2000, 6, 12),
(5, 3200, 7, 12),
(7, 8500, 5, 13),
(3, 2000, 6, 13),
(6, 3200, 7, 13),
(1, 8500, 5, 14),
(4, 2000, 6, 14),
(7, 3200, 7, 14),
(2, 8500, 5, 15),
(5, 2000, 6, 15),
(1, 3200, 7, 15),
(4, 8700, 8, 16),
(7, 2000, 9, 16),
(3, 3200, 10, 16),
(5, 8700, 8, 17),
(1, 2000, 9, 17),
(4, 3200, 10, 17),
(6, 8700, 8, 18),
(2, 2000, 9, 18),
(5, 3200, 10, 18),
(7, 8700, 8, 19),
(3, 2000, 9, 19),
(6, 3200, 10, 19),
(1, 8700, 8, 20),
(4, 2000, 9, 20),
(7, 3200, 10, 20),
(5, 8100, 11, 21),
(7, 2000, 12, 21),
(6, 8100, 11, 22),
(1, 2000, 12, 22),
(7, 8100, 11, 23),
(2, 2000, 12, 23),
(1, 8100, 11, 24),
(3, 2000, 12, 24),
(2, 8100, 11, 25),
(4, 2000, 12, 25),
(4, 8300, 13, 26),
(6, 2000, 14, 26),
(5, 8300, 13, 27),
(7, 2000, 14, 27),
(6, 8300, 13, 28),
(1, 2000, 14, 28),
(7, 8300, 13, 29),
(2, 2000, 14, 29),
(1, 8300, 13, 30),
(3, 2000, 14, 30);

-- PERSONAL (26)
INSERT INTO personal (id_personal, nombre, apellido, email, dni, fecha_ingreso, fecha_nacimiento,
                      activo, usuario_id, unidad_de_venta_id) VALUES
(1, 'Matias', 'Fernandez', 'matias.cocinero@mail.com', 47000011, '2023-07-01', '1995-01-01', 1, 3, 1),
(2, 'Luciana', 'Fernandez', 'luciana.ayudante@mail.com', 47000012, '2022-07-01', '1995-01-01', 1, 4, 1),
(3, 'Nicolas', 'Fernandez', 'nicolas.lavaplatos@mail.com', 47000013, '2021-07-01', '1995-01-01', 1, 5, 1),
(4, 'Carolina', 'Fernandez', 'carolina.cajero@mail.com', 47000014, '2025-07-01', '1995-01-01', 1, 6, 1),
(5, 'Santiago', 'Lopez', 'santiago.cocinero@mail.com', 47000021, '2022-07-01', '1995-01-01', 1, 7, 2),
(6, 'Camila', 'Lopez', 'camila.ayudante@mail.com', 47000022, '2021-07-01', '1995-01-01', 1, 8, 2),
(7, 'Diego', 'Lopez', 'diego.lavaplatos@mail.com', 47000023, '2025-07-01', '1995-01-01', 1, 9, 2),
(8, 'Sofia', 'Lopez', 'sofia.cajero@mail.com', 47000024, '2024-07-01', '1995-01-01', 1, 10, 2),
(9, 'Renato', 'Lopez', 'renato.cocinero@mail.com', 47000101, '2021-03-15', '1992-04-10', 1, 11, 3),
(10, 'Micaela', 'Lopez', 'micaela.ayudante@mail.com', 47000102, '2023-09-01', '1998-11-23', 1, 12, 3),
(11, 'Cristian', 'Lopez', 'cristian.lavaplatos@mail.com', 47000103, '2025-02-10', '2000-06-05', 1, 13, 3),
(12, 'Rocio', 'Lopez', 'rocio.cajero@mail.com', 47000104, '2019-05-20', '1990-01-30', 1, 14, 3),
(13, 'Alan', 'Martinez', 'alan.cocinero@mail.com', 47000111, '2022-01-10', '1994-08-14', 1, 15, 4),
(14, 'Pilar', 'Martinez', 'pilar.ayudante@mail.com', 47000112, '2024-06-03', '1999-03-19', 1, 16, 4),
(15, 'Oscar', 'Martinez', 'oscar.lavaplatos@mail.com', 47000113, '2026-10-01', '2001-12-02', 1, 17, 4),
(16, 'Vanesa', 'Martinez', 'vanesa.cajero@mail.com', 47000114, '2021-08-16', '1993-02-17', 1, 18, 4),
(17, 'Gaston', 'Gomez', 'gaston.cocinero@mail.com', 47000081, '2021-07-01', '1995-01-01', 1, 19, 5),
(18, 'Julieta', 'Gomez', 'julieta.ayudante@mail.com', 47000082, '2025-07-01', '1995-01-01', 1, 20, 5),
(19, 'Leandro', 'Gomez', 'leandro.lavaplatos@mail.com', 47000083, '2024-07-01', '1995-01-01', 1, 21, 5),
(20, 'Gabriela', 'Gomez', 'gabriela.cajero@mail.com', 47000084, '2023-07-01', '1995-01-01', 1, 22, 5),
(21, 'Ramiro', 'Fernandez', 'ramiro.cocinero@mail.com', 47000091, '2025-07-01', '1995-01-01', 1, 23, 6),
(22, 'Brenda', 'Fernandez', 'brenda.ayudante@mail.com', 47000092, '2024-07-01', '1995-01-01', 1, 24, 6),
(23, 'Hernan', 'Fernandez', 'hernan.lavaplatos@mail.com', 47000093, '2023-07-01', '1995-01-01', 1, 25, 6),
(24, 'Silvia', 'Fernandez', 'silvia.cajero@mail.com', 47000094, '2022-07-01', '1995-01-01', 1, 26, 6),
(25, 'Lucas', 'Peralta', 'lucas.cajero@mail.com', 47000121, '2024-04-08', '1998-02-16', 1, 27, 7),
(26, 'Martina', 'Suarez', 'martina.cajero@mail.com', 47000122, '2023-09-04', '1997-05-22', 1, 28, 8);

-- PERSONAL DE COCINA (18)
INSERT INTO personal_cocina (id_personal, vencimiento_carnet_de_manipulacion, categoria) VALUES
(1, '2027-06-30', 'COCINERO'),
(2, '2027-06-30', 'AYUDANTE'),
(3, '2027-06-30', 'LAVAPLATOS'),
(5, '2027-06-30', 'COCINERO'),
(6, '2027-06-30', 'AYUDANTE'),
(7, '2027-06-30', 'LAVAPLATOS'),
(9, '2027-06-30', 'COCINERO'),
(10, '2027-06-30', 'AYUDANTE'),
(11, '2027-06-30', 'LAVAPLATOS'),
(13, '2027-06-30', 'COCINERO'),
(14, '2027-06-30', 'AYUDANTE'),
(15, '2027-06-30', 'LAVAPLATOS'),
(17, '2027-06-30', 'COCINERO'),
(18, '2027-06-30', 'AYUDANTE'),
(19, '2027-06-30', 'LAVAPLATOS'),
(21, '2027-06-30', 'COCINERO'),
(22, '2027-06-30', 'AYUDANTE'),
(23, '2027-06-30', 'LAVAPLATOS');

-- CAJEROS (8)
INSERT INTO cajero (id_personal, turno) VALUES
(4, 'NOCHE'),
(8, 'MANIANA'),
(12, 'NOCHE'),
(16, 'NOCHE'),
(20, 'MANIANA'),
(24, 'NOCHE'),
(25, 'TARDE'),
(26, 'NOCHE');
