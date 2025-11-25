# Proyek Automasi Pengujian Web dengan Selenium dan Java

Proyek ini merupakan contoh implementasi automasi pengujian fungsional pada aplikasi web demo [Sauce Demo](https://www.saucedemo.com/). Proyek ini dibangun sebagai bagian dari portofolio untuk menunjukkan keahlian dalam bidang *Software Quality Assurance*, khususnya dalam automasi pengujian menggunakan Java dan Selenium.

## 🎯 Tujuan Proyek

Tujuan utama dari proyek ini adalah untuk mendemonstrasikan kemampuan dalam:
- Menganalisis dan membuat skenario pengujian untuk fungsionalitas utama aplikasi web (Login & Inventaris).
- Merancang dan membangun *framework* automasi pengujian dari awal.
- Menerapkan *design pattern* dan *best practice* dalam kode automasi, seperti **Page Object Model (POM)**.
- Menggunakan **TestNG** sebagai *test runner* untuk mengelola dan mengeksekusi *test suite*.
- Mengintegrasikan mekanisme *reporting* dan *screenshot* otomatis saat terjadi kegagalan tes.
- Mengelola dependensi dan *build lifecycle* proyek menggunakan **Maven**.

---

## ✨ Fitur Utama Framework

Framework ini dirancang dengan beberapa fitur untuk memastikan skalabilitas, keterbacaan, dan kemudahan pemeliharaan:

1.  **Page Object Model (POM)**
    - Setiap halaman pada aplikasi direpresentasikan sebagai sebuah *class* Java (`LoginPage`, `InventoryPage`).
    - Elemen UI dan logika interaksi dikapsulasi di dalam *class* halaman masing-masing, memisahkan logika tes dari detail implementasi UI.
    - Ini membuat skrip tes menjadi lebih bersih, mudah dibaca, dan tidak mudah rusak saat ada perubahan pada UI.

2.  **TestNG Suite Management**
    - Skenario pengujian dikelompokkan dan dikelola menggunakan file `testng.xml`.
    - Memungkinkan eksekusi tes secara selektif, paralelisasi (jika dikonfigurasi), dan pengiriman parameter (seperti kredensial login) dari luar kode tes.

3.  **Base Test & Base Page**
    - Terdapat `BaseTest` untuk menangani konfigurasi awal (setup) dan akhir (teardown) yang sama untuk semua tes, seperti inisialisasi dan penutupan WebDriver.
    - `BasePage` menyediakan fungsionalitas umum yang dapat digunakan oleh semua *page class*.

4.  **Screenshot on Failure**
    - Menggunakan **TestNG Listener** (`ScreenshotListener`), *framework* ini akan secara otomatis mengambil *screenshot* dari halaman web pada saat tes mengalami kegagalan (`FAILED`).
    - *Screenshot* disimpan di direktori `target/screenshots/`, yang sangat membantu dalam proses *debugging* dan analisis kegagalan.

5.  **Reusable Components**
    - Kompleksitas halaman dipecah lebih lanjut menjadi komponen yang dapat digunakan kembali (contoh: `HeaderComponent`), memungkinkan modularitas yang lebih baik.

---

## 🛠️ Teknologi yang Digunakan

- **Bahasa Pemrograman**: `Java 17`
- **Library Automasi**: `Selenium WebDriver 4.27.0`
- **Test Runner Framework**: `TestNG 7.10.2`
- **Build & Dependency Management**: `Apache Maven`
- **Utility**: `Commons IO` (untuk operasi file seperti screenshot).

---

## 🚀 Cara Menjalankan Tes

Pastikan Anda memiliki **JDK (versi 11 atau lebih tinggi)** dan **Apache Maven** terinstal di sistem Anda.

  **Jalankan Tes melalui Maven**
    Proyek ini dikonfigurasi untuk menjalankan tes menggunakan `maven-surefire-plugin` yang secara otomatis menggunakan *suite* dari `src/test/resources/testng.xml`.

    Gunakan perintah berikut di terminal dari direktori *root* proyek:
    ```bash
    mvn clean test
    ```
    Maven akan mengunduh semua dependensi yang diperlukan, mengompilasi kode, dan menjalankan skenario pengujian yang telah didefinisikan.

---

## 📊 Laporan Hasil Tes

- **Laporan Surefire**: Hasil eksekusi tes (berisi status *PASS/FAIL*) dapat ditemukan di direktori `target/surefire-reports/`. Buka file `index.html` atau `emailable-report.html` di *browser* Anda.
- **Screenshots**: Jika ada tes yang gagal, *screenshot* akan tersedia di direktori `target/screenshots/`.

---

