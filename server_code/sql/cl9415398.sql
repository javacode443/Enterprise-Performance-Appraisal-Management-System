-- MySQL dump 10.13  Distrib 5.7.31, for Linux (x86_64)
--
-- Host: localhost    Database: cl9415398
-- ------------------------------------------------------
-- Server version	5.7.31

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `cl9415398`
--

/*!40000 DROP DATABASE IF EXISTS `cl9415398`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `cl9415398` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `cl9415398`;

--
-- Table structure for table `chengjigonggao`
--

DROP TABLE IF EXISTS `chengjigonggao`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `chengjigonggao` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `biaoti` varchar(200) NOT NULL COMMENT '标题',
  `fengmian` longtext COMMENT '封面',
  `wenjian` longtext COMMENT '文件',
  `neirong` longtext COMMENT '内容',
  `faburiqi` date DEFAULT NULL COMMENT '发布日期',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=157 DEFAULT CHARSET=utf8 COMMENT='成绩公告';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chengjigonggao`
--

LOCK TABLES `chengjigonggao` WRITE;
/*!40000 ALTER TABLE `chengjigonggao` DISABLE KEYS */;
INSERT INTO `chengjigonggao` VALUES (151,'2023-12-29 17:50:38','标题1','file/chengjigonggaoFengmian1.jpg,file/chengjigonggaoFengmian2.jpg,file/chengjigonggaoFengmian3.jpg','','内容1','2023-12-30'),(152,'2023-12-29 17:50:38','标题2','file/chengjigonggaoFengmian2.jpg,file/chengjigonggaoFengmian3.jpg,file/chengjigonggaoFengmian4.jpg','','内容2','2023-12-30'),(153,'2023-12-29 17:50:38','标题3','file/chengjigonggaoFengmian3.jpg,file/chengjigonggaoFengmian4.jpg,file/chengjigonggaoFengmian5.jpg','','内容3','2023-12-30'),(154,'2023-12-29 17:50:38','标题4','file/chengjigonggaoFengmian4.jpg,file/chengjigonggaoFengmian5.jpg,file/chengjigonggaoFengmian6.jpg','','内容4','2023-12-30'),(155,'2023-12-29 17:50:38','标题5','file/chengjigonggaoFengmian5.jpg,file/chengjigonggaoFengmian6.jpg,file/chengjigonggaoFengmian7.jpg','','内容5','2023-12-30'),(156,'2023-12-29 17:50:38','标题6','file/chengjigonggaoFengmian6.jpg,file/chengjigonggaoFengmian7.jpg,file/chengjigonggaoFengmian8.jpg','','内容6','2023-12-30');
/*!40000 ALTER TABLE `chengjigonggao` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `config`
--

DROP TABLE IF EXISTS `config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '配置参数名称',
  `value` varchar(100) DEFAULT NULL COMMENT '配置参数值',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 COMMENT='配置文件';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,'swiper1','file/swiperPicture1.jpg'),(2,'swiper2','file/swiperPicture2.jpg'),(3,'swiper3','file/swiperPicture3.jpg');
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `danweilingdao`
--

DROP TABLE IF EXISTS `danweilingdao`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `danweilingdao` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `lingdaozhanghao` varchar(200) NOT NULL COMMENT '领导账号',
  `lingdaomima` varchar(200) NOT NULL COMMENT '领导密码',
  `lingdaoxingming` varchar(200) NOT NULL COMMENT '领导姓名',
  `touxiang` longtext COMMENT '头像',
  `xingbie` varchar(200) DEFAULT NULL COMMENT '性别',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  `qiyemingcheng` varchar(200) DEFAULT NULL COMMENT '企业名称',
  PRIMARY KEY (`id`),
  UNIQUE KEY `lingdaozhanghao` (`lingdaozhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=1703873335782 DEFAULT CHARSET=utf8 COMMENT='单位领导';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `danweilingdao`
--

LOCK TABLES `danweilingdao` WRITE;
/*!40000 ALTER TABLE `danweilingdao` DISABLE KEYS */;
INSERT INTO `danweilingdao` VALUES (51,'2023-12-29 17:50:38','领导账号1','e10adc3949ba59abbe56e057f20f883e','领导姓名1','file/danweilingdaoTouxiang1.jpg','男','19819881111','企业名称1'),(52,'2023-12-29 17:50:38','领导账号2','e10adc3949ba59abbe56e057f20f883e','领导姓名2','file/danweilingdaoTouxiang2.jpg','男','19819881112','企业名称2'),(53,'2023-12-29 17:50:38','领导账号3','e10adc3949ba59abbe56e057f20f883e','领导姓名3','file/danweilingdaoTouxiang3.jpg','男','19819881113','企业名称3'),(54,'2023-12-29 17:50:38','领导账号4','e10adc3949ba59abbe56e057f20f883e','领导姓名4','file/danweilingdaoTouxiang4.jpg','男','19819881114','企业名称4'),(55,'2023-12-29 17:50:38','领导账号5','e10adc3949ba59abbe56e057f20f883e','领导姓名5','file/danweilingdaoTouxiang5.jpg','男','19819881115','企业名称5'),(56,'2023-12-29 17:50:38','领导账号6','e10adc3949ba59abbe56e057f20f883e','领导姓名6','file/danweilingdaoTouxiang6.jpg','男','19819881116','企业名称6'),(1703873335781,'2023-12-29 18:08:55','444','550a141f12de6341fba65b0ad0433500','嘟嘟','file/1703873329215.jpg','女','13666666666','峰峰集团');
/*!40000 ALTER TABLE `danweilingdao` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kaohehuping`
--

DROP TABLE IF EXISTS `kaohehuping`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `kaohehuping` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xiangmumingcheng` varchar(200) DEFAULT NULL COMMENT '项目名称',
  `kaoheleibie` varchar(200) DEFAULT NULL COMMENT '考核类别',
  `xiangmutupian` longtext COMMENT '项目图片',
  `xiangmushuoming` longtext COMMENT '项目说明',
  `zipingpingfen` varchar(200) DEFAULT NULL COMMENT '自评评分',
  `zipingyiju` longtext COMMENT '自评依据',
  `yuangongzhanghao` varchar(200) DEFAULT NULL COMMENT '员工账号',
  `yuangongxingming` varchar(200) DEFAULT NULL COMMENT '员工姓名',
  `qiyemingcheng` varchar(200) DEFAULT NULL COMMENT '企业名称',
  `zuzhangzhanghao` varchar(200) DEFAULT NULL COMMENT '组长账号',
  `zuzhangxingming` varchar(200) DEFAULT NULL COMMENT '组长姓名',
  `hupingyuangong` varchar(200) DEFAULT NULL COMMENT '互评员工',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1703873389132 DEFAULT CHARSET=utf8 COMMENT='考核互评';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kaohehuping`
--

LOCK TABLES `kaohehuping` WRITE;
/*!40000 ALTER TABLE `kaohehuping` DISABLE KEYS */;
INSERT INTO `kaohehuping` VALUES (101,'2023-12-29 17:50:38','项目名称1','考核类别1','file/kaohehupingXiangmutupian1.jpg,file/kaohehupingXiangmutupian2.jpg,file/kaohehupingXiangmutupian3.jpg','项目说明1','1','自评依据1','员工账号1','员工姓名1','企业名称1','组长账号1','组长姓名1','互评员工1'),(102,'2023-12-29 17:50:38','项目名称2','考核类别2','file/kaohehupingXiangmutupian2.jpg,file/kaohehupingXiangmutupian3.jpg,file/kaohehupingXiangmutupian4.jpg','项目说明2','1','自评依据2','员工账号2','员工姓名2','企业名称2','组长账号2','组长姓名2','互评员工2'),(103,'2023-12-29 17:50:38','项目名称3','考核类别3','file/kaohehupingXiangmutupian3.jpg,file/kaohehupingXiangmutupian4.jpg,file/kaohehupingXiangmutupian5.jpg','项目说明3','1','自评依据3','员工账号3','员工姓名3','企业名称3','组长账号3','组长姓名3','互评员工3'),(104,'2023-12-29 17:50:38','项目名称4','考核类别4','file/kaohehupingXiangmutupian4.jpg,file/kaohehupingXiangmutupian5.jpg,file/kaohehupingXiangmutupian6.jpg','项目说明4','1','自评依据4','员工账号4','员工姓名4','企业名称4','组长账号4','组长姓名4','互评员工4'),(105,'2023-12-29 17:50:38','项目名称5','考核类别5','file/kaohehupingXiangmutupian5.jpg,file/kaohehupingXiangmutupian6.jpg,file/kaohehupingXiangmutupian7.jpg','项目说明5','1','自评依据5','员工账号5','员工姓名5','企业名称5','组长账号5','组长姓名5','互评员工5'),(106,'2023-12-29 17:50:38','项目名称6','考核类别6','file/kaohehupingXiangmutupian6.jpg,file/kaohehupingXiangmutupian7.jpg,file/kaohehupingXiangmutupian8.jpg','项目说明6','1','自评依据6','员工账号6','员工姓名6','企业名称6','组长账号6','组长姓名6','互评员工6'),(1703873389131,'2023-12-29 18:09:48','考勤考核','考勤考核','file/kaohexiangmuXiangmutupian1.jpg,file/kaohexiangmuXiangmutupian2.jpg,file/kaohexiangmuXiangmutupian3.jpg','考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明','5','11111111111111111111111','111','李李','峰峰集团','333','晨晨','222');
/*!40000 ALTER TABLE `kaohehuping` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kaohejieguo`
--

DROP TABLE IF EXISTS `kaohejieguo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `kaohejieguo` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xiangmumingcheng` varchar(200) DEFAULT NULL COMMENT '项目名称',
  `kaoheleibie` varchar(200) DEFAULT NULL COMMENT '考核类别',
  `xiangmutupian` longtext COMMENT '项目图片',
  `xiangmushuoming` longtext COMMENT '项目说明',
  `zipingpingfen` int(11) DEFAULT NULL COMMENT '自评评分',
  `zipingyiju` longtext COMMENT '自评依据',
  `yuangongzhanghao` varchar(200) DEFAULT NULL COMMENT '员工账号',
  `yuangongxingming` varchar(200) DEFAULT NULL COMMENT '员工姓名',
  `qiyemingcheng` varchar(200) DEFAULT NULL COMMENT '企业名称',
  `hupingpingfen` int(11) DEFAULT NULL COMMENT '互评评分',
  `hupingyiju` longtext COMMENT '互评依据',
  `hupingyuangong` varchar(200) DEFAULT NULL COMMENT '互评员工',
  `zuzhangzhanghao` varchar(200) DEFAULT NULL COMMENT '组长账号',
  `zuzhangxingming` varchar(200) DEFAULT NULL COMMENT '组长姓名',
  `xiaozukoufen` int(11) DEFAULT NULL COMMENT '小组扣分',
  `koufenyiju` longtext COMMENT '扣分依据',
  `sfsh` varchar(200) DEFAULT NULL COMMENT '是否审核',
  `shhf` longtext COMMENT '回复内容',
  `lingdaozhanghao` varchar(200) DEFAULT NULL COMMENT '领导账号',
  `lingdaoxingming` varchar(200) DEFAULT NULL COMMENT '领导姓名',
  `lingdaopingfen` int(11) DEFAULT NULL COMMENT '领导评分',
  `pingfenyiju` longtext COMMENT '评分依据',
  `kaohejieguo` varchar(200) DEFAULT NULL COMMENT '考核结果',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1703873574053 DEFAULT CHARSET=utf8 COMMENT='考核结果';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kaohejieguo`
--

LOCK TABLES `kaohejieguo` WRITE;
/*!40000 ALTER TABLE `kaohejieguo` DISABLE KEYS */;
INSERT INTO `kaohejieguo` VALUES (141,'2023-12-29 17:50:38','项目名称1','考核类别1','file/kaohejieguoXiangmutupian1.jpg,file/kaohejieguoXiangmutupian2.jpg,file/kaohejieguoXiangmutupian3.jpg','项目说明1',1,'自评依据1','员工账号1','员工姓名1','企业名称1',1,'互评依据1','互评员工1','组长账号1','组长姓名1',0,'扣分依据1','是','','领导账号1','领导姓名1',1,'评分依据1','A'),(142,'2023-12-29 17:50:38','项目名称2','考核类别2','file/kaohejieguoXiangmutupian2.jpg,file/kaohejieguoXiangmutupian3.jpg,file/kaohejieguoXiangmutupian4.jpg','项目说明2',1,'自评依据2','员工账号2','员工姓名2','企业名称2',1,'互评依据2','互评员工2','组长账号2','组长姓名2',0,'扣分依据2','是','','领导账号2','领导姓名2',1,'评分依据2','A'),(143,'2023-12-29 17:50:38','项目名称3','考核类别3','file/kaohejieguoXiangmutupian3.jpg,file/kaohejieguoXiangmutupian4.jpg,file/kaohejieguoXiangmutupian5.jpg','项目说明3',1,'自评依据3','员工账号3','员工姓名3','企业名称3',1,'互评依据3','互评员工3','组长账号3','组长姓名3',0,'扣分依据3','是','','领导账号3','领导姓名3',1,'评分依据3','A'),(144,'2023-12-29 17:50:38','项目名称4','考核类别4','file/kaohejieguoXiangmutupian4.jpg,file/kaohejieguoXiangmutupian5.jpg,file/kaohejieguoXiangmutupian6.jpg','项目说明4',1,'自评依据4','员工账号4','员工姓名4','企业名称4',1,'互评依据4','互评员工4','组长账号4','组长姓名4',0,'扣分依据4','是','','领导账号4','领导姓名4',1,'评分依据4','A'),(145,'2023-12-29 17:50:38','项目名称5','考核类别5','file/kaohejieguoXiangmutupian5.jpg,file/kaohejieguoXiangmutupian6.jpg,file/kaohejieguoXiangmutupian7.jpg','项目说明5',1,'自评依据5','员工账号5','员工姓名5','企业名称5',1,'互评依据5','互评员工5','组长账号5','组长姓名5',0,'扣分依据5','是','','领导账号5','领导姓名5',1,'评分依据5','A'),(146,'2023-12-29 17:50:38','项目名称6','考核类别6','file/kaohejieguoXiangmutupian6.jpg,file/kaohejieguoXiangmutupian7.jpg,file/kaohejieguoXiangmutupian8.jpg','项目说明6',1,'自评依据6','员工账号6','员工姓名6','企业名称6',1,'互评依据6','互评员工6','组长账号6','组长姓名6',0,'扣分依据6','是','','领导账号6','领导姓名6',1,'评分依据6','A'),(1703872989977,'2023-12-29 18:03:09','考勤考核','考勤考核','file/kaohexiangmuXiangmutupian1.jpg,file/kaohexiangmuXiangmutupian2.jpg,file/kaohexiangmuXiangmutupian3.jpg','考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明',5,'1111111111111111111111111111111111111','123','李李','峰峰集团',5,'2222222222222222222222222222222','111','222','晨晨',1,'33333333333333333333333333333333333','待审核','','333','嘟嘟',5,'44444444444444444444444444444444444','B'),(1703873574052,'2023-12-29 18:12:53','考勤考核','考勤考核','file/kaohexiangmuXiangmutupian1.jpg,file/kaohexiangmuXiangmutupian2.jpg,file/kaohexiangmuXiangmutupian3.jpg','考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明',5,'11111111111111111111111','111','李李','峰峰集团',5,'22222222222222222222','222','333','晨晨',1,'3333333333333333333333','是','1111111111','444','嘟嘟',5,'444444444444444444','B');
/*!40000 ALTER TABLE `kaohejieguo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kaoheleibie`
--

DROP TABLE IF EXISTS `kaoheleibie`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `kaoheleibie` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `kaoheleibie` varchar(200) DEFAULT NULL COMMENT '考核类别',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=77 DEFAULT CHARSET=utf8 COMMENT='考核类别';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kaoheleibie`
--

LOCK TABLES `kaoheleibie` WRITE;
/*!40000 ALTER TABLE `kaoheleibie` DISABLE KEYS */;
INSERT INTO `kaoheleibie` VALUES (71,'2023-12-29 17:50:38','考勤考核'),(72,'2023-12-29 17:50:38','安全常识'),(73,'2023-12-29 17:50:38','考核类别3'),(74,'2023-12-29 17:50:38','考核类别4'),(75,'2023-12-29 17:50:38','考核类别5'),(76,'2023-12-29 17:50:38','考核类别6');
/*!40000 ALTER TABLE `kaoheleibie` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kaohexiangmu`
--

DROP TABLE IF EXISTS `kaohexiangmu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `kaohexiangmu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xiangmumingcheng` varchar(200) NOT NULL COMMENT '项目名称',
  `kaoheleibie` varchar(200) NOT NULL COMMENT '考核类别',
  `xiangmutupian` longtext NOT NULL COMMENT '项目图片',
  `xiangmushuoming` longtext COMMENT '项目说明',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=87 DEFAULT CHARSET=utf8 COMMENT='考核项目';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kaohexiangmu`
--

LOCK TABLES `kaohexiangmu` WRITE;
/*!40000 ALTER TABLE `kaohexiangmu` DISABLE KEYS */;
INSERT INTO `kaohexiangmu` VALUES (81,'2023-12-29 17:50:38','考勤考核','考勤考核','file/kaohexiangmuXiangmutupian1.jpg,file/kaohexiangmuXiangmutupian2.jpg,file/kaohexiangmuXiangmutupian3.jpg','考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明'),(82,'2023-12-29 17:50:38','用电安全','安全常识','file/kaohexiangmuXiangmutupian2.jpg,file/kaohexiangmuXiangmutupian3.jpg,file/kaohexiangmuXiangmutupian4.jpg','项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2项目说明2'),(83,'2023-12-29 17:50:38','项目名称3','考核类别3','file/kaohexiangmuXiangmutupian3.jpg,file/kaohexiangmuXiangmutupian4.jpg,file/kaohexiangmuXiangmutupian5.jpg','项目说明3'),(84,'2023-12-29 17:50:38','项目名称4','考核类别4','file/kaohexiangmuXiangmutupian4.jpg,file/kaohexiangmuXiangmutupian5.jpg,file/kaohexiangmuXiangmutupian6.jpg','项目说明4'),(85,'2023-12-29 17:50:38','项目名称5','考核类别5','file/kaohexiangmuXiangmutupian5.jpg,file/kaohexiangmuXiangmutupian6.jpg,file/kaohexiangmuXiangmutupian7.jpg','项目说明5'),(86,'2023-12-29 17:50:38','项目名称6','考核类别6','file/kaohexiangmuXiangmutupian6.jpg,file/kaohexiangmuXiangmutupian7.jpg,file/kaohexiangmuXiangmutupian8.jpg','项目说明6');
/*!40000 ALTER TABLE `kaohexiangmu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `kaoheziping`
--

DROP TABLE IF EXISTS `kaoheziping`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `kaoheziping` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xiangmumingcheng` varchar(200) DEFAULT NULL COMMENT '项目名称',
  `kaoheleibie` varchar(200) DEFAULT NULL COMMENT '考核类别',
  `xiangmutupian` longtext COMMENT '项目图片',
  `xiangmushuoming` longtext COMMENT '项目说明',
  `zipingpingfen` varchar(200) DEFAULT NULL COMMENT '自评评分',
  `zipingyiju` longtext COMMENT '自评依据',
  `yuangongzhanghao` varchar(200) DEFAULT NULL COMMENT '员工账号',
  `yuangongxingming` varchar(200) DEFAULT NULL COMMENT '员工姓名',
  `qiyemingcheng` varchar(200) DEFAULT NULL COMMENT '企业名称',
  `zuzhangzhanghao` varchar(200) DEFAULT NULL COMMENT '组长账号',
  `zuzhangxingming` varchar(200) DEFAULT NULL COMMENT '组长姓名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1703873372323 DEFAULT CHARSET=utf8 COMMENT='考核自评';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `kaoheziping`
--

LOCK TABLES `kaoheziping` WRITE;
/*!40000 ALTER TABLE `kaoheziping` DISABLE KEYS */;
INSERT INTO `kaoheziping` VALUES (91,'2023-12-29 17:50:38','项目名称1','考核类别1','file/kaohezipingXiangmutupian1.jpg,file/kaohezipingXiangmutupian2.jpg,file/kaohezipingXiangmutupian3.jpg','项目说明1','1','自评依据1','员工账号1','员工姓名1','企业名称1','组长账号1','组长姓名1'),(92,'2023-12-29 17:50:38','项目名称2','考核类别2','file/kaohezipingXiangmutupian2.jpg,file/kaohezipingXiangmutupian3.jpg,file/kaohezipingXiangmutupian4.jpg','项目说明2','1','自评依据2','员工账号2','员工姓名2','企业名称2','组长账号2','组长姓名2'),(93,'2023-12-29 17:50:38','项目名称3','考核类别3','file/kaohezipingXiangmutupian3.jpg,file/kaohezipingXiangmutupian4.jpg,file/kaohezipingXiangmutupian5.jpg','项目说明3','1','自评依据3','员工账号3','员工姓名3','企业名称3','组长账号3','组长姓名3'),(94,'2023-12-29 17:50:38','项目名称4','考核类别4','file/kaohezipingXiangmutupian4.jpg,file/kaohezipingXiangmutupian5.jpg,file/kaohezipingXiangmutupian6.jpg','项目说明4','1','自评依据4','员工账号4','员工姓名4','企业名称4','组长账号4','组长姓名4'),(95,'2023-12-29 17:50:38','项目名称5','考核类别5','file/kaohezipingXiangmutupian5.jpg,file/kaohezipingXiangmutupian6.jpg,file/kaohezipingXiangmutupian7.jpg','项目说明5','1','自评依据5','员工账号5','员工姓名5','企业名称5','组长账号5','组长姓名5'),(96,'2023-12-29 17:50:38','项目名称6','考核类别6','file/kaohezipingXiangmutupian6.jpg,file/kaohezipingXiangmutupian7.jpg,file/kaohezipingXiangmutupian8.jpg','项目说明6','1','自评依据6','员工账号6','员工姓名6','企业名称6','组长账号6','组长姓名6'),(1703873372322,'2023-12-29 18:09:31','考勤考核','考勤考核','file/kaohexiangmuXiangmutupian1.jpg,file/kaohexiangmuXiangmutupian2.jpg,file/kaohexiangmuXiangmutupian3.jpg','考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明','5','11111111111111111111111','111','李李','峰峰集团','333','晨晨');
/*!40000 ALTER TABLE `kaoheziping` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `lingdaopingfen`
--

DROP TABLE IF EXISTS `lingdaopingfen`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `lingdaopingfen` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xiangmumingcheng` varchar(200) DEFAULT NULL COMMENT '项目名称',
  `kaoheleibie` varchar(200) DEFAULT NULL COMMENT '考核类别',
  `xiangmutupian` longtext COMMENT '项目图片',
  `xiangmushuoming` longtext COMMENT '项目说明',
  `zipingpingfen` varchar(200) DEFAULT NULL COMMENT '自评评分',
  `zipingyiju` longtext COMMENT '自评依据',
  `yuangongzhanghao` varchar(200) DEFAULT NULL COMMENT '员工账号',
  `yuangongxingming` varchar(200) DEFAULT NULL COMMENT '员工姓名',
  `qiyemingcheng` varchar(200) DEFAULT NULL COMMENT '企业名称',
  `hupingpingfen` varchar(200) DEFAULT NULL COMMENT '互评评分',
  `hupingyiju` longtext COMMENT '互评依据',
  `hupingyuangong` varchar(200) DEFAULT NULL COMMENT '互评员工',
  `zuzhangzhanghao` varchar(200) DEFAULT NULL COMMENT '组长账号',
  `zuzhangxingming` varchar(200) DEFAULT NULL COMMENT '组长姓名',
  `xiaozukoufen` varchar(200) DEFAULT NULL COMMENT '小组扣分',
  `koufenyiju` longtext COMMENT '扣分依据',
  `sfsh` varchar(200) DEFAULT NULL COMMENT '是否审核',
  `shhf` longtext COMMENT '回复内容',
  `lingdaozhanghao` varchar(200) DEFAULT NULL COMMENT '领导账号',
  `lingdaoxingming` varchar(200) DEFAULT NULL COMMENT '领导姓名',
  `lingdaopingfen` varchar(200) DEFAULT NULL COMMENT '领导评分',
  `pingfenyiju` longtext COMMENT '评分依据',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1703873521987 DEFAULT CHARSET=utf8 COMMENT='领导评分';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `lingdaopingfen`
--

LOCK TABLES `lingdaopingfen` WRITE;
/*!40000 ALTER TABLE `lingdaopingfen` DISABLE KEYS */;
INSERT INTO `lingdaopingfen` VALUES (131,'2023-12-29 17:50:38','项目名称1','考核类别1','file/lingdaopingfenXiangmutupian1.jpg,file/lingdaopingfenXiangmutupian2.jpg,file/lingdaopingfenXiangmutupian3.jpg','项目说明1','1','自评依据1','员工账号1','员工姓名1','企业名称1','1','互评依据1','互评员工1','组长账号1','组长姓名1','0','扣分依据1','是','','领导账号1','领导姓名1','1','评分依据1'),(132,'2023-12-29 17:50:38','项目名称2','考核类别2','file/lingdaopingfenXiangmutupian2.jpg,file/lingdaopingfenXiangmutupian3.jpg,file/lingdaopingfenXiangmutupian4.jpg','项目说明2','1','自评依据2','员工账号2','员工姓名2','企业名称2','1','互评依据2','互评员工2','组长账号2','组长姓名2','0','扣分依据2','是','','领导账号2','领导姓名2','1','评分依据2'),(133,'2023-12-29 17:50:38','项目名称3','考核类别3','file/lingdaopingfenXiangmutupian3.jpg,file/lingdaopingfenXiangmutupian4.jpg,file/lingdaopingfenXiangmutupian5.jpg','项目说明3','1','自评依据3','员工账号3','员工姓名3','企业名称3','1','互评依据3','互评员工3','组长账号3','组长姓名3','0','扣分依据3','是','','领导账号3','领导姓名3','1','评分依据3'),(134,'2023-12-29 17:50:38','项目名称4','考核类别4','file/lingdaopingfenXiangmutupian4.jpg,file/lingdaopingfenXiangmutupian5.jpg,file/lingdaopingfenXiangmutupian6.jpg','项目说明4','1','自评依据4','员工账号4','员工姓名4','企业名称4','1','互评依据4','互评员工4','组长账号4','组长姓名4','0','扣分依据4','是','','领导账号4','领导姓名4','1','评分依据4'),(135,'2023-12-29 17:50:38','项目名称5','考核类别5','file/lingdaopingfenXiangmutupian5.jpg,file/lingdaopingfenXiangmutupian6.jpg,file/lingdaopingfenXiangmutupian7.jpg','项目说明5','1','自评依据5','员工账号5','员工姓名5','企业名称5','1','互评依据5','互评员工5','组长账号5','组长姓名5','0','扣分依据5','是','','领导账号5','领导姓名5','1','评分依据5'),(136,'2023-12-29 17:50:38','项目名称6','考核类别6','file/lingdaopingfenXiangmutupian6.jpg,file/lingdaopingfenXiangmutupian7.jpg,file/lingdaopingfenXiangmutupian8.jpg','项目说明6','1','自评依据6','员工账号6','员工姓名6','企业名称6','1','互评依据6','互评员工6','组长账号6','组长姓名6','0','扣分依据6','是','','领导账号6','领导姓名6','1','评分依据6'),(1703873521986,'2023-12-29 18:12:01','考勤考核','考勤考核','file/kaohexiangmuXiangmutupian1.jpg,file/kaohexiangmuXiangmutupian2.jpg,file/kaohexiangmuXiangmutupian3.jpg','考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明','5','11111111111111111111111','111','李李','峰峰集团','5','22222222222222222222','222','333','晨晨','1','3333333333333333333333','是','通过','444','嘟嘟','5','444444444444444444');
/*!40000 ALTER TABLE `lingdaopingfen` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `menu`
--

DROP TABLE IF EXISTS `menu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `menu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `menujson` longtext COMMENT '菜单',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='菜单';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `menu`
--

LOCK TABLES `menu` WRITE;
/*!40000 ALTER TABLE `menu` DISABLE KEYS */;
INSERT INTO `menu` VALUES (1,'2023-12-29 17:50:38','[{\"backMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-skin\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"企业名称\",\"menuJump\":\"列表\",\"tableName\":\"qiyemingcheng\"},{\"appFrontIcon\":\"cuIcon-rank\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"考核类别\",\"menuJump\":\"列表\",\"tableName\":\"kaoheleibie\"},{\"appFrontIcon\":\"cuIcon-circle\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"考核项目\",\"menuJump\":\"列表\",\"tableName\":\"kaohexiangmu\"}],\"fontClass\":\"icon-common1\",\"menu\":\"考核项目管理\",\"unicode\":\"&#xeda3;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-send\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"小组评分\",\"menuJump\":\"列表\",\"tableName\":\"xiaozupingfen\"},{\"appFrontIcon\":\"cuIcon-circle\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"考核自评\",\"menuJump\":\"列表\",\"tableName\":\"kaoheziping\"},{\"appFrontIcon\":\"cuIcon-full\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"考核结果\"],\"menu\":\"领导评分\",\"menuJump\":\"列表\",\"tableName\":\"lingdaopingfen\"},{\"appFrontIcon\":\"cuIcon-addressbook\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"考核互评\",\"menuJump\":\"列表\",\"tableName\":\"kaohehuping\"},{\"appFrontIcon\":\"cuIcon-cardboard\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\"],\"menu\":\"申请复评\",\"menuJump\":\"列表\",\"tableName\":\"shenqingfuping\"},{\"appFrontIcon\":\"cuIcon-copy\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"员工互评\",\"menuJump\":\"列表\",\"tableName\":\"yuangonghuping\"}],\"fontClass\":\"icon-common32\",\"menu\":\"考核评分管理\",\"unicode\":\"&#xee66;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-copy\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"员工\",\"menuJump\":\"列表\",\"tableName\":\"yuangong\"},{\"appFrontIcon\":\"cuIcon-newshot\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"组长\",\"menuJump\":\"列表\",\"tableName\":\"zuzhang\"},{\"appFrontIcon\":\"cuIcon-clothes\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"单位领导\",\"menuJump\":\"列表\",\"tableName\":\"danweilingdao\"},{\"appFrontIcon\":\"cuIcon-album\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"管理员\",\"menuJump\":\"列表\",\"tableName\":\"users\"}],\"fontClass\":\"icon-common44\",\"menu\":\"用户管理\",\"unicode\":\"&#xef28;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-send\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"成绩公告\",\"menuJump\":\"列表\",\"tableName\":\"chengjigonggao\"},{\"appFrontIcon\":\"cuIcon-full\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"考核结果统计\",\"首页总数\",\"首页统计\"],\"menu\":\"考核结果\",\"menuJump\":\"列表\",\"tableName\":\"kaohejieguo\"}],\"fontClass\":\"icon-common12\",\"menu\":\"考核成绩管理\",\"unicode\":\"&#xedf4;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-full\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"轮播图\",\"menuJump\":\"列表\",\"tableName\":\"config\"}],\"fontClass\":\"icon-common28\",\"menu\":\"轮播图管理\",\"unicode\":\"&#xee2d;\"}],\"frontMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-attentionfavor\",\"buttons\":[\"查看\",\"考核自评\"],\"menu\":\"考核项目\",\"menuJump\":\"列表\",\"tableName\":\"kaohexiangmu\"}],\"menu\":\"考核项目管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-attentionfavor\",\"buttons\":[\"查看\"],\"menu\":\"成绩公告\",\"menuJump\":\"列表\",\"tableName\":\"chengjigonggao\"}],\"menu\":\"成绩公告管理\"}],\"hasBackLogin\":\"是\",\"hasBackRegister\":\"否\",\"hasFrontLogin\":\"否\",\"hasFrontRegister\":\"否\",\"roleName\":\"管理员\",\"tableName\":\"users\"},{\"backMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-cardboard\",\"buttons\":[\"查看\"],\"menu\":\"申请复评\",\"menuJump\":\"列表\",\"tableName\":\"shenqingfuping\"},{\"appFrontIcon\":\"cuIcon-copy\",\"buttons\":[\"查看\"],\"menu\":\"员工互评\",\"menuJump\":\"列表\",\"tableName\":\"yuangonghuping\"},{\"appFrontIcon\":\"cuIcon-send\",\"buttons\":[\"查看\"],\"menu\":\"小组评分\",\"menuJump\":\"列表\",\"tableName\":\"xiaozupingfen\"},{\"appFrontIcon\":\"cuIcon-circle\",\"buttons\":[\"查看\",\"考核互评\"],\"menu\":\"考核自评\",\"menuJump\":\"列表\",\"tableName\":\"kaoheziping\"},{\"appFrontIcon\":\"cuIcon-full\",\"buttons\":[\"查看\"],\"menu\":\"领导评分\",\"menuJump\":\"列表\",\"tableName\":\"lingdaopingfen\"},{\"appFrontIcon\":\"cuIcon-addressbook\",\"buttons\":[\"查看\",\"员工互评\"],\"menu\":\"考核互评\",\"menuJump\":\"列表\",\"tableName\":\"kaohehuping\"}],\"fontClass\":\"icon-common32\",\"menu\":\"考核评分管理\",\"unicode\":\"&#xee66;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-full\",\"buttons\":[\"查看\",\"申请复评\"],\"menu\":\"考核结果\",\"menuJump\":\"列表\",\"tableName\":\"kaohejieguo\"}],\"fontClass\":\"icon-common12\",\"menu\":\"考核成绩管理\",\"unicode\":\"&#xedf4;\"}],\"frontMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-attentionfavor\",\"buttons\":[\"查看\",\"考核自评\"],\"menu\":\"考核项目\",\"menuJump\":\"列表\",\"tableName\":\"kaohexiangmu\"}],\"menu\":\"考核项目管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-attentionfavor\",\"buttons\":[\"查看\"],\"menu\":\"成绩公告\",\"menuJump\":\"列表\",\"tableName\":\"chengjigonggao\"}],\"menu\":\"成绩公告管理\"}],\"hasBackLogin\":\"否\",\"hasBackRegister\":\"否\",\"hasFrontLogin\":\"是\",\"hasFrontRegister\":\"是\",\"roleName\":\"员工\",\"tableName\":\"yuangong\"},{\"backMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-full\",\"buttons\":[\"查看\"],\"menu\":\"领导评分\",\"menuJump\":\"列表\",\"tableName\":\"lingdaopingfen\"},{\"appFrontIcon\":\"cuIcon-copy\",\"buttons\":[\"查看\",\"审核\",\"小组评分\"],\"menu\":\"员工互评\",\"menuJump\":\"列表\",\"tableName\":\"yuangonghuping\"},{\"appFrontIcon\":\"cuIcon-cardboard\",\"buttons\":[\"查看\"],\"menu\":\"申请复评\",\"menuJump\":\"列表\",\"tableName\":\"shenqingfuping\"},{\"appFrontIcon\":\"cuIcon-send\",\"buttons\":[\"查看\"],\"menu\":\"小组评分\",\"menuJump\":\"列表\",\"tableName\":\"xiaozupingfen\"}],\"fontClass\":\"icon-common32\",\"menu\":\"考核评分管理\",\"unicode\":\"&#xee66;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-full\",\"buttons\":[\"查看\"],\"menu\":\"考核结果\",\"menuJump\":\"列表\",\"tableName\":\"kaohejieguo\"}],\"fontClass\":\"icon-common12\",\"menu\":\"考核成绩管理\",\"unicode\":\"&#xedf4;\"}],\"frontMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-attentionfavor\",\"buttons\":[\"查看\",\"考核自评\"],\"menu\":\"考核项目\",\"menuJump\":\"列表\",\"tableName\":\"kaohexiangmu\"}],\"menu\":\"考核项目管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-attentionfavor\",\"buttons\":[\"查看\"],\"menu\":\"成绩公告\",\"menuJump\":\"列表\",\"tableName\":\"chengjigonggao\"}],\"menu\":\"成绩公告管理\"}],\"hasBackLogin\":\"否\",\"hasBackRegister\":\"否\",\"hasFrontLogin\":\"是\",\"hasFrontRegister\":\"是\",\"roleName\":\"组长\",\"tableName\":\"zuzhang\"},{\"backMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-full\",\"buttons\":[\"查看\"],\"menu\":\"考核结果\",\"menuJump\":\"列表\",\"tableName\":\"kaohejieguo\"}],\"fontClass\":\"icon-common12\",\"menu\":\"考核成绩管理\",\"unicode\":\"&#xedf4;\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-cardboard\",\"buttons\":[\"查看\"],\"menu\":\"申请复评\",\"menuJump\":\"列表\",\"tableName\":\"shenqingfuping\"},{\"appFrontIcon\":\"cuIcon-send\",\"buttons\":[\"查看\",\"审核\",\"领导评分\"],\"menu\":\"小组评分\",\"menuJump\":\"列表\",\"tableName\":\"xiaozupingfen\"},{\"appFrontIcon\":\"cuIcon-full\",\"buttons\":[\"查看\"],\"menu\":\"领导评分\",\"menuJump\":\"列表\",\"tableName\":\"lingdaopingfen\"}],\"fontClass\":\"icon-common32\",\"menu\":\"考核评分管理\",\"unicode\":\"&#xee66;\"}],\"frontMenu\":[{\"child\":[{\"appFrontIcon\":\"cuIcon-attentionfavor\",\"buttons\":[\"查看\",\"考核自评\"],\"menu\":\"考核项目\",\"menuJump\":\"列表\",\"tableName\":\"kaohexiangmu\"}],\"menu\":\"考核项目管理\"},{\"child\":[{\"appFrontIcon\":\"cuIcon-attentionfavor\",\"buttons\":[\"查看\"],\"menu\":\"成绩公告\",\"menuJump\":\"列表\",\"tableName\":\"chengjigonggao\"}],\"menu\":\"成绩公告管理\"}],\"hasBackLogin\":\"否\",\"hasBackRegister\":\"否\",\"hasFrontLogin\":\"是\",\"hasFrontRegister\":\"是\",\"roleName\":\"单位领导\",\"tableName\":\"danweilingdao\"}]');
/*!40000 ALTER TABLE `menu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qiyemingcheng`
--

DROP TABLE IF EXISTS `qiyemingcheng`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qiyemingcheng` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `qiyemingcheng` varchar(200) DEFAULT NULL COMMENT '企业名称',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=67 DEFAULT CHARSET=utf8 COMMENT='企业名称';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qiyemingcheng`
--

LOCK TABLES `qiyemingcheng` WRITE;
/*!40000 ALTER TABLE `qiyemingcheng` DISABLE KEYS */;
INSERT INTO `qiyemingcheng` VALUES (61,'2023-12-29 17:50:38','峰峰集团'),(62,'2023-12-29 17:50:38','宁宁企业'),(63,'2023-12-29 17:50:38','发发企业'),(64,'2023-12-29 17:50:38','企业名称4'),(65,'2023-12-29 17:50:38','企业名称5'),(66,'2023-12-29 17:50:38','企业名称6');
/*!40000 ALTER TABLE `qiyemingcheng` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shenqingfuping`
--

DROP TABLE IF EXISTS `shenqingfuping`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shenqingfuping` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xiangmumingcheng` varchar(200) DEFAULT NULL COMMENT '项目名称',
  `kaoheleibie` varchar(200) DEFAULT NULL COMMENT '考核类别',
  `xiangmutupian` longtext COMMENT '项目图片',
  `xiangmushuoming` longtext COMMENT '项目说明',
  `zipingpingfen` int(11) DEFAULT NULL COMMENT '自评评分',
  `zipingyiju` longtext COMMENT '自评依据',
  `yuangongzhanghao` varchar(200) DEFAULT NULL COMMENT '员工账号',
  `yuangongxingming` varchar(200) DEFAULT NULL COMMENT '员工姓名',
  `qiyemingcheng` varchar(200) DEFAULT NULL COMMENT '企业名称',
  `hupingfenshu` varchar(200) DEFAULT NULL COMMENT '互评分数',
  `hupingyiju` longtext COMMENT '互评依据',
  `hupingyuangong` varchar(200) DEFAULT NULL COMMENT '互评员工',
  `zuzhangzhanghao` varchar(200) DEFAULT NULL COMMENT '组长账号',
  `zuzhangxingming` varchar(200) DEFAULT NULL COMMENT '组长姓名',
  `xiaozukoufen` varchar(200) DEFAULT NULL COMMENT '小组扣分',
  `koufenyiju` longtext COMMENT '扣分依据',
  `sfsh` varchar(200) DEFAULT NULL COMMENT '是否审核',
  `shhf` longtext COMMENT '回复内容',
  `lingdaozhanghao` varchar(200) DEFAULT NULL COMMENT '领导账号',
  `lingdaoxingming` varchar(200) DEFAULT NULL COMMENT '领导姓名',
  `lingdaopingfen` varchar(200) DEFAULT NULL COMMENT '领导评分',
  `pingfenyiju` longtext COMMENT '评分依据',
  `fenshutongji` varchar(200) DEFAULT NULL COMMENT '分数统计',
  `kaohejieguo` varchar(200) DEFAULT NULL COMMENT '考核结果',
  `fuheyiju` longtext COMMENT '复核依据',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1703873643234 DEFAULT CHARSET=utf8 COMMENT='申请复评';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shenqingfuping`
--

LOCK TABLES `shenqingfuping` WRITE;
/*!40000 ALTER TABLE `shenqingfuping` DISABLE KEYS */;
INSERT INTO `shenqingfuping` VALUES (161,'2023-12-29 17:50:38','项目名称1','考核类别1','file/shenqingfupingXiangmutupian1.jpg,file/shenqingfupingXiangmutupian2.jpg,file/shenqingfupingXiangmutupian3.jpg','项目说明1',1,'自评依据1','员工账号1','员工姓名1','企业名称1','1','互评依据1','互评员工1','组长账号1','组长姓名1','-1','扣分依据1','是','','领导账号1','领导姓名1','1','评分依据1','分数统计1','A','复核依据1'),(162,'2023-12-29 17:50:38','项目名称2','考核类别2','file/shenqingfupingXiangmutupian2.jpg,file/shenqingfupingXiangmutupian3.jpg,file/shenqingfupingXiangmutupian4.jpg','项目说明2',1,'自评依据2','员工账号2','员工姓名2','企业名称2','1','互评依据2','互评员工2','组长账号2','组长姓名2','-1','扣分依据2','是','','领导账号2','领导姓名2','1','评分依据2','分数统计2','A','复核依据2'),(163,'2023-12-29 17:50:38','项目名称3','考核类别3','file/shenqingfupingXiangmutupian3.jpg,file/shenqingfupingXiangmutupian4.jpg,file/shenqingfupingXiangmutupian5.jpg','项目说明3',1,'自评依据3','员工账号3','员工姓名3','企业名称3','1','互评依据3','互评员工3','组长账号3','组长姓名3','-1','扣分依据3','是','','领导账号3','领导姓名3','1','评分依据3','分数统计3','A','复核依据3'),(164,'2023-12-29 17:50:38','项目名称4','考核类别4','file/shenqingfupingXiangmutupian4.jpg,file/shenqingfupingXiangmutupian5.jpg,file/shenqingfupingXiangmutupian6.jpg','项目说明4',1,'自评依据4','员工账号4','员工姓名4','企业名称4','1','互评依据4','互评员工4','组长账号4','组长姓名4','-1','扣分依据4','是','','领导账号4','领导姓名4','1','评分依据4','分数统计4','A','复核依据4'),(165,'2023-12-29 17:50:38','项目名称5','考核类别5','file/shenqingfupingXiangmutupian5.jpg,file/shenqingfupingXiangmutupian6.jpg,file/shenqingfupingXiangmutupian7.jpg','项目说明5',1,'自评依据5','员工账号5','员工姓名5','企业名称5','1','互评依据5','互评员工5','组长账号5','组长姓名5','-1','扣分依据5','是','','领导账号5','领导姓名5','1','评分依据5','分数统计5','A','复核依据5'),(166,'2023-12-29 17:50:38','项目名称6','考核类别6','file/shenqingfupingXiangmutupian6.jpg,file/shenqingfupingXiangmutupian7.jpg,file/shenqingfupingXiangmutupian8.jpg','项目说明6',1,'自评依据6','员工账号6','员工姓名6','企业名称6','1','互评依据6','互评员工6','组长账号6','组长姓名6','-1','扣分依据6','是','','领导账号6','领导姓名6','1','评分依据6','分数统计6','A','复核依据6'),(1703873643233,'2023-12-29 18:14:02','考勤考核','考勤考核','file/kaohexiangmuXiangmutupian1.jpg,file/kaohexiangmuXiangmutupian2.jpg,file/kaohexiangmuXiangmutupian3.jpg','考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明',5,'11111111111111111111111','111','李李','峰峰集团','','22222222222222222222','222','333','晨晨','1','3333333333333333333333','待审核','','444','嘟嘟','5','444444444444444444','','B','输入依据');
/*!40000 ALTER TABLE `shenqingfuping` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `token`
--

DROP TABLE IF EXISTS `token`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `token` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `tablename` varchar(100) DEFAULT NULL COMMENT '表名',
  `role` varchar(100) DEFAULT NULL COMMENT '角色',
  `token` varchar(200) NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8 COMMENT='token表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token`
--

LOCK TABLES `token` WRITE;
/*!40000 ALTER TABLE `token` DISABLE KEYS */;
INSERT INTO `token` VALUES (1,1,'admin','users','管理员','dcjbzlcs68y6otn30y14ewwsuvbg6gen','2023-12-29 17:53:11','2023-12-30 08:08:02'),(2,1703872538158,'123','yuangong','员工','n8cphrjj8qt8nek9kfm6mkzp8dqsj8t6','2023-12-29 17:56:54','2023-12-29 18:58:43'),(3,1703872560122,'111','yuangong','员工','9uynsytkakgjgg24yo98hezywea66mu6','2023-12-29 17:58:11','2023-12-29 18:58:11'),(4,1703872582699,'222','zuzhang','组长','6hzqwc9yardijn12pdp0k7n50labk1hl','2023-12-29 17:59:24','2023-12-29 18:59:24'),(5,1703872608320,'333','danweilingdao','单位领导','nfyd7xiv0flhhxvvelk6nqnvslzs4kf2','2023-12-29 18:00:14','2023-12-29 19:00:15'),(6,1703873268386,'111','yuangong','员工','2xx0serm43hqia2abmwnq7gg82q1xyfe','2023-12-29 18:09:04','2023-12-30 08:08:10'),(7,1703873290223,'222','yuangong','员工','jdwljljq11krvxcld69nzr193kaes488','2023-12-29 18:09:59','2023-12-29 19:10:00'),(8,1703873313057,'333','zuzhang','组长','ejejsl7qqvahgcb0y9cpo3328sf9mis5','2023-12-29 18:10:49','2023-12-29 19:10:50'),(9,1703873335781,'444','danweilingdao','单位领导','pydx8f9rklait8td3imm6tznhlsft5cb','2023-12-29 18:11:40','2023-12-29 19:11:40');
/*!40000 ALTER TABLE `token` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) NOT NULL COMMENT '用户名',
  `password` varchar(200) NOT NULL COMMENT '密码',
  `role` varchar(200) DEFAULT NULL COMMENT '角色',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2023-12-29 17:50:38','admin','admin','管理员');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `xiaozupingfen`
--

DROP TABLE IF EXISTS `xiaozupingfen`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `xiaozupingfen` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xiangmumingcheng` varchar(200) DEFAULT NULL COMMENT '项目名称',
  `kaoheleibie` varchar(200) DEFAULT NULL COMMENT '考核类别',
  `xiangmutupian` longtext COMMENT '项目图片',
  `xiangmushuoming` longtext COMMENT '项目说明',
  `zipingpingfen` varchar(200) DEFAULT NULL COMMENT '自评评分',
  `zipingyiju` longtext COMMENT '自评依据',
  `yuangongzhanghao` varchar(200) DEFAULT NULL COMMENT '员工账号',
  `yuangongxingming` varchar(200) DEFAULT NULL COMMENT '员工姓名',
  `qiyemingcheng` varchar(200) DEFAULT NULL COMMENT '企业名称',
  `hupingpingfen` varchar(200) DEFAULT NULL COMMENT '互评评分',
  `hupingyiju` longtext COMMENT '互评依据',
  `hupingyuangong` varchar(200) DEFAULT NULL COMMENT '互评员工',
  `zuzhangzhanghao` varchar(200) DEFAULT NULL COMMENT '组长账号',
  `zuzhangxingming` varchar(200) DEFAULT NULL COMMENT '组长姓名',
  `xiaozukoufen` varchar(200) DEFAULT NULL COMMENT '小组扣分',
  `koufenyiju` longtext COMMENT '扣分依据',
  `sfsh` varchar(200) DEFAULT NULL COMMENT '是否审核',
  `shhf` longtext COMMENT '回复内容',
  `lingdaozhanghao` varchar(200) DEFAULT NULL COMMENT '领导账号',
  `lingdaoxingming` varchar(200) DEFAULT NULL COMMENT '领导姓名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1703873481592 DEFAULT CHARSET=utf8 COMMENT='小组评分';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `xiaozupingfen`
--

LOCK TABLES `xiaozupingfen` WRITE;
/*!40000 ALTER TABLE `xiaozupingfen` DISABLE KEYS */;
INSERT INTO `xiaozupingfen` VALUES (121,'2023-12-29 17:50:38','项目名称1','考核类别1','file/xiaozupingfenXiangmutupian1.jpg,file/xiaozupingfenXiangmutupian2.jpg,file/xiaozupingfenXiangmutupian3.jpg','项目说明1','1','自评依据1','员工账号1','员工姓名1','企业名称1','1','互评依据1','互评员工1','组长账号1','组长姓名1','0','扣分依据1','是','','领导账号1','领导姓名1'),(122,'2023-12-29 17:50:38','项目名称2','考核类别2','file/xiaozupingfenXiangmutupian2.jpg,file/xiaozupingfenXiangmutupian3.jpg,file/xiaozupingfenXiangmutupian4.jpg','项目说明2','1','自评依据2','员工账号2','员工姓名2','企业名称2','1','互评依据2','互评员工2','组长账号2','组长姓名2','0','扣分依据2','是','','领导账号2','领导姓名2'),(123,'2023-12-29 17:50:38','项目名称3','考核类别3','file/xiaozupingfenXiangmutupian3.jpg,file/xiaozupingfenXiangmutupian4.jpg,file/xiaozupingfenXiangmutupian5.jpg','项目说明3','1','自评依据3','员工账号3','员工姓名3','企业名称3','1','互评依据3','互评员工3','组长账号3','组长姓名3','0','扣分依据3','是','','领导账号3','领导姓名3'),(124,'2023-12-29 17:50:38','项目名称4','考核类别4','file/xiaozupingfenXiangmutupian4.jpg,file/xiaozupingfenXiangmutupian5.jpg,file/xiaozupingfenXiangmutupian6.jpg','项目说明4','1','自评依据4','员工账号4','员工姓名4','企业名称4','1','互评依据4','互评员工4','组长账号4','组长姓名4','0','扣分依据4','是','','领导账号4','领导姓名4'),(125,'2023-12-29 17:50:38','项目名称5','考核类别5','file/xiaozupingfenXiangmutupian5.jpg,file/xiaozupingfenXiangmutupian6.jpg,file/xiaozupingfenXiangmutupian7.jpg','项目说明5','1','自评依据5','员工账号5','员工姓名5','企业名称5','1','互评依据5','互评员工5','组长账号5','组长姓名5','0','扣分依据5','是','','领导账号5','领导姓名5'),(126,'2023-12-29 17:50:38','项目名称6','考核类别6','file/xiaozupingfenXiangmutupian6.jpg,file/xiaozupingfenXiangmutupian7.jpg,file/xiaozupingfenXiangmutupian8.jpg','项目说明6','1','自评依据6','员工账号6','员工姓名6','企业名称6','1','互评依据6','互评员工6','组长账号6','组长姓名6','0','扣分依据6','是','','领导账号6','领导姓名6'),(1703873481591,'2023-12-29 18:11:21','考勤考核','考勤考核','file/kaohexiangmuXiangmutupian1.jpg,file/kaohexiangmuXiangmutupian2.jpg,file/kaohexiangmuXiangmutupian3.jpg','考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明','5','11111111111111111111111','111','李李','峰峰集团','5','22222222222222222222','222','333','晨晨','1','3333333333333333333333','是','11111','444','嘟嘟');
/*!40000 ALTER TABLE `xiaozupingfen` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yuangong`
--

DROP TABLE IF EXISTS `yuangong`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yuangong` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yuangongzhanghao` varchar(200) NOT NULL COMMENT '员工账号',
  `yuangongmima` varchar(200) NOT NULL COMMENT '员工密码',
  `yuangongxingming` varchar(200) NOT NULL COMMENT '员工姓名',
  `touxiang` longtext COMMENT '头像',
  `xingbie` varchar(200) DEFAULT NULL COMMENT '性别',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  `qiyemingcheng` varchar(200) DEFAULT NULL COMMENT '企业名称',
  PRIMARY KEY (`id`),
  UNIQUE KEY `yuangongzhanghao` (`yuangongzhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=1703873290224 DEFAULT CHARSET=utf8 COMMENT='员工';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yuangong`
--

LOCK TABLES `yuangong` WRITE;
/*!40000 ALTER TABLE `yuangong` DISABLE KEYS */;
INSERT INTO `yuangong` VALUES (31,'2023-12-29 17:50:38','员工账号1','e10adc3949ba59abbe56e057f20f883e','员工姓名1','file/yuangongTouxiang1.jpg','男','19819881111','企业名称1'),(32,'2023-12-29 17:50:38','员工账号2','e10adc3949ba59abbe56e057f20f883e','员工姓名2','file/yuangongTouxiang2.jpg','男','19819881112','企业名称2'),(33,'2023-12-29 17:50:38','员工账号3','e10adc3949ba59abbe56e057f20f883e','员工姓名3','file/yuangongTouxiang3.jpg','男','19819881113','企业名称3'),(34,'2023-12-29 17:50:38','员工账号4','e10adc3949ba59abbe56e057f20f883e','员工姓名4','file/yuangongTouxiang4.jpg','男','19819881114','企业名称4'),(35,'2023-12-29 17:50:38','员工账号5','e10adc3949ba59abbe56e057f20f883e','员工姓名5','file/yuangongTouxiang5.jpg','男','19819881115','企业名称5'),(36,'2023-12-29 17:50:38','员工账号6','e10adc3949ba59abbe56e057f20f883e','员工姓名6','file/yuangongTouxiang6.jpg','男','19819881116','企业名称6'),(1703873268386,'2023-12-29 18:07:48','111','698d51a19d8a121ce581499d7b701668','李李','file/1703873262138.webp','女','13555555555','峰峰集团'),(1703873290223,'2023-12-29 18:08:10','222','bcbe3365e6ac95ea2c0343a2395834dd','张张','file/1703873283657.jpg','女','13544444444','峰峰集团');
/*!40000 ALTER TABLE `yuangong` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yuangonghuping`
--

DROP TABLE IF EXISTS `yuangonghuping`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yuangonghuping` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xiangmumingcheng` varchar(200) DEFAULT NULL COMMENT '项目名称',
  `kaoheleibie` varchar(200) DEFAULT NULL COMMENT '考核类别',
  `xiangmutupian` longtext COMMENT '项目图片',
  `xiangmushuoming` longtext COMMENT '项目说明',
  `zipingpingfen` varchar(200) DEFAULT NULL COMMENT '自评评分',
  `zipingyiju` longtext COMMENT '自评依据',
  `yuangongzhanghao` varchar(200) DEFAULT NULL COMMENT '员工账号',
  `yuangongxingming` varchar(200) DEFAULT NULL COMMENT '员工姓名',
  `qiyemingcheng` varchar(200) DEFAULT NULL COMMENT '企业名称',
  `zuzhangzhanghao` varchar(200) DEFAULT NULL COMMENT '组长账号',
  `zuzhangxingming` varchar(200) DEFAULT NULL COMMENT '组长姓名',
  `hupingyuangong` varchar(200) DEFAULT NULL COMMENT '互评员工',
  `hupingpingfen` varchar(200) DEFAULT NULL COMMENT '互评评分',
  `hupingyiju` longtext COMMENT '互评依据',
  `sfsh` varchar(200) DEFAULT NULL COMMENT '是否审核',
  `shhf` longtext COMMENT '回复内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1703873418104 DEFAULT CHARSET=utf8 COMMENT='员工互评';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yuangonghuping`
--

LOCK TABLES `yuangonghuping` WRITE;
/*!40000 ALTER TABLE `yuangonghuping` DISABLE KEYS */;
INSERT INTO `yuangonghuping` VALUES (111,'2023-12-29 17:50:38','项目名称1','考核类别1','file/yuangonghupingXiangmutupian1.jpg,file/yuangonghupingXiangmutupian2.jpg,file/yuangonghupingXiangmutupian3.jpg','项目说明1','1','自评依据1','员工账号1','员工姓名1','企业名称1','组长账号1','组长姓名1','互评员工1','1','互评依据1','是',''),(112,'2023-12-29 17:50:38','项目名称2','考核类别2','file/yuangonghupingXiangmutupian2.jpg,file/yuangonghupingXiangmutupian3.jpg,file/yuangonghupingXiangmutupian4.jpg','项目说明2','1','自评依据2','员工账号2','员工姓名2','企业名称2','组长账号2','组长姓名2','互评员工2','1','互评依据2','是',''),(113,'2023-12-29 17:50:38','项目名称3','考核类别3','file/yuangonghupingXiangmutupian3.jpg,file/yuangonghupingXiangmutupian4.jpg,file/yuangonghupingXiangmutupian5.jpg','项目说明3','1','自评依据3','员工账号3','员工姓名3','企业名称3','组长账号3','组长姓名3','互评员工3','1','互评依据3','是',''),(114,'2023-12-29 17:50:38','项目名称4','考核类别4','file/yuangonghupingXiangmutupian4.jpg,file/yuangonghupingXiangmutupian5.jpg,file/yuangonghupingXiangmutupian6.jpg','项目说明4','1','自评依据4','员工账号4','员工姓名4','企业名称4','组长账号4','组长姓名4','互评员工4','1','互评依据4','是',''),(115,'2023-12-29 17:50:38','项目名称5','考核类别5','file/yuangonghupingXiangmutupian5.jpg,file/yuangonghupingXiangmutupian6.jpg,file/yuangonghupingXiangmutupian7.jpg','项目说明5','1','自评依据5','员工账号5','员工姓名5','企业名称5','组长账号5','组长姓名5','互评员工5','1','互评依据5','是',''),(116,'2023-12-29 17:50:38','项目名称6','考核类别6','file/yuangonghupingXiangmutupian6.jpg,file/yuangonghupingXiangmutupian7.jpg,file/yuangonghupingXiangmutupian8.jpg','项目说明6','1','自评依据6','员工账号6','员工姓名6','企业名称6','组长账号6','组长姓名6','互评员工6','1','互评依据6','是',''),(1703872712667,'2023-12-29 17:58:31','考勤考核','考勤考核','file/kaohexiangmuXiangmutupian1.jpg,file/kaohexiangmuXiangmutupian2.jpg,file/kaohexiangmuXiangmutupian3.jpg','考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明','5','1111111111111111111111111111111111111','123','李李','峰峰集团','222','晨晨','111','5','2222222222222222222222222222222','是','11'),(1703873418103,'2023-12-29 18:10:17','考勤考核','考勤考核','file/kaohexiangmuXiangmutupian1.jpg,file/kaohexiangmuXiangmutupian2.jpg,file/kaohexiangmuXiangmutupian3.jpg','考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明考核说明','5','11111111111111111111111','111','李李','峰峰集团','333','晨晨','222','5','22222222222222222222','是','通过');
/*!40000 ALTER TABLE `yuangonghuping` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zuzhang`
--

DROP TABLE IF EXISTS `zuzhang`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zuzhang` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zuzhangzhanghao` varchar(200) NOT NULL COMMENT '组长账号',
  `zuzhangmima` varchar(200) NOT NULL COMMENT '组长密码',
  `zuzhangxingming` varchar(200) NOT NULL COMMENT '组长姓名',
  `touxiang` longtext COMMENT '头像',
  `xingbie` varchar(200) DEFAULT NULL COMMENT '性别',
  `shoujihaoma` varchar(200) DEFAULT NULL COMMENT '手机号码',
  `qiyemingcheng` varchar(200) DEFAULT NULL COMMENT '企业名称',
  PRIMARY KEY (`id`),
  UNIQUE KEY `zuzhangzhanghao` (`zuzhangzhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=1703873313058 DEFAULT CHARSET=utf8 COMMENT='组长';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zuzhang`
--

LOCK TABLES `zuzhang` WRITE;
/*!40000 ALTER TABLE `zuzhang` DISABLE KEYS */;
INSERT INTO `zuzhang` VALUES (41,'2023-12-29 17:50:38','组长账号1','e10adc3949ba59abbe56e057f20f883e','组长姓名1','file/zuzhangTouxiang1.jpg','男','19819881111','企业名称1'),(42,'2023-12-29 17:50:38','组长账号2','e10adc3949ba59abbe56e057f20f883e','组长姓名2','file/zuzhangTouxiang2.jpg','男','19819881112','企业名称2'),(43,'2023-12-29 17:50:38','组长账号3','e10adc3949ba59abbe56e057f20f883e','组长姓名3','file/zuzhangTouxiang3.jpg','男','19819881113','企业名称3'),(44,'2023-12-29 17:50:38','组长账号4','e10adc3949ba59abbe56e057f20f883e','组长姓名4','file/zuzhangTouxiang4.jpg','男','19819881114','企业名称4'),(45,'2023-12-29 17:50:38','组长账号5','e10adc3949ba59abbe56e057f20f883e','组长姓名5','file/zuzhangTouxiang5.jpg','男','19819881115','企业名称5'),(46,'2023-12-29 17:50:38','组长账号6','e10adc3949ba59abbe56e057f20f883e','组长姓名6','file/zuzhangTouxiang6.jpg','男','19819881116','企业名称6'),(1703873313057,'2023-12-29 18:08:33','333','310dcbbf4cce62f762a2aaa148d556bd','晨晨','file/1703873306618.jpg','女','13555555555','峰峰集团');
/*!40000 ALTER TABLE `zuzhang` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2024-01-18 20:54:35
