-- Jalankan HANYA jika tabel tb_mahasiswa sudah ada dari latihan sebelumnya (tanpa kolom email).
-- Jika muncul error "Duplicate column name 'email'", kolom sudah ada: lewati langkah ALTER.
USE db_ft_unigal;

ALTER TABLE tb_mahasiswa ADD COLUMN email VARCHAR(100) NOT NULL DEFAULT '' AFTER angkatan;

UPDATE tb_mahasiswa SET email = 'rizky.pratama@student.unigal.ac.id' WHERE nim = '202601001';
UPDATE tb_mahasiswa SET email = 'dina.lestari@student.unigal.ac.id'  WHERE nim = '202602004';
