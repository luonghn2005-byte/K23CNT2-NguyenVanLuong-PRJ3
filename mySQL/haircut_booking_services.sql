-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: localhost    Database: haircut_booking
-- ------------------------------------------------------
-- Server version	9.5.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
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

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ '8d7dc6f4-cea8-11f0-9a70-544810d4acb6:1-100';

--
-- Table structure for table `services`
--

DROP TABLE IF EXISTS `services`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `services` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `description` text,
  `price` decimal(10,2) NOT NULL,
  `duration_minutes` int NOT NULL,
  `category` varchar(50) DEFAULT NULL,
  `category_id` bigint DEFAULT NULL,
  `image_url` varchar(255) DEFAULT NULL,
  `is_available` tinyint(1) DEFAULT '1',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `services`
--

LOCK TABLES `services` WRITE;
/*!40000 ALTER TABLE `services` DISABLE KEYS */;
INSERT INTO `services` VALUES (1,'Cắt tóc nam cơ bản','Cắt + gội + sấy + vuốt keo',80000.00,45,'Nam',1,NULL,1,'2025-12-01 12:19:26'),(2,'Cắt tóc nam cao cấp','Cắt + gội + ủ tóc + massage đầu + sấy + vuốt keo',120000.00,60,'Nam',1,NULL,1,'2025-12-01 12:19:26'),(3,'Cạo mặt massage','Cạo mặt sạch sẽ + massage mặt thư giãn',50000.00,30,'Nam',4,NULL,1,'2025-12-01 12:19:26'),(4,'Cắt tóc nữ','Cắt tỉa tóc nữ các kiểu',120000.00,60,'Nữ',2,NULL,1,'2025-12-01 12:19:26'),(5,'Nhuộm tóc nữ','Nhuộm màu theo yêu cầu',300000.00,120,'Nữ',2,NULL,1,'2025-12-01 12:19:26'),(6,'Uốn tóc nữ','Uốn tóc tự nhiên, không hóa chất độc hại',400000.00,150,'Nữ',2,NULL,1,'2025-12-01 12:19:26'),(7,'Cắt tóc trẻ em','Cắt tóc cho bé trai/bé gái',60000.00,30,'Trẻ em',5,NULL,1,'2025-12-01 12:19:26'),(8,'Gội đầu dưỡng sinh','Gội đầu với dầu gội thảo dược + massage đầu',70000.00,40,'Chăm sóc',3,NULL,1,'2025-12-01 12:19:26');
/*!40000 ALTER TABLE `services` ENABLE KEYS */;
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

-- Dump completed on 2025-12-01 23:28:00
