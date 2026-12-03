CREATE DATABASE bdservicio_tecnico;

-- Conectarse a 'bdservicio_tecnico' antes de continuar


CREATE SCHEMA IF NOT EXISTS servicios;


CREATE TABLE servicios.clientes (
                                    id_cliente INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                    nombre VARCHAR(100) NOT NULL,
                                    telefono VARCHAR(20) NOT NULL,
                                    correo VARCHAR(120) NOT NULL UNIQUE
);


CREATE TABLE servicios.ordenes_servicio (
                                            id_orden INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                            id_cliente INTEGER NOT NULL,
                                            fecha_orden DATE NOT NULL DEFAULT CURRENT_DATE,
                                            tipo_servicio VARCHAR(100) NOT NULL,
                                            costo NUMERIC(10, 2) NOT NULL CHECK (costo >= 0),
                                            estado VARCHAR(20) NOT NULL CHECK (estado IN ('Pendiente', 'En proceso', 'Finalizada')),
                                            CONSTRAINT fk_cliente_orden FOREIGN KEY (id_cliente)
                                                REFERENCES servicios.clientes (id_cliente)
                                                ON UPDATE CASCADE
                                                ON DELETE RESTRICT
);


INSERT INTO servicios.clientes (nombre, telefono, correo) VALUES
                                                              ('Carlos Mendoza', '8811-2233', 'carlos.mendoza@email.com'),
                                                              ('Ana Lucía Gómez', '8722-3344', 'ana.gomez@email.com'),
                                                              ('Roberto Silva', '8633-4455', 'roberto.silva@email.com'),
                                                              ('Mariana Torres', '8544-5566', 'mariana.torres@email.com'),
                                                              ('Javier Morales', '8455-6677', 'javier.morales@email.com'),
                                                              ('Sofía Castro (Sin órdenes)', '8366-7788', 'sofia.castro@email.com');


INSERT INTO servicios.ordenes_servicio (id_cliente, fecha_orden, tipo_servicio, costo, estado) VALUES
                                                                                                   (1, '2026-11-01', 'Mantenimiento preventivo laptop', 35.00, 'Finalizada'),
                                                                                                   (1, '2026-11-10', 'Cambio de pasta térmica y limpieza', 25.00, 'Finalizada'),
                                                                                                   (1, '2026-11-28', 'Instalación de SSD NVMe y migración', 45.00, 'En proceso'),
                                                                                                   (2, '2026-11-03', 'Diagnóstico de placa base', 20.00, 'Finalizada'),
                                                                                                   (2, '2026-11-15', 'Reemplazo de pantalla LED 15.6"', 140.00, 'Finalizada'),
                                                                                                   (2, '2026-12-01', 'Formateo y respaldo de información', 30.00, 'Pendiente'),
                                                                                                   (3, '2026-11-05', 'Reparación de bisagras de chasis', 50.00, 'Finalizada'),
                                                                                                   (3, '2026-11-18', 'Eliminación de malware y optimización', 25.00, 'En proceso'),
                                                                                                   (3, '2026-11-25', 'Configuración de red local y router', 40.00, 'Finalizada'),
                                                                                                   (3, '2026-12-02', 'Cambio de batería interna', 65.00, 'Pendiente'),
                                                                                                   (4, '2026-11-08', 'Recuperación de datos de disco duro', 95.00, 'Finalizada'),
                                                                                                   (4, '2026-11-22', 'Actualización de memoria RAM a 16GB', 55.00, 'En proceso'),
                                                                                                   (5, '2026-11-12', 'Mantenimiento de PC de escritorio', 30.00, 'Finalizada'),
                                                                                                   (5, '2026-11-20', 'Reparación de fuente de poder', 45.00, 'Finalizada'),
                                                                                                   (5, '2026-11-29', 'Instalación de suite ofimática', 15.00, 'Pendiente'),
                                                                                                   (5, '2026-12-02', 'Diagnóstico de sobrecalentamiento GPU', 20.00, 'Pendiente');

SELECT c.id_cliente, c.nombre, COUNT(o.id_orden) AS total_ordenes
FROM servicios.clientes c
         LEFT JOIN servicios.ordenes_servicio o ON c.id_cliente = o.id_cliente
GROUP BY c.id_cliente, c.nombre
ORDER BY c.id_cliente;