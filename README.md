# Character Manager — Java Visual SIH-6406

**Universitas Prima Indonesia (UNPRI)**  
**Program Studi Sistem Informasi**

Repository ini berisi kumpulan tugas praktikum mata kuliah Java Visual yang dikembangkan secara bertahap berdasarkan sprint.

## Daftar Tugas dan Sprint

### AP3 — Sprint #1 (TP3)
**Character Manager — Build, Extend & Analyze Class Skeleton**

- Branch: `ap3-sprint-1`
- [Lihat kode dan dokumentasi AP3 Sprint #1](https://github.com/tisakiranta/CharacterManager1/tree/ap3-sprint-1)

### AP6 — Sprint #2 (TP5)
**Character Manager — CharacterManager, Analytics & Object Reference**

- Branch: `ap6-sprint-2`
- [Lihat kode dan dokumentasi AP6 Sprint #2](https://github.com/tisakiranta/CharacterManager1/tree/ap6-sprint-2)

### AP10 — Sprint #3 (TP8)
**Character Manager — MainWindow, Dynamic Data & MVC Analysis**

- Branch: `ap10-sprint-3`
- [Lihat kode dan dokumentasi AP10 Sprint #3](https://github.com/tisakiranta/CharacterManager1/tree/ap10-sprint-3)

#### Implementasi MainWindow

Pada TP8, aplikasi Character Manager dikembangkan dari aplikasi berbasis console menjadi aplikasi GUI menggunakan Java Swing. Kelas `MainWindow` dibuat dengan mewarisi (`extends`) kelas `JFrame`. Data karakter ditampilkan secara dinamis menggunakan perulangan `for-each` dan komponen `JLabel`.

Aplikasi juga menampilkan jumlah karakter dan rata-rata level berdasarkan data yang dikelola oleh `CharacterManager`.

#### Screenshot TP8

**Sebelum Penambahan Karakter**

Pada kondisi awal, aplikasi menampilkan lima karakter, yaitu Arjuna, Merlin, Athena, Laksmi, dan Bima. Total karakter adalah 5 dengan rata-rata level 5,00.

![Screenshot TP8 Sebelum](TP8-sebelum.png)

**Sesudah Penambahan Karakter**

Setelah penambahan karakter, aplikasi menampilkan delapan karakter. Total karakter berubah menjadi 8 dan rata-rata level menjadi 5,13.

![Screenshot TP8 Sesudah](TP8-sesudah.png)

#### Aliran Data dan MVC

`Main.java` bertugas sebagai titik awal aplikasi. Kelas ini membuat objek `CharacterManager`, menambahkan data karakter, kemudian memberikan objek tersebut kepada `MainWindow`.

`CharacterManager` berperan sebagai Model yang mengelola kumpulan karakter, menyediakan daftar karakter, dan menghitung rata-rata level. Sementara itu, `MainWindow` berperan sebagai View yang mengambil data dari Model dan menampilkannya melalui komponen GUI seperti `JLabel`.

Dengan demikian, pengelolaan data dan tampilan aplikasi memiliki tanggung jawab yang berbeda sesuai konsep MVC.

#### Karakter Baru

Karakter yang ditambahkan pada TP8:

- **Laksmi** — HEALER, Level 6. Ditambahkan sebagai karakter pendukung dengan kemampuan penyembuhan.
- **Bima** — WARRIOR, Level 7. Ditambahkan sebagai karakter petarung dengan level tinggi.
- **Morgana** — MAGE, Level 8. Ditambahkan sebagai karakter penyihir dengan level tertinggi.
- **Ragnar** — WARRIOR, Level 2. Ditambahkan sebagai karakter petarung dengan level rendah.
- **Freya** — ARCHER, Level 6. Ditambahkan sebagai karakter pemanah.

#### Dokumen Analisis TP8

[Google Docs — Analisis Character Manager TP8](https://docs.google.com/document/d/1v2Zi0yl9s2j8avFf8x0IP74jFcj4JJM9QB9TH5dbBmo/edit?usp=sharing)

---

### AP13 — Sprint #4 (TP10)
**Character Manager — Component Properties, Theming & MVC Analysis**

- Branch: `ap13-sprint-4`
- [Lihat kode dan dokumentasi AP13 Sprint #4](https://github.com/tisakiranta/CharacterManager1/tree/ap13-sprint-4)

#### Implementasi Theming dan Component Properties

Pada TP10, aplikasi Character Manager dikembangkan dengan menerapkan pengaturan tampilan komponen GUI menggunakan Java Swing. Pengaturan warna, font, dan border dipusatkan pada kelas `AppTheme` agar tampilan aplikasi lebih konsisten dan mudah dikelola.

Kelas `MainWindow` menggunakan pengaturan dari `AppTheme` untuk menampilkan kartu karakter dengan warna berdasarkan role masing-masing karakter. Selain itu, karakter dengan level 5 atau lebih tinggi mendapatkan penekanan tampilan berupa warna emas dan font tebal.

Pemisahan pengaturan tema ke dalam `AppTheme` membantu mengurangi pengulangan kode serta memudahkan perubahan tampilan aplikasi.

### Properti Tambahan

Selain penerapan tema, saya menambahkan dua properti
tambahan pada komponen Swing:

1. **setToolTipText()**

   Digunakan untuk menampilkan informasi tambahan ketika
   kursor diarahkan ke komponen. Properti ini membantu
   pengguna memperoleh informasi karakter tanpa membuat
   tampilan utama terlalu penuh.

2. **setBorder()**

   Digunakan untuk memberikan batas visual pada kartu
   karakter agar setiap kartu terlihat lebih terstruktur
   dan mudah dibedakan.
## Screenshot TP10

### Sebelum Penerapan Theming (v0.3)

![Screenshot TP10 Sebelum](TP10-sebelum.png)

### Sesudah Penerapan Theming (v0.4)

![Screenshot TP10 Sesudah](TP10-sesudah.png)

#### Analisis MVC TP10

Dalam penerapan konsep MVC, kelas `Character` dan `CharacterManager` berperan sebagai Model yang menyimpan serta mengelola data karakter. Kelas `MainWindow` berperan sebagai View yang menampilkan informasi karakter melalui komponen GUI. Sementara itu, `AppTheme` membantu mengatur tampilan visual aplikasi agar konsisten.

Dengan pemisahan tersebut, pengelolaan data karakter dan pengaturan tampilan aplikasi menjadi lebih terstruktur serta mudah dikembangkan.

### Dokumen Analisis TP10

[Google Docs — Analisis Character Manager TP10](https://docs.google.com/document/d/13fL44pyaYmRN8SnUlelZqUbhwFtleaJcuyZHcS7a3II/edit?usp=sharing)

---

## Identitas Mahasiswa

- **Nama:** Tisa Kiranta Br Tarigan
- **NIM:** 253303621277
- **Program Studi:** Sistem Informasi
- **Mata Kuliah:** Java Visual SIH-6406