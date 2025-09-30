# SISTEM MANAJEMEN DATA KARYAWAN
## LATAR BELAKANG
Pengelolaan data karyawan masih sering dilakukan secara manual sehingga menimbulkan berbagai masalah, seperti data sulit dicari, rawan duplikasi, dan lambat dalam pembuatan laporan. Untuk mengatasi hal tersebut, dibutuhkan sistem manajemen data karyawan berbasis komputer agar lebih rapi, efisien, dan aman.
Sistem ini memanfaatkan konsep Object-Oriented Programming (OOP).

### POIN POSTTEST 3
1. Menerapkan encapsulation (getter dan setter)
2. Menerapkan inheritance (minimal memiliki 1 superclass dengan 2 subclass)
Nilai tambah : Menerapkan Overriding

Dalam sistem ini, encapsulation diterapkan dengan menggunakan getter dan setter pada setiap atribut karyawan sehingga data terlindungi dan dapat diakses dengan aman. Sistem juga menerapkan inheritance dengan membuat satu superclass Karyawan dan dua subclass, yaitu KaryawanTetap dan KaryawanKontrak, yang masing-masing memiliki atribut tambahan sesuai tipe karyawan. Sistem saya juga menerapkan overriding, di mana metode tampilkanInfo() di subclass menimpa metode dari superclass sehingga informasi yang ditampilkan sesuai dengan tipe karyawan.

### POIN POSTTEST 4
1. Menerapkan Abstraction (minimal 1 abstract class atau 1 interface).
2. Menerapkan Polymorphism (minimal menggunakan 1 Overloading dan 1 Overriding).
Nilai tambah : Menggunakan kombinasi abstract class dan interface secara bersamaan dalam program.

Dalam sistem ini, abstraction diterapkan dengan membuat abstract class Karyawan yang berisi atribut umum seperti id, nama, jabatan, dan gaji, serta metode abstrak tampilkanInfo() yang wajib diimplementasikan oleh subclass. Lalu interface Tunjangan yang mendefinisikan metode hitungTunjangan() sehingga setiap kelas yang mengimplementasinya harus menyediakan perhitungan tunjangan masing-masing. Lalu polymorphism, yaitu melalui overriding pada metode tampilkanInfo() di KaryawanTetap dan KaryawanKontrak untuk menampilkan informasi sesuai tipe karyawan, serta overloading pada metode pencarian karyawan di kelas LayananKaryawan, di mana terdapat metode cariKaryawanById(int id) dan cariKaryawanByNama(String nama). Sistem saya juga menggunakan kombinasi abstract class (Karyawan) dan interface (Tunjangan) secara bersamaan, sehingga desain sistem lebih fleksibel, dan mudah diperluas

## FITUR PROGRAM (posttest 3)
1. Tambah karyawan
2. Tampilkan semua karyawan
3. Update data karyawan
4. Hapus karyawan
5. Cari karyawan (by ID)
6. Tampilkan info karyawan (by ID)
7. Keluar

### FITUR PROGRAM (posttest 4)
1. Tambah karyawan
2. Tampilkan semua karyawan
3. Update data karyawan
4. Hapus karyawan
5. Cari karyawan (by ID)
6. Tampilkan info karyawan (by ID)
7. Keluar
   
## ALUR PROGRAM
1. User menjalankan program dari kelas utama App yang berada di package main.
2. Program langsung menampilkan menu utama
   
   <img width="349" height="186" alt="image" src="https://github.com/user-attachments/assets/17d5c8b7-76f7-433b-8f3f-8cb33730eafe" />
   
3. User memilih salah satu menu dengan memasukkan angka sesuai pilihan.
   Input dari user diteruskan ke class LayananKaryawan di package service untuk diproses.
   
5. Jika user memilih menu 1

   <img width="369" height="225" alt="image" src="https://github.com/user-attachments/assets/3fdedd5e-7adb-41a1-9184-21c71bc5a29d" />
   
   Data disimpan dalam bentuk objek (KaryawanTetap atau KaryawanKontrak) menggunakan constructor.

6. Jika user memilih menu 2
   
   <img width="431" height="105" alt="image" src="https://github.com/user-attachments/assets/1f1d2a12-a27a-4c45-ae9a-8551efb0c375" />
   
   Sistem menampilkan seluruh data karyawan yang tersimpan.
   Jika daftar kosong, muncul pesan “Tidak ada karyawan yang terdaftar”.

7. Jika user memilih menu 3
   
   <img width="313" height="133" alt="image" src="https://github.com/user-attachments/assets/26d5ce62-0b62-45ed-9c8f-06034c7739c9" />

   Jika ID ditemukan → user memasukkan nama, jabatan, dan gaji baru.
   Method updateKaryawan() dipanggil untuk mengganti data lama dengan data baru.
   Jika ID tidak ditemukan → sistem menampilkan pesan kesalahan.

8. Jika user memilih menu 4

   <img width="283" height="59" alt="image" src="https://github.com/user-attachments/assets/a9ea3b30-6e38-4e68-9819-010d953801f8" />

   Jika ID ditemukan → method hapusKaryawan() dijalankan dan data dihapus dari daftar.
   Jika tidak ditemukan → sistem menampilkan pesan kesalahan.

9. Jika user memilih menu 5

   <img width="438" height="71" alt="image" src="https://github.com/user-attachments/assets/f0580ead-7c15-481f-ab11-111811da5aa8" />

   User memasukkan ID karyawan yang ingin dicari.
   Sistem memanggil method cariKaryawanById().
   Jika data ditemukan → ditampilkan di layar.
   Jika tidak ditemukan → muncul pesan “Karyawan tidak ditemukan”.

10. Jika user memilih menu 6

    <img width="416" height="85" alt="image" src="https://github.com/user-attachments/assets/ddedd378-06d1-47cf-99bb-cbf8c5b4c359" />

    Jika data ditemukan → method tampilkanInfo() dipanggil untuk menampilkan detail lengkap karyawan.
    Jika tidak ditemukan → sistem menampilkan pesan kesalahan.
    Sistem menampilkan data lengkap karyawan termasuk durasi kontrak atau tunjangan

11. Setelah setiap operasi (CRUD atau pencarian), sistem menampilkan status, misalnya:
    “Karyawan berhasil ditambahkan”
    “Data berhasil diupdate”
    “Data berhasil dihapus”

    Program kembali ke menu utama dan menunggu input berikutnya.

    Jika user memilih Keluar (0) → program menampilkan pesan “Keluar program…” lalu berhenti.

    <img width="444" height="62" alt="image" src="https://github.com/user-attachments/assets/e865efe2-8bdd-4298-87a8-2e7b15908d2a" />

## PENJELASAN PROGRAM
### 1. Package Service
LayananKaryawan adalah service class yang berfungsi sebagai pengelola data karyawan:

Menambahkan (CREATE)

Menampilkan (READ)

Mengubah (UPDATE)

Menghapus (DELETE)

Mencari (SEARCH)

Semua operasi dilakukan pada list lokal daftarKaryawan, jadi datanya tersimpan selama program berjalan.

### 2. Package Model
#### 1. Kelas Karyawan (Superclass untuk semua tipe karyawan.)
   Atribut: id, nama, jabatan, gaji.

   Ada getter & setter untuk setiap atribut (enkapsulasi).
   <img width="683" height="264" alt="image" src="https://github.com/user-attachments/assets/89d94a24-cf78-4a5b-b4d9-a2dd14d3e3ab" />

   Method tampilkanInfo() menampilkan ID, nama, jabatan, dan gaji. Method toString() di-override agar bisa ditampilkan sebagai string.
   <img width="719" height="94" alt="image" src="https://github.com/user-attachments/assets/5359e811-01c7-46c5-9aeb-e7963a645908" />

#### 2. Kelas KaryawanTetap (Subclass dari Karyawan untuk karyawan tetap)
   Atribut tambahan: tunjangan.

   Getter & setter tersedia untuk tunjangan.
   <img width="738" height="46" alt="image" src="https://github.com/user-attachments/assets/55fe68f8-4542-4fa9-bf36-19b15ebf5093" />

   Method tampilkanInfo() di-override: menampilkan info dasar + tunjangan.
   <img width="547" height="112" alt="image" src="https://github.com/user-attachments/assets/7a91ab13-1618-4cb5-a999-210c9e1a5c03" />


#### 3. Kelas KaryawanKontrak (Subclass dari Karyawan untuk karyawan kontrak)
   Atribut tambahan: durasiKontrak.

   Getter & setter tersedia untuk durasiKontrak.
   <img width="719" height="53" alt="image" src="https://github.com/user-attachments/assets/0fd244a9-749b-4c0c-a58e-a97d1720d821" />

   Method tampilkanInfo() di-override: menampilkan info dasar + durasi kontrak.
   <img width="626" height="125" alt="image" src="https://github.com/user-attachments/assets/07adc2f0-bce1-4279-8c19-105f000f72e6" />

#### Ringkasan

1. KaryawanTetap dan KaryawanKontrak mewarisi semua atribut dan method dari Karyawan.
2. Method tampilkanInfo() berbeda sesuai tipe karyawan 
3. Struktur ini memudahkan pengelolaan berbagai tipe karyawan di program.

### 3. Package Main
Kelas utama program untuk menjalankan sistem manajemen data karyawan.

Menggunakan Scanner untuk membaca input dari pengguna.
Membuat objek LayananKaryawan untuk mengelola operasi CRUD dan pencarian karyawan.

Program menampilkan menu utama berisi pilihan:

1. Tambah Karyawan
2. Tampilkan Semua Karyawan
3. Update Karyawan
4. Hapus Karyawan
5. Cari Karyawan (by ID)
6. Tampilkan Info Karyawan (by ID)
0. Keluar

User memilih menu dengan memasukkan angka, kemudian program memproses input menggunakan switch-case.






   




