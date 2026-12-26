-- Skrip LENGKAP (database baru, sudah termasuk kolom email - Tugas 10.1)
-- Jalankan dari tab SQL di halaman HOME phpMyAdmin (jangan saat database lain terpilih).
CREATE DATABASE IF NOT EXISTS db_ft_unigal;
USE db_ft_unigal;

CREATE TABLE IF NOT EXISTS tb_mahasiswa (
    nim VARCHAR(15) PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    prodi VARCHAR(50) NOT NULL,
    angkatan INT NOT NULL,
    email VARCHAR(100) NOT NULL DEFAULT ''
);

INSERT IGNORE INTO tb_mahasiswa (nim, nama, prodi, angkatan, email) VALUES
('202601001', 'Rizky Pratama', 'Sistem Informasi', 2026, 'rizky.pratama@student.unigal.ac.id'),
('202602004', 'Dina Lestari', 'Teknik Sipil', 2026, 'dina.lestari@student.unigal.ac.id');
