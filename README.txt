SISTEM HIDROPONIK TERPADU

#DESKRIPSI SINGKAT
Aplikasi "Sistem Hidroponik Terpadu" adalah aplikasi berbasis Java yang mendukung efisiensi dan digitalisasi pada bidang pertanian modern, khususnya hidroponik. Aplikasi ini dirancang dengan fitur-fitur seperti manajemen data sayuran, hasil panen, penjualan, inventori, dan grow kit yang terintegrasi secara otomatis sehingga mampu membantu pengguna dalam mengelola sistem hidroponik secara praktis dan efektif.

##LANGKAH AWAL
Akses database
1.	Jalankan XAMPP dan aktifkan Apache serta MySQL sebagai perangkat database
2.	Buka peramban dan akses: http://localhost/phpmyadmin

   
Akses aplikasi
1.	Buka NetBeans
2.	Kemudian open project ‘SistemHidroponikTerbaruAppFix’
3.	Buka package “src”>”Controller”
4.	Lalu pilih jFrame ‘Login’ kemudian klik kanan dan Run File

### PETUNJUK PENGGUNAAN
Akses Aplikasi
1.	Halaman Login
-Klik button “REGISTER”’ untuk membuat akun terlebih dahulu, kemudian ketikkan email, username, dan password.
-Jika sudah klik button “SIMPAN” akan otomatis masuk ke halaman Login Kembali.
-Kemudian masukkan email, username dan password yang sudah dibuat pada halaman Register.
-Jika sudah benar akan muncul pop up ‘Login Berhasil’, kemudian akan masuk ke halaman Dashboard.

2.	Halaman Dashboard
-Jika sudah di halaman dashboard akan menampilkan Jumlah Tanaman dan Jumlah Varietas, serta Grafik Hasil Panen.

3.	Halaman Data Tanaman
-Ketika membuka halaman Data Tanaman akan tampil berbagai jenis tanaman yang sedang di tanam
-Ketika klik pada salah satu button bergambar tanaman akan muncul tampilan data tanaman seperti nama sayuran, varietas, jadwal tanam, jadwal panen, jumlah / minggu, dan jadwal pemupukan.

4.	Halaman Hasil Panen
-Pada halaman ini bisa digunakan user untuk menginput tanaman yang sudah panen seperti Nama sayur, Tanggal Panen, Berat, Catatan, dan memilih Kualitas dari hasil panen.

5.	Halaman Penjualan
-Pada halaman ini berfungsi sebagai sistem kasir pada aplikasi “ Sistem Hidroponik Terpadu”  yang dapat menginput ID Sayur, Nama Sayur, Harga, dan Jumlah Beli, kemudian otomatis akan memunculkan Total Bayar, Jumlah Bayar, dan Jumlah Kembalian Ketika klik button “Hitung”, serta Ketika klik button “Cetak Struk” akan muncul struk pembelian berformat PDF .

6.	Halaman Inventory
-Pada halaman ini dapat mengupdate stok dari hasil panen (Sayur).

7.	Halaman Profil
-Pada halaman ini menampilkan data yang telah di simpan dari halaman register yang hanya berisikan Email, dan Username (untuk Email dan Username tidak bisa diedit), dan Alamat serta Foto Profil (bisa diedit). 

8.	Halaman Grow Kit
-Pada halaman ini dapat mengupdate stok dari Log (Barang-barang yang akan digunakan untuk menanam).

9.	Halaman Log
-Pada halaman Log dapat mencatat aktivitas petani ketika ingin menanam seperti mencatat ID Barang, Barang, Tanggal, Jumlah, dan Keterangan  yang digunakan saat menanam
