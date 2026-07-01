-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 01 Jul 2026 pada 01.50
-- Versi server: 10.4.32-MariaDB
-- Versi PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `db_dealermotor_231011402802`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `customer`
--

CREATE TABLE `customer` (
  `id_customer` varchar(10) NOT NULL,
  `nama_customer` varchar(100) NOT NULL,
  `alamat` text DEFAULT NULL,
  `telepon` varchar(15) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `customer`
--

INSERT INTO `customer` (`id_customer`, `nama_customer`, `alamat`, `telepon`) VALUES
('C001', 'Budi Santoso', 'Tangerang', '081234567890'),
('C002', 'Siti Aisyah', 'Surabaya', '081234567803'),
('C003', 'Andi Wijaya', 'Depok', '085612345678'),
('C004', 'Kayla', 'Bali', '081199227711'),
('C005', 'Rina Marlina', 'Bekasi', '081234567805'),
('C006', 'Dedi', 'Depok', '081234567806'),
('C007', 'Nabila Rumia', 'Bogor', '081234567807'),
('C008', 'Arfiannisa Kayla', 'Tangerang Selatan', '085155338372'),
('C009', 'Aulia Rahman', 'Semarang', '081234567808'),
('C010', 'Indah Lestari', 'Malang', '081234567810');

-- --------------------------------------------------------

--
-- Struktur dari tabel `motor`
--

CREATE TABLE `motor` (
  `kode_motor` varchar(10) NOT NULL,
  `nama_motor` varchar(100) DEFAULT NULL,
  `warna` varchar(50) DEFAULT NULL,
  `harga` double DEFAULT NULL,
  `stok` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `motor`
--

INSERT INTO `motor` (`kode_motor`, `nama_motor`, `warna`, `harga`, `stok`) VALUES
('M001', 'Honda Beat', 'Hitam', 18000000, 10),
('M002', 'Honda Scoopy', 'Putih', 22000000, 8),
('M003', 'Honda Vario 125', 'Merah', 24500000, 6),
('M004', 'Honda Vario 160', 'Biru', 28500000, 5),
('M005', 'Honda PCX 16', 'Hitam', 33500000, 5),
('M006', 'Honda Supra Bapak Kayla', 'Merah Hitam', 19000000, 8),
('M007', 'Honda Kayla', 'Hijau', 231011402802, 5),
('M008', 'Honda Vario 125', 'Hitam', 24750000, 6),
('M009', 'Honda Vario 160', 'Putih', 28800000, 4),
('M010', 'Honda PCX 160', 'Merah', 33800000, 3);

-- --------------------------------------------------------

--
-- Struktur dari tabel `penjualan_unit`
--

CREATE TABLE `penjualan_unit` (
  `no_rangka` varchar(50) NOT NULL,
  `tipe` varchar(100) NOT NULL,
  `pembeli` varchar(100) NOT NULL,
  `harga` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `penjualan_unit`
--

INSERT INTO `penjualan_unit` (`no_rangka`, `tipe`, `pembeli`, `harga`) VALUES
('MH001', 'Honda Beat', 'Arkayla', 18000000),
('MH002', 'Honda Beat', 'Kayla - 231011402802', 18500000),
('MH003', 'Honda Scoopy', 'Andi Pratama', 22500000),
('MH004', 'Honda Vario 160', 'Arfiannisa - 231011402802', 28500000),
('MH005', 'Honda PCX 160', 'Dewi Anggraini', 33500000),
('MH006', 'Honda Beat', 'Rizky Maulana', 18200000),
('MH007', 'Honda Scoopy', 'Siti Aisyah', 22300000),
('MH008', 'Honda PCX 160', 'ARFIANNISA KAYLA - 231011402802', 33500000),
('MH009', 'Honda Vario 125', 'Nabila Putri', 28800000),
('MH010', 'Honda Vario 125', 'Kaylaaaa', 18000000);

-- --------------------------------------------------------

--
-- Struktur dari tabel `transaksi_penjualan`
--

CREATE TABLE `transaksi_penjualan` (
  `no_transaksi` varchar(20) NOT NULL,
  `tanggal` date NOT NULL,
  `no_rangka` varchar(50) NOT NULL,
  `tipe` varchar(100) NOT NULL,
  `pembeli` varchar(100) NOT NULL,
  `harga` double NOT NULL,
  `bayar` double NOT NULL,
  `kembalian` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `transaksi_penjualan`
--

INSERT INTO `transaksi_penjualan` (`no_transaksi`, `tanggal`, `no_rangka`, `tipe`, `pembeli`, `harga`, `bayar`, `kembalian`) VALUES
('TRX0001', '2026-06-25', 'MH001', 'Honda Beat', 'Arkayla', 18000000, 18000000, 0),
('TRX0002', '2026-07-01', 'MH002', 'Honda Beat', 'Kayla - 231011402802', 18500000, 18500000, 0);

-- --------------------------------------------------------

--
-- Struktur dari tabel `user`
--

CREATE TABLE `user` (
  `id_user` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `user`
--

INSERT INTO `user` (`id_user`, `username`, `password`) VALUES
(1, 'admin', 'admin123');

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `customer`
--
ALTER TABLE `customer`
  ADD PRIMARY KEY (`id_customer`);

--
-- Indeks untuk tabel `motor`
--
ALTER TABLE `motor`
  ADD PRIMARY KEY (`kode_motor`);

--
-- Indeks untuk tabel `penjualan_unit`
--
ALTER TABLE `penjualan_unit`
  ADD PRIMARY KEY (`no_rangka`);

--
-- Indeks untuk tabel `transaksi_penjualan`
--
ALTER TABLE `transaksi_penjualan`
  ADD PRIMARY KEY (`no_transaksi`),
  ADD KEY `no_rangka` (`no_rangka`);

--
-- Indeks untuk tabel `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`id_user`);

--
-- AUTO_INCREMENT untuk tabel yang dibuang
--

--
-- AUTO_INCREMENT untuk tabel `user`
--
ALTER TABLE `user`
  MODIFY `id_user` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Ketidakleluasaan untuk tabel pelimpahan (Dumped Tables)
--

--
-- Ketidakleluasaan untuk tabel `transaksi_penjualan`
--
ALTER TABLE `transaksi_penjualan`
  ADD CONSTRAINT `transaksi_penjualan_ibfk_1` FOREIGN KEY (`no_rangka`) REFERENCES `penjualan_unit` (`no_rangka`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
