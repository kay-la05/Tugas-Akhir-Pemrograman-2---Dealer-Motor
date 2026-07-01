# Dealer Motor

## Deskripsi
Dealer Motor adalah aplikasi desktop berbasis Java Swing yang digunakan untuk mengelola data dealer motor. Aplikasi ini dibuat sebagai Tugas Akhir mata kuliah Pemrograman 2 menggunakan Java Swing dan MySQL.

## Identitas Mahasiswa
- Nama : Arfiannisa Kayla
- NIM : 231011402802

## Teknologi yang Digunakan
- Java
- Java Swing (NetBeans)
- MySQL
- JDBC
- DAO (Data Access Object)
- MVC (Model-View-Controller)

## Database
Nama Database:

```
db_dealermotor_231011402802
```

## Fitur Aplikasi
- Login
- CRUD Data Customer
- CRUD Data Motor
- CRUD Data Penjualan Unit
- Pencarian Data Motor
- Validasi Input
- Laporan Penjualan
- Koneksi Database menggunakan JDBC dan PreparedStatement

## Struktur Project

```
DealerMotor
├── src
├── nbproject
├── screenshots
├── db_dealermotor_231011402802.sql
├── README.md
├── build.xml
└── manifest.mf
```

## Screenshot Aplikasi

### Login
![Login](screenshots/login.png)

### Menu Utama
![Menu Utama](screenshots/menu-utama.png)

### Data Customer
![Data Customer](screenshots/data-customer.png)

### Data Motor
![Data Motor](screenshots/data-motor.png)

### Data Penjualan Unit
![Data Penjualan Unit](screenshots/data-penjualan-unit.png)

### Laporan Penjualan
![Laporan Penjualan](screenshots/laporan-penjualan.png)

## Cara Menjalankan Aplikasi

1. Import database `db_dealermotor_231011402802.sql` ke MySQL.
2. Buka project menggunakan NetBeans.
3. Pastikan JDBC Driver MySQL sudah ditambahkan.
4. Sesuaikan konfigurasi koneksi database pada file `Koneksi.java`.
5. Jalankan aplikasi melalui form `Login`.

## Akun Login

Contoh akun:

- Username : admin
- Password : admin123

*(Sesuaikan dengan data yang ada pada tabel `user` di database.)*

## Author

Arfiannisa Kayla  
NIM 231011402802