-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jan 30, 2026 at 05:08 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.1.25

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";

--
-- Database: `gic_db`
--
CREATE DATABASE IF NOT EXISTS `gic_db` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `gic_db`;

-- --------------------------------------------------------

--
-- Table structure for table `book`
--

DROP TABLE IF EXISTS `book`;
CREATE TABLE IF NOT EXISTS `book` (
                                      `id` int(11) NOT NULL AUTO_INCREMENT,
    `title` varchar(100) DEFAULT NULL,
    `author` varchar(50) DEFAULT NULL,
    `isbn` varchar(13) DEFAULT NULL,
    `dateCreated` bigint(20) NOT NULL DEFAULT current_timestamp(),
    `status` int(1) NOT NULL DEFAULT 1,
    `date_created` bigint(20) NOT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `isbn` (`isbn`)
    ) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `book`
--

INSERT INTO `book` (`id`, `title`, `author`, `isbn`, `dateCreated`, `status`, `date_created`) VALUES
    (1, 'string', 'ikyk\'wzpejveehpzwmytqmnomdvcsvoghqzhgumkqiifty', '9788467366259', 20260130050345, 1, 1769742225008),
(2, 'Clean Code', 'Robert C. Martin', '9785322628088', 20260130050353, 1, 1769742233853),
(3, 'Clean Code', 'Robert C. Martin', '9783404411207', 20260130050358, 1, 1769742238939),
(4, 'string', 'qDBrhZmuWoYkQVeqZLnvOhQAtlIKatkyqKJkfpVJCcVGjaZHXy', 'string', 20260130052831, 1, 1769743711092),
(5, 'clean code', 'robert martin', '9788030659528', 20260130054814, 1, 1769744894444),
(6, 'string', 'nvrwjw', '9786813183468', 20260130055406, 1, 1769745246487),
(7, 'clean code', 'robert martin', '9782500156487', 20260130060331, 1, 1769745811405);

-- --------------------------------------------------------

--
-- Table structure for table `book_seq`
--

DROP TABLE IF EXISTS `book_seq`;
CREATE TABLE IF NOT EXISTS `book_seq` (
  `next_val` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `book_seq`
--

INSERT INTO `book_seq` (`next_val`) VALUES
(51);
COMMIT;
