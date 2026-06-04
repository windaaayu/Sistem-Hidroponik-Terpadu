-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jun 18, 2025 at 06:13 AM
-- Server version: 10.6.7-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `logindb`
--

-- --------------------------------------------------------

--
-- Table structure for table `detail_penjualan`
--

CREATE TABLE `detail_penjualan` (
  `id_transaksi` int(255) NOT NULL,
  `id_sayuran` varchar(10) DEFAULT NULL,
  `nama` varchar(25) DEFAULT NULL,
  `harga` int(25) DEFAULT NULL,
  `jumlah_beli` int(255) DEFAULT NULL,
  `jumlah_harga` int(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `detail_penjualan`
--

INSERT INTO `detail_penjualan` (`id_transaksi`, `id_sayuran`, `nama`, `harga`, `jumlah_beli`, `jumlah_harga`) VALUES
(28, '1', 'Sawi', 10000, 10, 100000),
(28, '3', 'Seledri', 8000, 10, 80000),
(29, '3', 'Seledri', 8000, 10, 80000),
(29, '1', 'Sawi', 10000, 10, 100000),
(29, '1', 'Sawi', 10000, 5, 50000),
(30, '1', 'Sawi', 10000, 5, 50000),
(30, '3', 'Seledri', 8000, 5, 40000),
(31, '1', 'Sawi', 10000, 5, 50000),
(31, '2', 'Kangkung', 50000, 5, 250000),
(31, '3', 'Seledri', 8000, 5, 40000),
(32, '1', 'Sawi', 10000, 20, 200000),
(32, '2', 'Kangkung', 50000, 20, 1000000),
(32, '3', 'Seledri', 8000, 20, 160000),
(33, '2', 'Kangkung', 50000, 2, 100000),
(34, '2', 'Kangkung', 50000, 2, 100000),
(35, '2', 'Kangkung', 50000, 2, 100000),
(35, '3', 'Seledri', 8000, 3, 24000);

-- --------------------------------------------------------

--
-- Table structure for table `grow_kit`
--

CREATE TABLE `grow_kit` (
  `id_barang` int(11) NOT NULL,
  `nama_barang` varchar(100) NOT NULL,
  `stok` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `grow_kit`
--

INSERT INTO `grow_kit` (`id_barang`, `nama_barang`, `stok`) VALUES
(1, 'Pupuk', 11),
(2, 'Pot', 10);

-- --------------------------------------------------------

--
-- Table structure for table `hasil_panen`
--

CREATE TABLE `hasil_panen` (
  `nama_sayur` varchar(50) NOT NULL,
  `tanggal_panen` date DEFAULT NULL,
  `berat_kg` float NOT NULL,
  `catatan` text DEFAULT NULL,
  `kualitas` enum('Baik','Rusak') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `hasil_panen`
--

INSERT INTO `hasil_panen` (`nama_sayur`, `tanggal_panen`, `berat_kg`, `catatan`, `kualitas`) VALUES
('Bayam', '2025-06-18', 12, 'amana', 'Baik'),
('Sawi', '2025-06-18', 12, 'aman', 'Baik'),
('Kangkung', '2025-06-18', 13, 'aman', 'Baik');

-- --------------------------------------------------------

--
-- Table structure for table `inventory`
--

CREATE TABLE `inventory` (
  `id_sayuran` int(11) NOT NULL,
  `nama` varchar(25) NOT NULL,
  `stok` int(11) NOT NULL,
  `harga_jual` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `inventory`
--

INSERT INTO `inventory` (`id_sayuran`, `nama`, `stok`, `harga_jual`) VALUES
(1, 'Sawi', 25, 10000),
(2, 'Kangkung', 19, 50000),
(3, 'Seledri', 7, 8000);

-- --------------------------------------------------------

--
-- Table structure for table `logbook`
--

CREATE TABLE `logbook` (
  `id_log` int(255) NOT NULL,
  `id_barang` int(255) NOT NULL,
  `nama_barang` varchar(255) NOT NULL,
  `tanggal` datetime NOT NULL,
  `jumlah_penggunaan` int(255) NOT NULL,
  `keterangan` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------

--
-- Table structure for table `login`
--

CREATE TABLE `login` (
  `Email` varchar(250) NOT NULL,
  `Username` varchar(20) NOT NULL,
  `Password` varchar(225) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `login`
--

INSERT INTO `login` (`Email`, `Username`, `Password`) VALUES
('admin1@gmail.com', 'admin1', '000'),
('winda123@gmail.com', 'windaayu', '00000000'),
('Test1@hidroponik.id', 'Test1', '123'),
('adminhidroponik@gmail.com', 'admin', '12345678');

-- --------------------------------------------------------

--
-- Table structure for table `penjualan`
--

CREATE TABLE `penjualan` (
  `id_transaksi` int(255) NOT NULL,
  `id_sayuran` varchar(10) DEFAULT NULL,
  `nama` varchar(25) DEFAULT NULL,
  `harga` int(25) DEFAULT NULL,
  `jumlah_beli` int(255) DEFAULT NULL,
  `jumlah_harga` int(255) DEFAULT NULL,
  `total_harga` int(255) DEFAULT NULL,
  `tanggal` date DEFAULT curdate()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `penjualan`
--

INSERT INTO `penjualan` (`id_transaksi`, `id_sayuran`, `nama`, `harga`, `jumlah_beli`, `jumlah_harga`, `total_harga`, `tanggal`) VALUES
(23, NULL, NULL, NULL, NULL, NULL, 300000, '2025-06-16'),
(25, NULL, NULL, NULL, NULL, NULL, 200000, '2025-06-16'),
(28, NULL, NULL, NULL, NULL, NULL, 180000, '2025-06-16'),
(29, NULL, NULL, NULL, NULL, NULL, 230000, '2025-06-16'),
(30, NULL, NULL, NULL, NULL, NULL, 90000, '2025-06-16'),
(31, NULL, NULL, NULL, NULL, NULL, 340000, '2025-06-16'),
(32, NULL, NULL, NULL, NULL, NULL, 1360000, '2025-06-16'),
(33, NULL, NULL, NULL, NULL, NULL, 100000, '2025-06-17'),
(34, NULL, NULL, NULL, NULL, NULL, 100000, '2025-06-17'),
(35, NULL, NULL, NULL, NULL, NULL, 124000, '2025-06-18');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `grow_kit`
--
ALTER TABLE `grow_kit`
  ADD PRIMARY KEY (`id_barang`);

--
-- Indexes for table `inventory`
--
ALTER TABLE `inventory`
  ADD PRIMARY KEY (`id_sayuran`);

--
-- Indexes for table `logbook`
--
ALTER TABLE `logbook`
  ADD PRIMARY KEY (`id_log`);

--
-- Indexes for table `login`
--
ALTER TABLE `login`
  ADD PRIMARY KEY (`Password`);

--
-- Indexes for table `penjualan`
--
ALTER TABLE `penjualan`
  ADD PRIMARY KEY (`id_transaksi`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `logbook`
--
ALTER TABLE `logbook`
  MODIFY `id_log` int(255) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `penjualan`
--
ALTER TABLE `penjualan`
  MODIFY `id_transaksi` int(255) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=36;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
