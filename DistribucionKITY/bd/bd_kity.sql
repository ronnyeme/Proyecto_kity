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
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `auditoria`
--

LOCK TABLES `auditoria` WRITE;
/*!40000 ALTER TABLE `auditoria` DISABLE KEYS */;
INSERT INTO `auditoria` VALUES (1,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-24','17:25:40'),(2,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-24','17:58:35'),(3,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-24','18:00:54'),(4,1,'REGISTRAR_CLIENTE','Registró al cliente Ronny Moruno con CI 10470733','2026-08-24','18:03:19'),(5,1,'REGISTRAR_GARANTIA','Registró la garantía GAR-0001 - Samsun A50','2026-08-24','18:04:49'),(6,1,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-0001 por Bs. 1000.0. Interés inicial: Bs. 100.0. Garantía ID 1 pasó a EMPEÑADA.','2026-08-24','18:05:27'),(7,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-24','18:08:12'),(8,1,'ACTUALIZAR_CLIENTE','Actualizó los datos del cliente con CI 10470733','2026-08-24','18:08:28'),(9,8,'LOGIN','Inicio de sesión correcto del usuario elronny','2026-08-24','18:14:06'),(10,8,'RENOVAR_PRESTAMO','Renovó el préstamo ID 1. Interés pendiente anterior pagado: Bs. 100.0. Capital pendiente: Bs. 1000.0. Nuevo interés pendiente: Bs. 100.0. Vencimiento anterior: 2026-09-24. Nuevo vencimiento: 2026-10-24','2026-08-24','18:14:17'),(11,8,'REGISTRAR_PAGO','Registró un pago parcial del préstamo ID 1 por Bs. 500.0. Aplicado a interés: Bs. 100.0. Aplicado a capital: Bs. 400.0. Capital pendiente: Bs. 600.0. Interés pendiente: Bs. 0.0. Total pendiente: Bs. 600.0','2026-08-24','18:15:23'),(12,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-24','18:19:13'),(13,1,'ACTUALIZAR_USUARIO','Actualizó los datos del usuario Alexandra','2026-08-24','18:38:25'),(14,10,'LOGIN','Inicio de sesión correcto del usuario Alexandra','2026-08-24','18:39:06'),(15,10,'LOGIN','Inicio de sesión correcto del usuario Alexandra','2026-08-24','18:48:54'),(16,10,'LOGIN','Inicio de sesión correcto del usuario Alexandra','2026-08-24','19:12:54'),(17,10,'REGISTRAR_CLIENTE','Registró al cliente Juan Jose Toribio con CI 12591246','2026-08-24','19:15:44'),(18,10,'REGISTRAR_GARANTIA','Registró la garantía GAR-0001 - un taladro inalambrico mas enchufe','2026-08-24','19:18:44'),(19,10,'REGISTRAR_PRESTAMO','Registró el préstamo PRE-0001 por Bs. 100.0. Interés inicial: Bs. 10.0. Garantía ID 1 pasó a EMPEÑADA.','2026-08-24','19:20:17'),(20,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-24','20:34:25'),(21,1,'LOGIN','Inicio de sesión correcto del usuario admin','2026-08-24','20:37:31'),(22,8,'LOGIN','Inicio de sesión correcto del usuario elronny','2026-08-24','22:17:16');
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
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cliente`
--

LOCK TABLES `cliente` WRITE;
/*!40000 ALTER TABLE `cliente` DISABLE KEYS */;
INSERT INTO `cliente` VALUES (1,'12591246','Juan Jose','Toribio','Vela',NULL,NULL,NULL,1,'2026-08-24');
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
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `garantia`
--

LOCK TABLES `garantia` WRITE;
/*!40000 ALTER TABLE `garantia` DISABLE KEYS */;
INSERT INTO `garantia` VALUES (1,1,'GAR-0001','herramienta','un taladro inalambrico mas enchufe',NULL,NULL,NULL,NULL,200,'usado','EMPEÑADA','2026-08-24');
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
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pago`
--

LOCK TABLES `pago` WRITE;
/*!40000 ALTER TABLE `pago` DISABLE KEYS */;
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
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `prestamo`
--

LOCK TABLES `prestamo` WRITE;
/*!40000 ALTER TABLE `prestamo` DISABLE KEYS */;
INSERT INTO `prestamo` VALUES (1,1,10,1,'PRE-0001',100,10.00,1,'2026-08-24','2026-09-24',100,10,'cliente nuevo','ACTIVO','2026-08-24');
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
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `renovacion`
--

LOCK TABLES `renovacion` WRITE;
/*!40000 ALTER TABLE `renovacion` DISABLE KEYS */;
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
INSERT INTO `usuario` VALUES (1,'admin','admin123','Administrador General',NULL,'Kity',NULL,'71111111','administrador@kity.com',1,'2026-07-29'),(8,'elronny','elronny','Ronny Eduardo','10470733','Moruno','Erquicia','76160259','morunoronny61@gmail.com',1,'2026-08-08'),(9,'tupapi','tupapi','Jhoon','8554892','Monzon','Erquicia','63715397','jhonfermonzon@gmail.com',1,'2026-08-08'),(10,'Alexandra','federico','Alexandra','8633670','Coca','Zeballos','64348448','cocazeballosalexandra@gmail.com',1,'2026-08-08'),(11,'princesa','nevadita','Nieves','3674442','Erquicia','Mamani','71812030','nieveserquicia@gmail.com',1,'2026-08-11');
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-08-24 22:19:45
