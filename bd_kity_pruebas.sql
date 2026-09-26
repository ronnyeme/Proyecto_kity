-- MySQL dump 10.13  Distrib 9.7.0, for Win64 (x86_64)
--
-- Host: localhost    Database: bd_kity
-- ------------------------------------------------------
-- Server version	9.7.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
SET @MYSQLDUMP_TEMP_LOG_BIN = @@SESSION.SQL_LOG_BIN;
SET @@SESSION.SQL_LOG_BIN= 0;

--
-- GTID state at the beginning of the backup 
--

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ 'f65d0ebd-5a39-11f1-8ce4-02004c4f4f50:1-509';

--
-- Table structure for table `auditoria`
--

DROP TABLE IF EXISTS `auditoria`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `auditoria` (
  `id_auditoria` int NOT NULL AUTO_INCREMENT,
  `id_usuario` int NOT NULL,
  `accion` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `descripcion` text COLLATE utf8mb4_unicode_ci NOT NULL,
  `fecha` date NOT NULL,
  `hora` time NOT NULL,
  PRIMARY KEY (`id_auditoria`),
  KEY `fk_auditoria_usuario` (`id_usuario`),
  CONSTRAINT `fk_auditoria_usuario` FOREIGN KEY (`id_usuario`) REFERENCES `usuario` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=269 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `auditoria`
--

LOCK TABLES `auditoria` WRITE;
/*!40000 ALTER TABLE `auditoria` DISABLE KEYS */;
INSERT INTO `auditoria` VALUES (1,1,'ACTUALIZACIÓN DE AUDITORÍA','Se actualizaron los datos de la auditoría del sistema Kity.','2026-08-05','17:24:48'),(3,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-08','02:51:37'),(4,9,'LOGIN','Inicio de sesión correcto del usuario tupapi','2026-08-08','03:05:39'),(5,9,'LOGIN','Inicio de sesión correcto del usuario tupapi','2026-08-08','03:07:29'),(6,9,'REGISTRAR_CLIENTE','Registró al cliente Pepe Torrez con CI 123789','2026-08-08','03:09:00'),(7,9,'ACTUALIZAR_CLIENTE','Actualizó los datos del cliente con CI 123789','2026-08-08','03:09:55'),(8,9,'LOGIN','Inicio de sesión correcto del usuario tupapi','2026-08-08','17:04:29'),(9,9,'INACTIVAR_CLIENTE','Inactivó al cliente Papu Torrez con CI 123789','2026-08-08','17:04:51'),(10,9,'ACTIVAR_CLIENTE','Activó al cliente Papu Torrez con CI 123789','2026-08-08','17:05:42'),(11,9,'LOGIN','Inicio de sesión correcto del usuario tupapi','2026-08-08','17:15:41'),(12,9,'REGISTRAR_GARANTIA','Registró la garantía GAR-004 - taladros, moledoras, sierras','2026-08-08','17:17:33'),(13,9,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-004','2026-08-08','17:18:03'),(14,8,'LOGIN','Inicio de sesión correcto del usuario elronny','2026-08-08','17:42:32'),(15,8,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-005 por Bs. 700.0 y la garantía ID 11 pasó a EMPEÑADA','2026-08-08','17:43:36'),(16,8,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 13 por Bs. 70.0. Saldo restante: Bs. 700.0','2026-08-08','17:46:10'),(17,8,'PAGO_TOTAL','Registró el pago total del préstamo ID 13 por Bs. 700.0. El préstamo quedó CANCELADO y la garantía ID 11 fue LIBERADA.','2026-08-08','17:48:16'),(18,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-08','18:00:50'),(19,1,'REGISTRAR_USUARIO','Registró al usuario alexandra - Alexa Coca','2026-08-08','18:02:13'),(20,1,'ACTUALIZAR_USUARIO','Actualizó los datos del usuario alexandra','2026-08-08','18:02:26'),(21,1,'INACTIVAR_USUARIO','Inactivó al usuario alexandra','2026-08-08','18:02:41'),(22,1,'ACTIVAR_USUARIO','Activó al usuario alexandra','2026-08-08','18:02:47'),(23,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-08','19:01:26'),(24,1,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-006 por Bs. 700.0 y la garantía ID 1 pasó a EMPEÑADA','2026-08-08','19:02:54'),(25,1,'RENOVAR_PRESTAMO','Renovó el préstamo ID 14. Interés pagado: Bs. 70.0. Vencimiento anterior: 2026-09-08. Nuevo vencimiento: 2026-10-08','2026-08-08','19:03:38'),(26,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-08','19:04:54'),(27,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-08','20:09:14'),(28,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-09','14:32:14'),(29,1,'REGISTRAR_CLIENTE','Registró al cliente Helen Yenis SIñani con CI 8557216','2026-08-09','14:34:06'),(30,1,'REGISTRAR_GARANTIA','Registró la garantía GAR-005 - computadora','2026-08-09','14:36:56'),(31,1,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-007 por Bs. 2000.0 y la garantía ID 12 pasó a EMPEÑADA','2026-08-09','14:39:27'),(32,1,'PAGO_TOTAL','Registró el pago total del préstamo ID 15 por Bs. 2000.0. El préstamo quedó CANCELADO y la garantía ID 12 fue LIBERADA.','2026-08-09','14:40:40'),(33,8,'LOGIN','Inicio de sesión correcto del usuario elronny','2026-08-09','14:44:16'),(34,9,'LOGIN','Inicio de sesión correcto del usuario tupapi','2026-08-09','19:27:29'),(35,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-09','19:43:14'),(36,1,'RENOVAR_PRESTAMO','Renovó el préstamo ID 14. Interés pagado: Bs. 70.0. Vencimiento anterior: 2026-10-08. Nuevo vencimiento: 2026-11-08','2026-08-09','19:43:40'),(37,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-09','20:07:28'),(38,1,'RENOVAR_PRESTAMO','Renovó el préstamo ID 1. Interés pagado: Bs. 300.0. Vencimiento anterior: 2027-02-04. Nuevo vencimiento: 2027-03-04','2026-08-09','20:07:47'),(39,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-09','21:56:54'),(40,1,'RENOVAR_PRESTAMO','Renovó el préstamo ID 1. Interés pagado: Bs. 300.0. Vencimiento anterior: 2027-03-04. Nuevo vencimiento: 2027-04-04','2026-08-09','21:57:20'),(41,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-09','23:20:05'),(42,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 1 por Bs. 200.0. Saldo restante: Bs. 2300.0','2026-08-09','23:21:46'),(43,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-09','23:47:40'),(44,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 1 por Bs. 300.0. Saldo restante: Bs. 2000.0','2026-08-09','23:48:12'),(45,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-10','00:02:19'),(46,1,'RENOVAR_PRESTAMO','Renovó el préstamo ID 1. Interés pagado: Bs. 240.0. Vencimiento anterior: 2027-04-04. Nuevo vencimiento: 2027-05-04','2026-08-10','00:03:03'),(47,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-10','00:16:59'),(48,1,'REGISTRAR_GARANTIA','Registró la garantía GAR-006 - celular','2026-08-10','00:18:06'),(49,1,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-008 por Bs. 200.0 y la garantía ID 13 pasó a EMPEÑADA','2026-08-10','00:20:47'),(50,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-10','00:30:21'),(51,1,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-006','2026-08-10','00:31:01'),(52,1,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-009 por Bs. 220.0 y la garantía ID 13 pasó a EMPEÑADA','2026-08-10','00:31:52'),(53,8,'LOGIN','Inicio de sesión correcto del usuario elronny','2026-08-10','00:42:52'),(54,8,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-005','2026-08-10','00:43:08'),(55,8,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-010 por Bs. 200.0 y la garantía ID 12 pasó a EMPEÑADA','2026-08-10','00:44:25'),(56,9,'LOGIN','Inicio de sesión correcto del usuario tupapi','2026-08-10','00:55:08'),(57,9,'LOGIN','Inicio de sesión correcto del usuario tupapi','2026-08-10','01:12:32'),(58,9,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-005','2026-08-10','01:12:55'),(59,9,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-011 por Bs. 220.0 y la garantía ID 12 pasó a EMPEÑADA','2026-08-10','01:13:50'),(60,8,'LOGIN','Inicio de sesión correcto del usuario elronny','2026-08-10','01:17:02'),(61,8,'ACTUALIZAR_USUARIO','Actualizó los datos del usuario elronny','2026-08-10','01:17:32'),(62,8,'LOGIN','Inicio de sesión correcto del usuario elronny','2026-08-10','01:22:02'),(63,8,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-003','2026-08-10','01:22:51'),(64,8,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-012 por Bs. 440.0 y la garantía ID 10 pasó a EMPEÑADA','2026-08-10','01:23:54'),(65,8,'LOGIN','Inicio de sesión correcto del usuario elronny','2026-08-10','01:26:28'),(66,8,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-002','2026-08-10','01:26:52'),(67,8,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-013 por Bs. 800.0 y la garantía ID 8 pasó a EMPEÑADA','2026-08-10','01:27:45'),(68,8,'LOGIN','Inicio de sesión correcto del usuario elronny','2026-08-10','01:49:17'),(69,8,'REGISTRAR_CLIENTE','Registró al cliente Alberto Mamani con CI 1089774','2026-08-10','01:50:14'),(70,8,'REGISTRAR_GARANTIA','Registró la garantía GAR-007 - taladro','2026-08-10','01:51:22'),(71,8,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-014 por Bs. 800.0 y la garantía ID 14 pasó a EMPEÑADA','2026-08-10','01:52:23'),(72,8,'RENOVAR_PRESTAMO','Renovó el préstamo ID 22. Interés pagado: Bs. 80.0. Vencimiento anterior: 2026-09-10. Nuevo vencimiento: 2026-10-10','2026-08-10','01:58:24'),(73,8,'RENOVAR_PRESTAMO','Renovó el préstamo ID 20. Interés pagado: Bs. 44.0. Vencimiento anterior: 2026-09-10. Nuevo vencimiento: 2026-10-10','2026-08-10','01:59:14'),(74,8,'RENOVAR_PRESTAMO','Renovó el préstamo ID 21. Interés pagado: Bs. 80.0. Vencimiento anterior: 2026-09-10. Nuevo vencimiento: 2026-10-10','2026-08-10','01:59:58'),(75,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-10','02:29:58'),(76,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-10','02:36:51'),(77,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-10','02:42:58'),(78,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-10','02:44:13'),(79,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-10','02:49:41'),(80,9,'LOGIN','Inicio de sesión correcto del usuario tupapi','2026-08-10','23:02:48'),(81,9,'REGISTRAR_CLIENTE','Registró al cliente boris quispe con CI 8554892','2026-08-10','23:04:11'),(82,9,'REGISTRAR_GARANTIA','Registró la garantía GAR-008 - LICUADORA','2026-08-10','23:05:25'),(83,9,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-015 por Bs. 200.0 y la garantía ID 15 pasó a EMPEÑADA','2026-08-10','23:07:10'),(84,9,'RENOVAR_PRESTAMO','Renovó el préstamo ID 23. Interés pagado: Bs. 20.0. Vencimiento anterior: 2026-09-10. Nuevo vencimiento: 2026-10-10','2026-08-10','23:10:06'),(85,9,'ACTUALIZAR_USUARIO','Actualizó los datos del usuario tupapi','2026-08-10','23:14:46'),(86,9,'INACTIVAR_USUARIO','Inactivó al usuario elronny','2026-08-10','23:14:58'),(87,9,'LOGIN','Inicio de sesión correcto del usuario tupapi','2026-08-10','23:15:39'),(88,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-10','23:16:48'),(89,1,'ACTIVAR_USUARIO','Activó al usuario elronny','2026-08-10','23:17:03'),(90,8,'LOGIN','Inicio de sesión correcto del usuario elronny','2026-08-10','23:17:19'),(91,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-11','00:24:15'),(92,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-11','00:26:24'),(93,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-11','01:42:51'),(94,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-11','01:50:37'),(95,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 22 por Bs. 50.0. Aplicado a interés: Bs. 50.0. Aplicado a capital: Bs. 0.0. Capital pendiente: Bs. 800.0. Interés pendiente: Bs. 30.0. Total pendiente: Bs. 830.0','2026-08-11','01:51:12'),(96,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 22 por Bs. 300.0. Aplicado a interés: Bs. 30.0. Aplicado a capital: Bs. 270.0. Capital pendiente: Bs. 530.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 530.0','2026-08-11','01:53:50'),(97,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-11','02:05:45'),(98,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 23 por Bs. 20.0. Aplicado a interés: Bs. 20.0. Aplicado a capital: Bs. 0.0. Capital pendiente: Bs. 200.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 200.0','2026-08-11','02:06:18'),(99,1,'PAGO_TOTAL','Registró el pago total del préstamo ID 22 por Bs. 530.0. Interés pagado: Bs. 0.0. Capital pagado: Bs. 530.0. El préstamo quedó CANCELADO y la garantía ID 14 fue LIBERADA.','2026-08-11','02:07:14'),(100,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-11','03:03:07'),(101,1,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-005','2026-08-11','03:05:23'),(102,1,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-006','2026-08-11','03:05:31'),(103,1,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-016 por Bs. 200.0. Interés inicial: Bs. 20.0. Garantía ID 12 pasó a EMPEÑADA.','2026-08-11','03:06:08'),(104,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-11','19:39:41'),(105,1,'REGISTRAR_USUARIO','Registró al usuario princesa - Nieves Erquicia','2026-08-11','19:44:49'),(106,11,'LOGIN','Inicio de sesión correcto del usuario princesa','2026-08-11','19:45:34'),(107,11,'REGISTRAR_CLIENTE','Registró al cliente santiago huanca con CI 53538538','2026-08-11','19:46:48'),(108,11,'REGISTRAR_GARANTIA','Registró la garantía GAR-009 - garafafa','2026-08-11','19:49:39'),(109,11,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-017 por Bs. 200.0. Interés inicial: Bs. 20.0. Garantía ID 16 pasó a EMPEÑADA.','2026-08-11','19:51:51'),(110,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-11','23:33:03'),(111,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 1 por Bs. 500.0. Aplicado a interés: Bs. 240.0. Aplicado a capital: Bs. 260.0. Capital pendiente: Bs. 1740.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 1740.0','2026-08-11','23:34:06'),(112,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-11','23:50:46'),(113,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 21 por Bs. 50.0. Aplicado a interés: Bs. 50.0. Aplicado a capital: Bs. 0.0. Capital pendiente: Bs. 800.0. Interés pendiente: Bs. 30.0. Total pendiente: Bs. 830.0','2026-08-11','23:52:37'),(114,1,'RENOVAR_PRESTAMO','Renovó el préstamo ID 21. Interés pagado: Bs. 80.0. Vencimiento anterior: 2026-10-10. Nuevo vencimiento: 2026-11-10','2026-08-11','23:54:17'),(115,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-12','00:37:13'),(116,1,'RENOVAR_PRESTAMO','Renovó el préstamo ID 21. Interés pagado: Bs. 30.0. Capital pendiente: Bs. 800.0. Nuevo interés pendiente: Bs. 80.0. Vencimiento anterior: 2026-11-10. Nuevo vencimiento: 2026-12-10','2026-08-12','00:37:31'),(117,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-12','00:47:39'),(118,1,'RENOVAR_PRESTAMO','Renovó el préstamo ID 21. Interés pagado: Bs. 80.0. Capital pendiente: Bs. 800.0. Nuevo interés pendiente: Bs. 80.0. Vencimiento anterior: 2026-12-10. Nuevo vencimiento: 2027-01-10','2026-08-12','00:48:14'),(119,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-12','01:03:54'),(120,1,'PAGO_TOTAL','Registró el pago total del préstamo ID 21 por Bs. 880.0. Interés pagado: Bs. 80.0. Capital pagado: Bs. 800.0. El préstamo quedó CANCELADO y la garantía ID 8 fue LIBERADA.','2026-08-12','01:04:08'),(121,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-12','01:19:27'),(122,1,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-0018 por Bs. 4000.0. Interés inicial: Bs. 400.0. Garantía ID 13 pasó a EMPEÑADA.','2026-08-12','01:20:55'),(123,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-12','01:27:28'),(124,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-12','01:29:51'),(125,1,'PAGO_TOTAL','Registró el pago total del préstamo ID 1 por Bs. 1740.0. Interés pagado: Bs. 0.0. Capital pagado: Bs. 1740.0. El préstamo quedó CANCELADO y la garantía ID 1 fue LIBERADA.','2026-08-12','01:30:13'),(126,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-12','01:34:27'),(127,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 14 por Bs. 350.0. Aplicado a interés: Bs. 70.0. Aplicado a capital: Bs. 280.0. Capital pendiente: Bs. 420.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 420.0','2026-08-12','01:35:23'),(128,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 16 por Bs. 120.0. Aplicado a interés: Bs. 20.0. Aplicado a capital: Bs. 100.0. Capital pendiente: Bs. 100.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 100.0','2026-08-12','01:37:07'),(129,1,'RENOVAR_PRESTAMO','Renovó el préstamo ID 17. Interés pagado: Bs. 22.0. Capital pendiente: Bs. 220.0. Nuevo interés pendiente: Bs. 22.0. Vencimiento anterior: 2026-09-10. Nuevo vencimiento: 2026-10-10','2026-08-12','01:58:55'),(130,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 19 por Bs. 42.0. Aplicado a interés: Bs. 22.0. Aplicado a capital: Bs. 20.0. Capital pendiente: Bs. 200.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 200.0','2026-08-12','02:00:46'),(131,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 26 por Bs. 2200.0. Aplicado a interés: Bs. 400.0. Aplicado a capital: Bs. 1800.0. Capital pendiente: Bs. 2200.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 2200.0','2026-08-12','02:01:20'),(132,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-12','23:32:59'),(133,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-12','23:39:41'),(134,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-12','23:46:57'),(135,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-12','23:56:00'),(136,1,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-005','2026-08-12','23:57:42'),(137,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','00:01:19'),(138,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','00:09:07'),(139,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','00:14:22'),(140,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','00:23:45'),(141,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','00:26:32'),(142,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','00:29:18'),(143,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 26 por Bs. 500.0. Aplicado a interés: Bs. 0.0. Aplicado a capital: Bs. 500.0. Capital pendiente: Bs. 1700.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 1700.0','2026-08-13','00:31:44'),(144,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','00:37:02'),(145,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','00:38:58'),(146,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','00:42:26'),(147,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','00:46:54'),(148,1,'REGISTRAR_CLIENTE','Registró al cliente Pedro Mamani con CI 78945665','2026-08-13','00:48:33'),(149,1,'REGISTRAR_CLIENTE','Registró al cliente James Montavo con CI 3678454','2026-08-13','00:49:16'),(150,1,'REGISTRAR_CLIENTE','Registró al cliente Lonvardo Pepe con CI 123546','2026-08-13','00:49:51'),(151,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','00:50:38'),(152,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','00:56:57'),(153,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','01:01:49'),(154,8,'LOGIN','Inicio de sesión correcto del usuario elronny','2026-08-13','01:07:44'),(155,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','01:19:37'),(156,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 26 por Bs. 700.0. Aplicado a interés: Bs. 0.0. Aplicado a capital: Bs. 700.0. Capital pendiente: Bs. 1000.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 1000.0','2026-08-13','01:21:04'),(157,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','01:35:11'),(158,8,'LOGIN','Inicio de sesión correcto del usuario elronny','2026-08-13','01:44:26'),(159,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','01:50:42'),(160,8,'LOGIN','Inicio de sesión correcto del usuario elronny','2026-08-13','02:03:42'),(161,8,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 26 por Bs. 500.0. Aplicado a interés: Bs. 0.0. Aplicado a capital: Bs. 500.0. Capital pendiente: Bs. 500.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 500.0','2026-08-13','02:03:59'),(162,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','09:43:27'),(163,1,'RENOVAR_PRESTAMO','Renovó el préstamo ID 25. Interés pagado: Bs. 20.0. Capital pendiente: Bs. 200.0. Nuevo interés pendiente: Bs. 20.0. Vencimiento anterior: 2026-09-11. Nuevo vencimiento: 2026-10-11','2026-08-13','09:45:22'),(164,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','09:58:05'),(165,1,'RENOVAR_PRESTAMO','Renovó el préstamo ID 18. Interés pagado: Bs. 20.0. Capital pendiente: Bs. 200.0. Nuevo interés pendiente: Bs. 20.0. Vencimiento anterior: 2026-09-10. Nuevo vencimiento: 2026-10-10','2026-08-13','09:59:02'),(166,1,'REGISTRAR_CLIENTE','Registró al cliente Alex Ander Yucra con CI 13662835','2026-08-13','10:13:09'),(167,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','11:00:18'),(168,8,'LOGIN','Inicio de sesión correcto del usuario elronny','2026-08-13','11:10:16'),(169,8,'REGISTRAR_CLIENTE','Registró al cliente Franco Nuñez con CI 98765425','2026-08-13','11:11:18'),(170,8,'REGISTRAR_CLIENTE','Registró al cliente Cliente Prueba con CI 99999999','2026-08-13','11:12:43'),(171,8,'REGISTRAR_GARANTIA','Registró la garantía GAR-0010 - Samsung Galaxy de prueba','2026-08-13','11:17:15'),(172,8,'REGISTRAR_GARANTIA','Registró la garantía GAR-0011 - herramientas usadas pero fucionan','2026-08-13','11:19:57'),(173,8,'REGISTRAR_CLIENTE','Registró al cliente pepe pepe con CI 7878787','2026-08-13','11:20:45'),(174,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','11:25:36'),(175,1,'REGISTRAR_GARANTIA','Registró la garantía GAR-0012 - dvd','2026-08-13','11:26:21'),(176,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','11:34:10'),(177,1,'REGISTRAR_CLIENTE','Registró al cliente yuyuy yuyuj con CI 456789123','2026-08-13','11:34:42'),(178,1,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-0019 por Bs. 1000.0. Interés inicial: Bs. 100.0. Garantía ID 19 pasó a EMPEÑADA.','2026-08-13','11:37:11'),(179,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','11:43:48'),(180,1,'REGISTRAR_CLIENTE','Registró al cliente eduardo pozo con CI 4548787','2026-08-13','11:44:31'),(181,1,'REGISTRAR_GARANTIA','Registró la garantía GAR-0013 - usada','2026-08-13','11:45:08'),(182,1,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-0020 por Bs. 1000.0. Interés inicial: Bs. 100.0. Garantía ID 17 pasó a EMPEÑADA.','2026-08-13','11:46:04'),(183,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 28 por Bs. 150.0. Aplicado a interés: Bs. 100.0. Aplicado a capital: Bs. 50.0. Capital pendiente: Bs. 950.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 950.0','2026-08-13','11:50:20'),(184,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','12:04:21'),(185,1,'RENOVAR_PRESTAMO','Renovó el préstamo ID 28. Interés pendiente anterior pagado: Bs. 0.0. Capital pendiente: Bs. 950.0. Nuevo interés pendiente: Bs. 95.0. Vencimiento anterior: 2026-09-13. Nuevo vencimiento: 2026-10-13','2026-08-13','12:04:50'),(186,1,'RENOVAR_PRESTAMO','Renovó el préstamo ID 27. Interés pendiente anterior pagado: Bs. 100.0. Capital pendiente: Bs. 1000.0. Nuevo interés pendiente: Bs. 100.0. Vencimiento anterior: 2026-09-13. Nuevo vencimiento: 2026-10-13','2026-08-13','12:06:15'),(187,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 28 por Bs. 200.0. Aplicado a interés: Bs. 95.0. Aplicado a capital: Bs. 105.0. Capital pendiente: Bs. 845.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 845.0','2026-08-13','12:10:24'),(188,1,'PAGO_TOTAL','Registró el pago total del préstamo ID 28 por Bs. 845.0. Interés pagado: Bs. 0.0. Capital pagado: Bs. 845.0. El préstamo quedó CANCELADO y la garantía ID 17 fue LIBERADA.','2026-08-13','12:14:07'),(189,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-13','12:19:45'),(190,8,'LOGIN','Inicio de sesión correcto del usuario elronny','2026-08-14','18:26:40'),(191,8,'ACTUALIZAR_USUARIO','Actualizó los datos del usuario elronny','2026-08-14','18:27:02'),(192,8,'LOGIN','Inicio de sesión correcto del usuario elronny','2026-08-14','18:27:21'),(193,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-14','19:40:12'),(194,9,'LOGIN','Inicio de sesión correcto del usuario tupapi','2026-08-15','15:55:12'),(195,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-17','16:17:00'),(196,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-17','16:43:34'),(197,1,'REGISTRAR_CLIENTE','Registró al cliente Carlos Villamil con CI 2025457','2026-08-17','16:45:26'),(198,1,'REGISTRAR_GARANTIA','Registró la garantía GAR-0014 - Tecno Spark 50','2026-08-17','16:46:53'),(199,1,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-0021 por Bs. 500.0. Interés inicial: Bs. 5.0. Garantía ID 21 pasó a EMPEÑADA.','2026-08-17','16:47:30'),(200,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 29 por Bs. 55.0. Aplicado a interés: Bs. 5.0. Aplicado a capital: Bs. 50.0. Capital pendiente: Bs. 450.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 450.0','2026-08-17','16:56:59'),(201,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-17','17:01:34'),(202,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-17','17:29:34'),(203,1,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-0022 por Bs. 500.0. Interés inicial: Bs. 5.0. Garantía ID 18 pasó a EMPEÑADA.','2026-08-17','17:31:48'),(204,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 30 por Bs. 300.0. Aplicado a interés: Bs. 50.0. Aplicado a capital: Bs. 250.0. Capital pendiente: Bs. 250.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 250.0','2026-08-17','17:32:43'),(205,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-17','17:42:19'),(206,1,'REGISTRAR_CLIENTE','Registró al cliente Prueba Sistema con CI 88888888','2026-08-17','17:46:49'),(207,1,'REGISTRAR_GARANTIA','Registró la garantía GAR-0015 - Celular Samsung Galaxy A55 para prueba final','2026-08-17','17:49:16'),(208,1,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-0023 por Bs. 500.0. Interés inicial: Bs. 50.0. Garantía ID 22 pasó a EMPEÑADA.','2026-08-17','17:52:02'),(209,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 31 por Bs. 150.0. Aplicado a interés: Bs. 50.0. Aplicado a capital: Bs. 100.0. Capital pendiente: Bs. 400.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 400.0','2026-08-17','18:01:37'),(210,1,'RENOVAR_PRESTAMO','Renovó el préstamo ID 31. Interés pendiente anterior pagado: Bs. 0.0. Capital pendiente: Bs. 400.0. Nuevo interés pendiente: Bs. 40.0. Vencimiento anterior: 2026-09-17. Nuevo vencimiento: 2026-10-17','2026-08-17','18:05:59'),(211,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 31 por Bs. 100.0. Aplicado a interés: Bs. 40.0. Aplicado a capital: Bs. 60.0. Capital pendiente: Bs. 340.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 340.0','2026-08-17','18:10:04'),(212,1,'PAGO_TOTAL','Registró el pago total del préstamo ID 31 por Bs. 340.0. Interés pagado: Bs. 0.0. Capital pagado: Bs. 340.0. El préstamo quedó CANCELADO y la garantía ID 20 fue LIBERADA.','2026-08-17','18:16:11'),(213,1,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-0013','2026-08-17','18:44:25'),(214,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-17','19:59:22'),(215,1,'RENOVAR_PRESTAMO','Renovó el préstamo ID 24. Interés pendiente anterior pagado: Bs. 20.0. Capital pendiente: Bs. 200.0. Nuevo interés pendiente: Bs. 20.0. Vencimiento anterior: 2026-08-11. Nuevo vencimiento: 2026-09-11','2026-08-17','20:01:28'),(216,1,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-0015','2026-08-17','20:05:15'),(217,1,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-0012','2026-08-17','20:08:14'),(218,1,'REGISTRAR_CLIENTE','Registró al cliente qqq rrrrr con CI 123456','2026-08-17','20:22:58'),(219,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-17','20:51:39'),(220,1,'ACTUALIZAR_USUARIO','Actualizó los datos del usuario elronny','2026-08-17','20:52:25'),(221,8,'LOGIN','Inicio de sesión correcto del usuario elronny','2026-08-17','20:52:49'),(222,8,'INACTIVAR_CLIENTE','Inactivó al cliente Carlos Villamil con CI 2025457','2026-08-17','20:59:55'),(223,8,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-0024 por Bs. 15000.0. Interés inicial: Bs. 1500.0. Garantía ID 20 pasó a EMPEÑADA.','2026-08-17','21:44:14'),(224,8,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-0013','2026-08-17','21:45:00'),(225,8,'INACTIVAR_CLIENTE','Inactivó al cliente qqq rrrrr con CI 123456','2026-08-17','21:49:11'),(226,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-17','21:58:54'),(227,1,'ACTIVAR_CLIENTE','Activó al cliente Carlos Villamil con CI 2025457','2026-08-17','21:59:35'),(228,1,'INACTIVAR_CLIENTE','Inactivó al cliente Pedro Mamani con CI 78945665','2026-08-17','22:03:00'),(229,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-18','16:14:49'),(230,1,'ACTIVAR_CLIENTE','Activó al cliente qqq rrrrr con CI 123456','2026-08-18','16:16:46'),(231,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-18','16:30:18'),(232,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-18','16:37:20'),(233,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-18','16:39:20'),(234,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-18','16:45:12'),(235,1,'REGISTRAR_CLIENTE','Registró al cliente aaa unooo con CI 112222','2026-08-18','16:46:51'),(236,1,'REGISTRAR_GARANTIA','Registró la garantía GAR-0015 - aaaunooo','2026-08-18','16:47:21'),(237,1,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-0025 por Bs. 1000.0. Interés inicial: Bs. 100.0. Garantía ID 24 pasó a EMPEÑADA.','2026-08-18','16:51:19'),(238,1,'PAGO_TOTAL','Registró el pago total del préstamo ID 33 por Bs. 1100.0. Interés pagado: Bs. 100.0. Capital pagado: Bs. 1000.0. El préstamo quedó CANCELADO y la garantía ID 24 fue LIBERADA.','2026-08-18','16:52:29'),(239,1,'INACTIVAR_CLIENTE','Inactivó al cliente aaa unooo con CI 112222','2026-08-18','16:52:50'),(240,1,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-0015','2026-08-18','16:53:15'),(241,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-18','18:06:45'),(242,1,'REGISTRAR_GARANTIA','Registró la garantía GAR-0016 - prueba de relacion de cliente','2026-08-18','18:09:26'),(243,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-18','19:17:31'),(244,1,'REGISTRAR_GARANTIA','Registró la garantía GAR-0017 - Celular Tecno Spark 50','2026-08-18','19:19:32'),(245,1,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-0026 por Bs. 500.0. Interés inicial: Bs. 50.0. Garantía ID 26 pasó a EMPEÑADA.','2026-08-18','19:20:19'),(246,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-20','10:39:05'),(247,1,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-0027 por Bs. 500.0. Interés inicial: Bs. 50.0. Garantía ID 21 pasó a EMPEÑADA.','2026-08-20','10:42:04'),(248,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-20','11:05:11'),(249,1,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-0014','2026-08-20','11:08:29'),(250,1,'PAGO_TOTAL','Registró el pago total del préstamo ID 35 por Bs. 550.0. Interés pagado: Bs. 50.0. Capital pagado: Bs. 500.0. El préstamo quedó CANCELADO y la garantía ID 21 fue LIBERADA.','2026-08-20','11:10:03'),(251,1,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-0014','2026-08-20','11:11:32'),(252,1,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-0017','2026-08-20','11:14:33'),(253,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-20','11:23:13'),(254,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-21','18:18:33'),(255,1,'PAGO_TOTAL','Registró el pago total del préstamo ID 34 por Bs. 550.0. Interés pagado: Bs. 50.0. Capital pagado: Bs. 500.0. El préstamo quedó CANCELADO y la garantía ID 26 fue LIBERADA.','2026-08-21','18:22:38'),(256,1,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-0017','2026-08-21','18:23:43'),(257,1,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-0017','2026-08-21','18:24:51'),(258,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-21','18:33:40'),(259,1,'ACTUALIZAR_GARANTIA','Actualizó la garantía GAR-0016','2026-08-21','18:34:20'),(260,1,'ACTUALIZAR_CLIENTE','Actualizó los datos del cliente con CI 88888888','2026-08-21','18:43:55'),(261,1,'ACTUALIZAR_CLIENTE','Actualizó los datos del cliente con CI 88888888','2026-08-21','18:44:50'),(262,1,'INACTIVAR_CLIENTE','Inactivó al cliente Prueba Sistema con CI 88888888','2026-08-21','18:45:19'),(263,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-21','18:57:30'),(264,1,'RENOVAR_PRESTAMO','Renovó el préstamo ID 14. Interés pendiente anterior pagado: Bs. 0.0. Capital pendiente: Bs. 420.0. Nuevo interés pendiente: Bs. 42.0. Vencimiento anterior: 2026-07-08. Nuevo vencimiento: 2026-08-08','2026-08-21','19:28:44'),(265,1,'RENOVAR_PRESTAMO','Renovó el préstamo ID 14. Interés pendiente anterior pagado: Bs. 42.0. Capital pendiente: Bs. 420.0. Nuevo interés pendiente: Bs. 42.0. Vencimiento anterior: 2026-08-08. Nuevo vencimiento: 2026-09-08','2026-08-21','19:38:11'),(266,1,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 14 por Bs. 200.0. Aplicado a interés: Bs. 42.0. Aplicado a capital: Bs. 158.0. Capital pendiente: Bs. 262.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 262.0','2026-08-21','19:45:34'),(267,1,'PAGO_TOTAL','Registró el pago total del préstamo ID 14 por Bs. 262.0. Interés pagado: Bs. 0.0. Capital pagado: Bs. 262.0. El préstamo quedó CANCELADO y la garantía ID 1 fue LIBERADA.','2026-08-21','19:49:20'),(268,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-24','16:48:57');
/*!40000 ALTER TABLE `auditoria` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cliente`
--

DROP TABLE IF EXISTS `cliente`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cliente` (
  `id_cliente` int NOT NULL AUTO_INCREMENT,
  `ci` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `nombres` varchar(60) COLLATE utf8mb4_unicode_ci NOT NULL,
  `apellido_paterno` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `apellido_materno` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `telefono` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `direccion` varchar(150) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `correo` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado` tinyint(1) NOT NULL DEFAULT '1',
  `fecha_registro` date NOT NULL,
  PRIMARY KEY (`id_cliente`),
  UNIQUE KEY `ci` (`ci`)
) ENGINE=InnoDB AUTO_INCREMENT=26 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cliente`
--

LOCK TABLES `cliente` WRITE;
/*!40000 ALTER TABLE `cliente` DISABLE KEYS */;
INSERT INTO `cliente` VALUES (1,'12345678','Juan Carlos','Pérez','Gómez','76543210','Zona San Martín, Potosí','juan.carlos@kity.com',1,'2026-07-30'),(6,'123789','Papu','Torrez','BRT','789546','pop456','lol@gmail.com',1,'2026-08-08'),(7,'8557216','Helen Yenis','SIñani','Rodriguez','61919131',NULL,NULL,1,'2026-08-09'),(8,'1089774','Alberto','Mamani','Quispe','78945612',NULL,NULL,1,'2026-08-10'),(9,'8554892','boris','quispe','mamani','72396401',NULL,NULL,1,'2026-08-10'),(10,'53538538','santiago','huanca','colque','52525585',NULL,NULL,1,'2026-08-11'),(11,'78945665','Pedro','Mamani',NULL,'7845129',NULL,NULL,0,'2026-08-13'),(12,'3678454','James','Montavo',NULL,'79895132',NULL,NULL,1,'2026-08-13'),(13,'123546','Lonvardo','Pepe','Rodriguez','78945612',NULL,NULL,1,'2026-08-13'),(14,'13662835','Alex Ander','Yucra','Condori','72435150',NULL,NULL,1,'2026-08-13'),(16,'98765425','Franco','Nuñez','Gutierrez','7845123','Nueva terminal','Franco@gmail.com',1,'2026-08-13'),(17,'99999999','Cliente','Prueba','Final','70000000','Zona Central','prueba@kity.com',1,'2026-08-13'),(18,'7878787','pepe','pepe','epepe','78745121',NULL,NULL,1,'2026-08-13'),(19,'456789123','yuyuy','yuyuj','brbrbr','78897654',NULL,NULL,1,'2026-08-13'),(20,'4548787','eduardo','pozo','mamani','963258',NULL,NULL,1,'2026-08-13'),(21,'2025457','Carlos','Villamil','Mamani','4556897',NULL,NULL,1,'2026-08-17'),(22,'88888888','Prueba','Sistema','Final','71111111','Zona Central','prueba.final@kity.com',0,'2026-08-17'),(23,'123456','qqq','rrrrr','pppp','7894561',NULL,NULL,1,'2026-08-17'),(25,'112222','aaa','unooo',NULL,NULL,NULL,NULL,0,'2026-08-18');
/*!40000 ALTER TABLE `cliente` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `contrato`
--

DROP TABLE IF EXISTS `contrato`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `contrato` (
  `id_contrato` int NOT NULL AUTO_INCREMENT,
  `id_prestamo` int NOT NULL,
  `numero_contrato` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `fecha_emision` date NOT NULL,
  `lugar_emision` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `monto_contrato` double NOT NULL,
  `condiciones` text COLLATE utf8mb4_unicode_ci NOT NULL,
  `observaciones` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `fecha_registro` date NOT NULL,
  PRIMARY KEY (`id_contrato`),
  UNIQUE KEY `numero_contrato` (`numero_contrato`),
  KEY `fk_contrato_prestamo` (`id_prestamo`),
  CONSTRAINT `fk_contrato_prestamo` FOREIGN KEY (`id_prestamo`) REFERENCES `prestamo` (`id_prestamo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `contrato`
--

LOCK TABLES `contrato` WRITE;
/*!40000 ALTER TABLE `contrato` DISABLE KEYS */;
/*!40000 ALTER TABLE `contrato` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `garantia`
--

DROP TABLE IF EXISTS `garantia`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `garantia` (
  `id_garantia` int NOT NULL AUTO_INCREMENT,
  `id_cliente` int NOT NULL,
  `codigo_garantia` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `tipo` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `descripcion` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `marca` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `modelo` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `serie` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `color` varchar(30) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `valor_estimado` double NOT NULL,
  `observaciones` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `fecha_registro` date NOT NULL,
  PRIMARY KEY (`id_garantia`),
  UNIQUE KEY `codigo_garantia` (`codigo_garantia`),
  UNIQUE KEY `serie` (`serie`),
  KEY `fk_garantia_cliente` (`id_cliente`),
  CONSTRAINT `fk_garantia_cliente` FOREIGN KEY (`id_cliente`) REFERENCES `cliente` (`id_cliente`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=27 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `garantia`
--

LOCK TABLES `garantia` WRITE;
/*!40000 ALTER TABLE `garantia` DISABLE KEYS */;
INSERT INTO `garantia` VALUES (1,6,'GAR-001','Teléfono celular','Teléfono celular en buen estado','Samsung','Galaxy A55','SN-GALAXY-A55-001','Negro',3800,'Equipo actualizado, con cargador original y caja','LIBERADA','2026-07-30'),(8,1,'GAR-002','computadora portatil','laptop lenovo','lenovo','IdeaPad','LEN-002','color gris',5000,NULL,'LIBERADA','2026-08-07'),(10,1,'GAR-003','un celular','celular motorola','motorola','moto g12','moto12212','rosa',500,NULL,'EMPEÑADA','2026-08-08'),(11,6,'GAR-004','herramientas','taladros, moledoras, sierras','ingico, crown, anteser','TS, MS',NULL,'amarrillo, verde, gris',700,'usuados','LIBERADA','2026-08-08'),(12,1,'GAR-005','laptop','computadora','msi','msi tuf gaming','msi-123','negro',2000,'usada en buen estado','EMPEÑADA','2026-08-09'),(13,1,'GAR-006','Un celular','celular','samsung','sm-303030',NULL,'gris',200,NULL,'EMPEÑADA','2026-08-10'),(14,8,'GAR-007','herramienta','taladro','susu',NULL,NULL,'verde oscuro',800,'usada','LIBERADA','2026-08-10'),(15,9,'GAR-008','ELCTRODOMESTICO','LICUADORA','OSTER',NULL,NULL,NULL,200,NULL,'EMPEÑADA','2026-08-10'),(16,10,'GAR-009','gas','garafafa',NULL,NULL,NULL,NULL,200,'usada','EMPEÑADA','2026-08-11'),(17,17,'GAR-0010','CELULAR','Samsung Galaxy de prueba','Samsung','A54','TEST-GAR-001','Negro',1000,'Garantía para prueba integral final','LIBERADA','2026-08-13'),(18,7,'GAR-0011','herramientas','herramientas usadas pero fucionan','Babozzi, Crown',NULL,NULL,NULL,500,'Usadas','DISPONIBLE','2026-08-13'),(19,17,'GAR-0012','multimendia','dvd','sony',NULL,NULL,NULL,100,'nueva','EMPEÑADA','2026-08-13'),(20,21,'GAR-0013','laptop','usada','lenovo',NULL,NULL,NULL,1000,NULL,'EMPEÑADA','2026-08-13'),(21,21,'GAR-0014','Telefono nuevo','Tecno Spark 50','TECNO',NULL,NULL,'gris oscuro',500,'nuevo','DISPONIBLE','2026-08-17'),(24,25,'GAR-0015','aaa','aaaunooo','aaauuuu',NULL,NULL,NULL,1000,NULL,'DISPONIBLE','2026-08-18'),(25,23,'GAR-0016','celular','prueba de relacion de cliente','samsung','a54','TEST-REL-001',NULL,800,NULL,'VENDIDA','2026-08-18'),(26,16,'GAR-0017','Celular','Celular Tecno Spark 50','tecno',NULL,NULL,NULL,1000,NULL,'DISPONIBLE','2026-08-18');
/*!40000 ALTER TABLE `garantia` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pago`
--

DROP TABLE IF EXISTS `pago`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pago` (
  `id_pago` int NOT NULL AUTO_INCREMENT,
  `id_prestamo` int NOT NULL,
  `numero_recibo` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `fecha_pago` date NOT NULL,
  `monto_pago` double NOT NULL,
  `monto_interes` double NOT NULL DEFAULT '0',
  `monto_capital` double NOT NULL DEFAULT '0',
  `saldo_restante` double NOT NULL,
  `tipo_pago` varchar(30) COLLATE utf8mb4_unicode_ci NOT NULL,
  `observaciones` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `fecha_registro` date NOT NULL,
  PRIMARY KEY (`id_pago`),
  UNIQUE KEY `numero_recibo` (`numero_recibo`),
  KEY `fk_pago_prestamo` (`id_prestamo`),
  CONSTRAINT `fk_pago_prestamo` FOREIGN KEY (`id_prestamo`) REFERENCES `prestamo` (`id_prestamo`)
) ENGINE=InnoDB AUTO_INCREMENT=27 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pago`
--

LOCK TABLES `pago` WRITE;
/*!40000 ALTER TABLE `pago` DISABLE KEYS */;
INSERT INTO `pago` VALUES (1,23,'REC-0001','2026-08-11',20,20,0,200,'PAGO PARCIAL',NULL,'2026-08-11'),(2,22,'REC-0002','2026-08-11',530,0,530,0,'PAGO TOTAL',NULL,'2026-08-11'),(3,1,'REC-0003','2026-08-11',500,240,260,1740,'PAGO PARCIAL',NULL,'2026-08-11'),(4,21,'REC-0004','2026-08-11',50,50,0,830,'PAGO PARCIAL',NULL,'2026-08-11'),(5,21,'REC-0005','2026-08-12',880,80,800,0,'PAGO TOTAL',NULL,'2026-08-12'),(6,1,'REC-0006','2026-08-12',1740,0,1740,0,'PAGO TOTAL',NULL,'2026-08-12'),(7,14,'REC-0007','2026-08-12',350,70,280,420,'PAGO PARCIAL',NULL,'2026-08-12'),(8,16,'REC-0008','2026-08-12',120,20,100,100,'PAGO PARCIAL',NULL,'2026-08-12'),(9,19,'REC-0009','2026-08-12',42,22,20,200,'PAGO PARCIAL',NULL,'2026-08-12'),(10,26,'REC-0010','2026-08-12',2200,400,1800,2200,'PAGO PARCIAL',NULL,'2026-08-12'),(11,26,'REC-0011','2026-08-13',500,0,500,1700,'PAGO PARCIAL',NULL,'2026-08-13'),(12,26,'REC-0012','2026-08-13',700,0,700,1000,'PAGO PARCIAL',NULL,'2026-08-13'),(13,26,'REC-0013','2026-08-13',500,0,500,500,'PAGO PARCIAL',NULL,'2026-08-13'),(14,28,'REC-0014','2026-08-13',150,100,50,950,'PAGO PARCIAL',NULL,'2026-08-13'),(15,28,'REC-0015','2026-08-13',200,95,105,845,'PAGO PARCIAL',NULL,'2026-08-13'),(16,28,'REC-0016','2026-08-13',845,0,845,0,'PAGO TOTAL',NULL,'2026-08-13'),(17,29,'REC-0017','2026-08-17',55,5,50,450,'PAGO PARCIAL',NULL,'2026-08-17'),(18,30,'REC-0018','2026-08-17',300,50,250,250,'PAGO PARCIAL',NULL,'2026-08-17'),(19,31,'REC-0019','2026-08-17',150,50,100,400,'PAGO PARCIAL',NULL,'2026-08-17'),(20,31,'REC-0020','2026-08-17',100,40,60,340,'PAGO PARCIAL',NULL,'2026-08-17'),(21,31,'REC-0021','2026-08-17',340,0,340,0,'PAGO TOTAL',NULL,'2026-08-17'),(22,33,'REC-0022','2026-08-18',1100,100,1000,0,'PAGO TOTAL',NULL,'2026-08-18'),(23,35,'REC-0023','2026-08-20',550,50,500,0,'PAGO TOTAL',NULL,'2026-08-20'),(24,34,'REC-0024','2026-08-21',550,50,500,0,'PAGO TOTAL',NULL,'2026-08-21'),(25,14,'REC-0025','2026-08-21',200,42,158,262,'PAGO PARCIAL',NULL,'2026-08-21'),(26,14,'REC-0026','2026-08-21',262,0,262,0,'PAGO TOTAL',NULL,'2026-08-21');
/*!40000 ALTER TABLE `pago` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `prestamo`
--

DROP TABLE IF EXISTS `prestamo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `prestamo` (
  `id_prestamo` int NOT NULL AUTO_INCREMENT,
  `id_cliente` int NOT NULL,
  `id_usuario` int NOT NULL,
  `id_garantia` int NOT NULL,
  `codigo_prestamo` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `monto_prestamo` double NOT NULL,
  `tasa_interes` decimal(5,2) NOT NULL,
  `plazo` int NOT NULL,
  `fecha_prestamo` date NOT NULL,
  `fecha_vencimiento` date NOT NULL,
  `saldo_pendiente` double NOT NULL,
  `interes_pendiente` double NOT NULL DEFAULT '0',
  `observaciones` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `fecha_registro` date NOT NULL,
  PRIMARY KEY (`id_prestamo`),
  UNIQUE KEY `codigo_prestamo` (`codigo_prestamo`),
  KEY `fk_prestamo_cliente` (`id_cliente`),
  KEY `fk_prestamo_usuario` (`id_usuario`),
  KEY `fk_prestamo_garantia` (`id_garantia`),
  CONSTRAINT `fk_prestamo_cliente` FOREIGN KEY (`id_cliente`) REFERENCES `cliente` (`id_cliente`),
  CONSTRAINT `fk_prestamo_garantia` FOREIGN KEY (`id_garantia`) REFERENCES `garantia` (`id_garantia`),
  CONSTRAINT `fk_prestamo_usuario` FOREIGN KEY (`id_usuario`) REFERENCES `usuario` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=36 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `prestamo`
--

LOCK TABLES `prestamo` WRITE;
/*!40000 ALTER TABLE `prestamo` DISABLE KEYS */;
INSERT INTO `prestamo` VALUES (1,1,1,1,'PRE-001',2800,12.00,6,'2026-08-04','2027-05-04',0,0,'Préstamo actualizado con nuevas condiciones','CANCELADO','2026-08-04'),(9,1,1,10,'PRE-002',500,10.00,1,'2026-08-08','2026-09-08',0,0,NULL,'CANCELADO','2026-08-08'),(11,1,8,8,'PRE-003',220,1.00,1,'2026-08-08','2026-09-08',0,0,NULL,'CANCELADO','2026-08-08'),(12,1,9,10,'PRE-004',440,10.00,1,'2026-08-08','2026-09-08',0,0,NULL,'CANCELADO','2026-08-08'),(13,6,8,11,'PRE-005',700,10.00,1,'2026-08-08','2026-09-08',0,0,NULL,'CANCELADO','2026-08-08'),(14,6,8,1,'PRE-006',700,10.00,1,'2026-06-08','2026-09-08',0,0,NULL,'CANCELADO','2026-08-08'),(15,7,8,12,'PRE-007',2000,10.00,1,'2026-08-09','2026-09-09',0,0,NULL,'CANCELADO','2026-08-09'),(16,1,1,13,'PRE-008',200,10.00,1,'2026-08-10','2026-09-10',100,0,'usado','ACTIVO','2026-08-10'),(17,1,1,13,'PRE-009',220,10.00,1,'2026-08-10','2026-10-10',220,22,NULL,'ACTIVO','2026-08-10'),(18,1,1,12,'PRE-010',200,10.00,1,'2026-08-10','2026-10-10',200,20,NULL,'ACTIVO','2026-08-10'),(19,1,8,12,'PRE-011',220,10.00,1,'2026-08-10','2026-09-10',200,0,NULL,'ACTIVO','2026-08-10'),(20,1,8,10,'PRE-012',440,10.00,1,'2026-08-10','2026-10-10',440,44,NULL,'ACTIVO','2026-08-10'),(21,1,1,8,'PRE-013',800,10.00,1,'2026-08-10','2027-01-10',0,0,NULL,'CANCELADO','2026-08-10'),(22,8,8,14,'PRE-014',800,10.00,1,'2026-08-10','2026-10-10',0,0,'cliente nuevo','CANCELADO','2026-08-10'),(23,9,9,15,'PRE-015',200,10.00,1,'2026-08-10','2026-10-10',200,0,NULL,'ACTIVO','2026-08-10'),(24,1,1,12,'PRE-016',200,10.00,1,'2026-07-11','2026-09-11',200,20,NULL,'ACTIVO','2026-08-11'),(25,10,11,16,'PRE-017',200,10.00,1,'2026-08-11','2026-10-11',200,20,NULL,'ACTIVO','2026-08-11'),(26,7,8,13,'PRE-0018',4000,10.00,1,'2026-08-12','2026-09-12',500,0,'es un cliente consitudinariio','ACTIVO','2026-08-12'),(27,17,8,19,'PRE-0019',1000,10.00,1,'2026-08-13','2026-10-13',1000,100,'Prueba integral final','ACTIVO','2026-08-13'),(28,17,1,17,'PRE-0020',1000,10.00,1,'2026-08-13','2026-10-13',0,0,NULL,'CANCELADO','2026-08-13'),(29,21,1,20,'PRE-0021',500,10.00,1,'2026-08-17','2026-09-17',450,0,'Cliente Nuevo','ACTIVO','2026-08-17'),(30,21,1,20,'PRE-0022',500,10.00,1,'2026-08-17','2026-09-17',250,0,NULL,'ACTIVO','2026-08-17'),(31,22,1,20,'PRE-0023',500,10.00,1,'2026-08-17','2026-10-17',0,0,'Prueba Integral Final','CANCELADO','2026-08-17'),(32,23,1,20,'PRE-0024',15000,10.00,1,'2026-08-17','2026-09-17',15000,1500,NULL,'ACTIVO','2026-08-17'),(33,25,1,24,'PRE-0025',1000,10.00,1,'2026-08-18','2026-09-18',0,0,'A1','CANCELADO','2026-08-18'),(34,16,1,26,'PRE-0026',500,10.00,1,'2026-08-18','2026-09-18',0,0,NULL,'CANCELADO','2026-08-18'),(35,21,1,21,'PRE-0027',500,10.00,1,'2026-08-20','2026-09-20',0,0,NULL,'CANCELADO','2026-08-20');
/*!40000 ALTER TABLE `prestamo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `renovacion`
--

DROP TABLE IF EXISTS `renovacion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `renovacion` (
  `id_renovacion` int NOT NULL AUTO_INCREMENT,
  `id_prestamo` int NOT NULL,
  `id_usuario` int NOT NULL,
  `codigo_renovacion` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `numero_renovacion` int NOT NULL,
  `fecha_renovacion` date NOT NULL,
  `capital_base` double NOT NULL,
  `tasa_interes` decimal(5,2) NOT NULL,
  `monto_interes` double NOT NULL,
  `meses_renovados` int NOT NULL DEFAULT '1',
  `fecha_vencimiento_anterior` date NOT NULL,
  `nueva_fecha_vencimiento` date NOT NULL,
  `observaciones` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `fecha_registro` date NOT NULL,
  PRIMARY KEY (`id_renovacion`),
  UNIQUE KEY `codigo_renovacion` (`codigo_renovacion`),
  UNIQUE KEY `uq_renovacion_numero` (`id_prestamo`,`numero_renovacion`),
  KEY `fk_renovacion_usuario` (`id_usuario`),
  CONSTRAINT `fk_renovacion_prestamo` FOREIGN KEY (`id_prestamo`) REFERENCES `prestamo` (`id_prestamo`),
  CONSTRAINT `fk_renovacion_usuario` FOREIGN KEY (`id_usuario`) REFERENCES `usuario` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `renovacion`
--

LOCK TABLES `renovacion` WRITE;
/*!40000 ALTER TABLE `renovacion` DISABLE KEYS */;
INSERT INTO `renovacion` VALUES (1,14,1,'REN-0001',1,'2026-08-08',700,10.00,70,1,'2026-09-08','2026-10-08',NULL,'2026-08-08'),(2,14,1,'REN-0002',2,'2026-08-09',700,10.00,70,1,'2026-10-08','2026-11-08',NULL,'2026-08-09'),(3,1,1,'REN-0003',1,'2026-08-09',2500,12.00,300,1,'2027-02-04','2027-03-04',NULL,'2026-08-09'),(4,1,1,'REN-0004',2,'2026-08-09',2500,12.00,300,1,'2027-03-04','2027-04-04',NULL,'2026-08-09'),(5,1,1,'REN-0005',3,'2026-08-10',2000,12.00,240,1,'2027-04-04','2027-05-04','se renovo el de dos dias','2026-08-10'),(6,22,8,'REN-0006',1,'2026-08-10',800,10.00,80,1,'2026-09-10','2026-10-10',NULL,'2026-08-10'),(7,20,8,'REN-0007',1,'2026-08-10',440,10.00,44,1,'2026-09-10','2026-10-10',NULL,'2026-08-10'),(8,21,8,'REN-0008',1,'2026-08-10',800,10.00,80,1,'2026-09-10','2026-10-10',NULL,'2026-08-10'),(9,23,9,'REN-0009',1,'2026-08-10',200,10.00,20,1,'2026-09-10','2026-10-10','PAGO ANTES DEL MES','2026-08-10'),(10,21,1,'REN-0010',2,'2026-08-11',800,10.00,80,1,'2026-10-10','2026-11-10',NULL,'2026-08-11'),(11,21,1,'REN-0011',3,'2026-08-12',800,10.00,30,1,'2026-11-10','2026-12-10',NULL,'2026-08-12'),(12,21,1,'REN-0012',4,'2026-08-12',800,10.00,80,1,'2026-12-10','2027-01-10',NULL,'2026-08-12'),(13,17,1,'REN-0013',1,'2026-08-12',220,10.00,22,1,'2026-09-10','2026-10-10',NULL,'2026-08-12'),(14,25,1,'REN-0014',1,'2026-08-13',200,10.00,20,1,'2026-09-11','2026-10-11',NULL,'2026-08-13'),(15,18,1,'REN-0015',1,'2026-08-13',200,10.00,20,1,'2026-09-10','2026-10-10',NULL,'2026-08-13'),(16,28,1,'REN-0016',1,'2026-08-13',950,10.00,0,1,'2026-09-13','2026-10-13',NULL,'2026-08-13'),(17,27,1,'REN-0017',1,'2026-08-13',1000,10.00,100,1,'2026-09-13','2026-10-13',NULL,'2026-08-13'),(18,31,1,'REN-0018',1,'2026-08-17',400,10.00,0,1,'2026-09-17','2026-10-17',NULL,'2026-08-17'),(19,24,1,'REN-0019',1,'2026-08-17',200,10.00,20,1,'2026-08-11','2026-09-11',NULL,'2026-08-17'),(20,14,1,'REN-0020',3,'2026-08-21',420,10.00,0,1,'2026-07-08','2026-08-08',NULL,'2026-08-21'),(21,14,1,'REN-0021',4,'2026-08-21',420,10.00,42,1,'2026-08-08','2026-09-08',NULL,'2026-08-21');
/*!40000 ALTER TABLE `renovacion` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `id_usuario` int NOT NULL AUTO_INCREMENT,
  `usuario` varchar(30) COLLATE utf8mb4_unicode_ci NOT NULL,
  `contrasena` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `nombres` varchar(60) COLLATE utf8mb4_unicode_ci NOT NULL,
  `ci` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `apellido_paterno` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `apellido_materno` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `telefono` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `correo` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `estado` tinyint(1) NOT NULL DEFAULT '1',
  `fecha_registro` date NOT NULL,
  PRIMARY KEY (`id_usuario`),
  UNIQUE KEY `usuario` (`usuario`),
  UNIQUE KEY `correo` (`correo`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (1,'admin','admin123','Administrador General',NULL,'Kity',NULL,'71111111','administrador@kity.com',1,'2026-07-29'),(8,'elronny','elronny','Ronny Eduardo','10470733','Moruno','Erquicia','76160259','morunoronny61@gmail.com',1,'2026-08-08'),(9,'tupapi','tupapi','Jhoon','8554892','Monzon','Erquicia','63715397','jhonfermonzon@gmail.com',1,'2026-08-08'),(10,'alexandra','123456','Alexa',NULL,'Coco','Zeballos','78945612','coca@gmail.com',1,'2026-08-08'),(11,'princesa','nevadita','Nieves','3674442','Erquicia','Mamani','71812030','nieveserquicia@gmail.com',1,'2026-08-11');
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;
SET @@SESSION.SQL_LOG_BIN = @MYSQLDUMP_TEMP_LOG_BIN;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-08-24 17:22:52
