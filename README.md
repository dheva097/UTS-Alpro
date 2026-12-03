# UTS-Hanggoro
Tugas Ujian Tengah Semester Algoritma dan Pemrograman, Teknik Elektro, Fakultas Teknik, Universitas Mulawarman

Laporan Tugas Algoritma Dan Pemrograman
Nama Tema: Sistem Kalkulator Dosis & Skoring Risiko Efek Samping Obat (Medis)
1. Deskripsi Masalah
Penentuan dosis obat pasien dalam dunia medis memerlukan ketelitian tinggi guna mencegah risiko toksisitas obat atau reaksi alergi yang membahayakan jiwa. Di Instalasi Farmasi, kalkulasi dosis tidak hanya didasarkan pada berat badan pasien, tetapi juga wajib mempertimbangkan fungsi organ eliminasi (seperti ginjal) serta riwayat kontraindikasi pasien. Penanganan resep secara manual sering kali berisiko menimbulkan kesalahan manusia (human error), terutama saat volume antrean pasien meningkat.Sistem Kalkulator Dosis Medis ini dirancang untuk memproses kalkulasi penyesuaian dosis obat harian dan melakukan skoring risiko secara otomatis. Sistem menerima masukan berupa berat badan pasien, tingkat fungsi ginjal (Creatinine Clearance / CrCl), dan status riwayat alergi. Jika pasien memiliki riwayat alergi, sistem otomatis membatalkan pemberian obat (dosis 0 mg) dengan status KONTRAINDIKASI. Jika pasien tidak memiliki alergi, dosis dasar (10 mg/kgBB) akan disesuaikan dengan derajat fungsi ginjal pasien: pemotongan 50% untuk CrCl <50 mL/min (kondisi penurunan fungsi ginjal) atau 100% dosis standar untuk CrCl ≥50 mL/min. Program menggunakan perulangan untuk menangani input data jamak secara iteratif dan mengakumulasi statistik

ALGORITMA

1.Mulai & Inisialisasi: Tetapkan total_pasien = 0, total_ditolak = 0, dan ulang = "Y".

2.Cek Perulangan (while): Selama ulang = "Y" (atau "y"), jalankan langkah 3 sampai 6. Jika tidak, langsung lompat ke langkah 7.

3.Input Data: Masukkan nama pasien (pasien), berat badan (bb), fungsi ginjal (crcl), dan status alergi (alergi).

4.Hitung & Evaluasi Dosis (if-else):

          Hitung dosis dasar: dosis = bb * 10.
          Jika alergi (Y): dosis = 0, status = "DITOLAK (Kontraindikasi Alergi)", dan total_ditolak bertambah 1.
          Jika tidak alergi & crcl < 50: dosis = dosis * 0.5 dan status = "Dosis Disesuaikan (Risiko Ginjal)".
          Jika tidak alergi & crcl >= 50: dosis tetap (100%) dan status = "Dosis Standar (Normal)".
          
5.Tampilkan Hasil: Tambah total_pasien sebanyak 1, lalu cetak pasien, dosis, dan status.

6.Konfirmasi Ulang: Input pilihan ulang (Y/N), lalu kembali ke langkah 2.

7.Rekapitulasi & Selesai: Cetak total_pasien dan total_ditolak, lalu program selesai.

FLOWCHART
<img width="898" height="1366" alt="image" src="https://github.com/user-attachments/assets/b53e2fd3-b101-47c9-9dc8-4e9856a21e03" />

