-- poblarBaseDeDatosOpcional.sql
USE prueba_productos;

DROP TABLE IF EXISTS producto;

CREATE TABLE producto(
    id_producto INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100),
    valor INT,
    descripcion TEXT,
    cantidad INT DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO producto (nombre, valor, descripcion, cantidad) VALUES
('Mouse Inalámbrico', 12000, 'Mouse óptico inalámbrico de 2.4 GHz', 50),
('Teclado Mecánico', 45000, 'Teclado mecánico con switches azules', 30),
('Audífonos Bluetooth', 38000, 'Audífonos inalámbricos con micrófono', 25),
('Monitor 24 pulgadas', 150000, 'Monitor LED Full HD', 12),
('Cargador USB-C', 8000, 'Cargador rápido 20W', 40),
('Memoria USB 32GB', 6000, 'Unidad flash USB 3.0', 70),
('Silla Gamer', 220000, 'Silla ergonómica con soporte lumbar', 8),
('Alfombrilla RGB', 15000, 'Pad para mouse con iluminación RGB', 45),
('Router WiFi', 50000, 'Router doble banda 1200 Mbps', 20),
('Disco Duro 1TB', 42000, 'Disco duro externo USB 3.0', 18),
('SSD 480GB', 53000, 'Unidad sólida SATA III', 22),
('Webcam Full HD', 32000, 'Cámara web 1080p para videollamadas', 35),
('Parlantes 2.1', 27000, 'Sistema de sonido con subwoofer', 14),
('Hub USB 4 Puertos', 9000, 'Hub USB 3.0 de alta velocidad', 50),
('Adaptador HDMI a VGA', 5000, 'Conversor de video HDMI a VGA', 60),
('Impresora Láser', 180000, 'Impresora monocromática de alta velocidad', 6),
('Tablet 10 pulgadas', 130000, 'Tablet Android con 4GB RAM', 10),
('Smartwatch Deportivo', 40000, 'Reloj inteligente con monitoreo cardíaco', 28),
('Cámara de Seguridad WiFi', 35000, 'Cámara IP con visión nocturna', 16),
('Micrófono USB', 30000, 'Micrófono cardioide para streaming', 24);
