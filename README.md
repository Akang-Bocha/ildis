# Sistem Manajemen Restoran (Restaurant Management System)

## Deskripsi
Program Java untuk manajemen restoran yang mengimplementasikan konsep Pemrograman Berbasis Objek (OOP), Exception Handling, dan File I/O.

## Fitur Utama
- ✅ Manajemen Menu Restoran (Makanan, Minuman, Diskon)
- ✅ Sistem Pemesanan Pelanggan
- ✅ Perhitungan Total Biaya dengan Diskon
- ✅ Penyimpanan & Pembacaan Data dari File
- ✅ Struk Pesanan
- ✅ Exception Handling

## Struktur Kelas

### Abstract Class: MenuItem
Kelas dasar untuk semua item menu dengan atribut:
- `nama` (String)
- `harga` (double)
- `kategori` (String)
- Method abstrak: `tampilMenu()`

### Subclass: Makanan
Menurunkan MenuItem dengan atribut tambahan:
- `jenisMakanan` (String)

### Subclass: Minuman
Menurunkan MenuItem dengan atribut tambahan:
- `jenisMinuman` (String)

### Subclass: Diskon
Menurunkan MenuItem dengan atribut:
- `diskon` (double) - persentase diskon

### Kelas Menu
Mengelola semua item menu menggunakan `ArrayList<MenuItem>`

### Kelas Pesanan
Mencatat pesanan pelanggan menggunakan `ArrayList<MenuItem>`

### Kelas Aplikasi Utama
- Menu interaktif untuk pengguna
- Operasi CRUD pada menu
- Pemrosesan pesanan
- Simpan/Muat data ke file

## Cara Menggunakan
1. Compile semua file Java
2. Jalankan `RestaurantManagement` sebagai entry point
3. Ikuti menu interaktif yang tersedia

## Teknologi
- Java 8+
- ArrayList untuk koleksi
- File I/O untuk persistensi data
- Exception Handling untuk error management
