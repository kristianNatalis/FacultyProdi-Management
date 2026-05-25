# 🏫 Campus Academic System: Faculty & Prodi Manager

[![Language](https://img.shields.io/badge/language-Java-orange.svg)](https://www.oracle.com/java/)
[![OOP Paradigm](https://img.shields.io/badge/paradigm-Object--Oriented-blue.svg)](https://en.wikipedia.org/wiki/Object-oriented_programming)
[![Relationship](https://img.shields.io/badge/relationship-Object%20Aggregation-subgreen.svg)](https://github.com/)

## Tentang Proyek

**Faculty & Prodi Manager** (atau **KelolaFakultas**) adalah sebuah aplikasi berbasis konsol (*command-line interface*) yang dirancang khusus untuk mensimulasikan sistem manajemen data akademik pada institusi pendidikan tinggi. Proyek ini dikembangkan untuk mempermudah administrator kampus dalam mengorganisasi, memetakan, dan menganalisis metrik data program studi yang bernaung di bawah suatu fakultas tertentu. Melalui sistem ini, pengguna dapat menginputkan data akademik secara dinamis, melakukan penyaringan program studi berdasarkan tingkat akreditasi nasional, serta menghitung rata-rata persebaran mahasiswa secara otomatis guna mendukung proses pengambilan keputusan atau evaluasi mutu internal kampus.

Arsitektur aplikasi ini dibangun menggunakan bahasa pemrograman **Java** dengan mengedepankan efisiensi struktur data modular. Program ini berhasil menjembatani interaksi data yang kompleks melalui antarmuka terminal yang interaktif, menjadikannya sebuah contoh cetak biru (*blueprint*) yang sangat baik untuk penerapan sistem manajemen informasi akademik skala kecil yang menuntut akurasi data matematis tinggi.

---

## Penerapan Konsep Object-Oriented Programming (OOP)

Logika pemrograman dalam proyek ini menerapkan pilar dasar pemrograman berorientasi objek secara murni, dengan fokus utama pada hubungan relasional antar-objek yang dikenal sebagai **Agregasi Objek (Has-A Relationship)**. Dalam arsitektur ini, entitas `Prodi` dirancang sebagai objek independen yang mengenkapsulasi data spesifik seperti kode prodi, nama prodi, jenjang akreditasi, dan jumlah mahasiswa aktif. Prinsip enkapsulasi diterapkan secara ketat lewat penggunaan hak akses *private* pada atribut, yang hanya dapat diakses atau diubah melalui metode *getter* dan *setter*.

Struktur data tersebut kemudian diintegrasikan ke dalam kelas `Fakultas`. Melalui konsep agregasi, kelas `Fakultas` mengemas *array* dari objek program studi (`Prodi[] daftarProdi`) sebagai salah satu atribut utamanya. Pendekatan modular ini memberikan kemampuan bagi kelas `Fakultas` untuk bertindak sebagai kontainer logis yang mengontrol seluruh siklus pemrosesan data di bawahnya. Hal ini termasuk melakukan iterasi menyeluruh untuk menampilkan laporan informasi akademik, mengeksplorasi data internal untuk memfilter program studi tertentu, hingga melakukan operasi aritmetika guna menghitung kalkulasi rata-rata jumlah mahasiswa secara terpusat.

---

## Alur Kerja dan Fungsionalitas Program

Ketika aplikasi dijalankan melalui kelas eksekusi utama `KelolaFakultas`, sistem akan memandu pengguna melalui alur kerja pemrosesan data yang terstruktur langsung dari terminal:

### 1. Enkapsulasi Data Masukan (Input Phase)
Program memanfaatkan objek `Scanner` untuk menangkap input dinamis dari pengguna. Sistem akan meminta pengguna untuk menentukan jumlah program studi yang ingin didaftarkan terlebih dahulu, diikuti dengan pengisian detail komprehensif dari masing-masing program studi tersebut. Setelah instansiasi objek-objek `Prodi` selesai dilakukan dan disimpan ke dalam *array*, pengguna diminta untuk memasukkan identitas utama fakultas untuk mengunci hubungan agregasi antar-kelas.

### 2. Pengolahan Data dan Pelaporan Statistik (Processing Phase)
Setelah seluruh data akademik berhasil diikat di dalam objek fakultas, sistem secara otomatis mengeksekusi tiga fungsi evaluasi utama:
- **Tampilkan Semua Prodi:** Menghasilkan laporan visual berbentuk tabel rapi di terminal yang menampilkan seluruh informasi kode, nama prodi, akreditasi, serta jumlah mahasiswa dari setiap program studi yang terdaftar.
- **Pencarian Berdasarkan Akreditasi:** Melakukan pencarian spesifik di dalam *array* untuk menyaring dan menampilkan program studi yang memiliki peringkat akreditasi tertentu (misalnya akreditasi "A"), lengkap dengan penanganan kondisi jika data tidak ditemukan.
- **Kalkulasi Metrik Mahasiswa:** Menjalankan algoritma akumulasi nilai untuk menghitung total mahasiswa global di fakultas tersebut, kemudian membaginya dengan jumlah prodi untuk menghasilkan nilai rata-rata (*mean*) persebaran mahasiswa dalam bentuk angka desimal presisi.

---

## Panduan Kompilasi dan Eksekusi

Aplikasi ini murni berjalan di atas lingkungan terminal (*CLI*) tanpa bergantung pada pustaka eksternal atau *framework* rumit, sehingga sangat ringan dan memiliki portabilitas yang tinggi untuk dijalankan di sistem operasi Linux maupun Windows. Untuk menjalankan proyek ini, pastikan Java Development Kit (JDK) sudah terpasang dengan benar pada perangkat Anda.

Anda dapat membuka terminal, masuk ke direktori tempat berkas-berkas `.java` ini berada, lalu lakukan kompilasi menggunakan perintah standar compiler Java. Pastikan semua berkas dalam paket kompilasi yang sama ikut terproses. Setelah berkas *bytecode* (`.class`) berhasil terbentuk, program utama dapat langsung dieksekusi untuk mensimulasikan manajemen data fakultas secara interaktif dari baris perintah terminal Anda.
