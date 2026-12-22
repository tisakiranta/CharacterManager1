# Character Manager — Java Visual SIH-6406

## Identitas Mahasiswa

- **Nama:** Tisa Kiranta Br Tarigan
- **NIM:** 253303621277
- **Program Studi:** Sistem Informasi
- **Mata Kuliah:** Java Visual SIH-6406
- **Universitas:** Universitas Prima Indonesia (UNPRI)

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

#### Properti Tambahan

Selain penerapan tema, saya menambahkan dua properti tambahan pada komponen Swing:

1. **`setToolTipText()`**

   Digunakan untuk menampilkan informasi tambahan ketika kursor diarahkan ke komponen. Properti ini membantu pengguna memperoleh informasi karakter tanpa membuat tampilan utama terlalu penuh.

2. **`setBorder()`**

   Digunakan untuk memberikan batas visual pada kartu karakter agar setiap kartu terlihat lebih terstruktur dan mudah dibedakan.

#### Screenshot TP10

**Sebelum Penerapan Theming (v0.3)**

![Screenshot TP10 Sebelum](TP10-sebelum.png)

**Sesudah Penerapan Theming (v0.4)**

![Screenshot TP10 Sesudah](TP10-sesudah.png)

#### Analisis MVC TP10

Dalam penerapan konsep MVC, kelas `Character` dan `CharacterManager` berperan sebagai Model yang menyimpan serta mengelola data karakter. Kelas `MainWindow` berperan sebagai View yang menampilkan informasi karakter melalui komponen GUI. Sementara itu, `AppTheme` membantu mengatur tampilan visual aplikasi agar konsisten.

Dengan pemisahan tersebut, pengelolaan data karakter dan pengaturan tampilan aplikasi menjadi lebih terstruktur serta mudah dikembangkan.

#### Dokumen Analisis TP10

[Google Docs — Analisis Character Manager TP10](https://docs.google.com/document/d/13fL44pyaYmRN8SnUlelZqUbhwFtleaJcuyZHcS7a3II/edit?usp=sharing)

---

### AP16 — Sprint #5 (TP12)

**Character Manager — Layout, UI Responsif & Analisis MVC**

- Branch: `ap16-sprint-5`
- [Lihat kode dan dokumentasi AP16 Sprint #5](https://github.com/tisakiranta/CharacterManager1/tree/ap16-sprint-5)

#### Deskripsi Proyek

Pada Sprint #5, aplikasi Character Manager dikembangkan dengan fokus pada penyusunan tampilan menggunakan Layout Manager pada Java Swing. Pengembangan ini bertujuan membuat tampilan aplikasi lebih terstruktur, mudah disesuaikan, dan nyaman digunakan.

Implementasi mencakup penggunaan `BorderLayout`, `GridLayout`, `BoxLayout`, panel bertingkat (nested panel), daftar karakter dengan `JScrollPane`, legenda tipe karakter, dan status bar.

#### Implementasi Layout

Aplikasi menggunakan `BorderLayout` sebagai layout utama untuk membagi jendela menjadi beberapa area:

| Posisi | Komponen | Fungsi |
|---|---|---|
| NORTH | Header | Menampilkan judul aplikasi dan informasi jumlah karakter. |
| WEST | Form tambah karakter | Memungkinkan pengguna menambahkan karakter. |
| CENTER | Daftar karakter dan JScrollPane | Menampilkan kartu karakter yang dapat digulir. |
| EAST | Panel legenda | Menampilkan warna berdasarkan tipe karakter. |
| SOUTH | Status bar | Menampilkan informasi status aplikasi dan versi. |

Panel daftar karakter menggunakan `GridLayout` dengan satu kolom agar kartu karakter tersusun secara vertikal. Panel tersebut ditempatkan di dalam panel pembungkus sebelum dimasukkan ke `JScrollPane`.

#### Wireframe Layout Aplikasi

Berikut gambaran susunan komponen utama aplikasi Character Manager:

```text
+----------------------------------------------------------+
|                         NORTH                            |
|              Header: Character Manager                   |
|                  Informasi Jumlah                        |
+----------------+-------------------------+---------------+
|                |                         |               |
|      WEST      |         CENTER          |     EAST      |
|                |                         |               |
|   Form Tambah  |     Daftar Karakter      |    Legenda    |
|    Karakter    |       JScrollPane       | Tipe Karakter |
|                |                         |               |
|                |   Rata-rata Level        |               |
+----------------+-------------------------+---------------+
|                         SOUTH                            |
|            Status Aplikasi                 v0.5           |
+----------------------------------------------------------+
```

Wireframe tersebut menunjukkan pembagian tampilan menggunakan `BorderLayout`. Setiap area memiliki fungsi tersendiri sehingga susunan komponen lebih terstruktur dan mudah dikembangkan.

#### Header dan Informasi Karakter

Bagian header menampilkan judul aplikasi Character Manager serta jumlah karakter yang dikelola.

Informasi rata-rata level karakter ditampilkan pada bagian bawah daftar karakter. Informasi tersebut diperbarui melalui method `refreshList()` ketika data karakter berubah.

#### Status Bar

Status bar ditempatkan di bagian `SOUTH` menggunakan `BorderLayout`.

- Bagian kiri menampilkan informasi jumlah karakter dan status aplikasi.
- Bagian kanan menampilkan versi aplikasi, yaitu `v0.5`.

#### Tema dan Warna Aplikasi

Pengaturan warna dan font dipusatkan pada kelas `AppTheme.java` agar tampilan aplikasi lebih konsisten.

Tema aplikasi menggunakan gaya dark navy dengan warna pembeda untuk setiap tipe karakter:

| Tipe Karakter | Warna |
|---|---|
| WARRIOR | Merah |
| MAGE | Biru |
| ARCHER | Hijau |
| HEALER | Ungu |

Penggunaan `AppTheme` membuat pengaturan tampilan lebih terpusat. Perubahan warna atau font dapat dilakukan melalui satu kelas tanpa harus mengubah banyak bagian pada `MainWindow`.

#### Data Karakter

Aplikasi menampilkan delapan karakter dengan tipe dan level yang berbeda.

| No. | Nama | Tipe | Level |
|---:|---|---|---:|
| 1 | Arjuna | WARRIOR | 5 |
| 2 | Merlin | MAGE | 3 |
| 3 | Athena | ARCHER | 4 |
| 4 | Laksmi | HEALER | 6 |
| 5 | Bima | WARRIOR | 7 |
| 6 | Morgana | MAGE | 8 |
| 7 | Ragnar | WARRIOR | 2 |
| 8 | Freya | ARCHER | 6 |

#### Pengujian Tampilan Responsif

Pengujian dilakukan dengan mengubah ukuran jendela aplikasi untuk mengetahui bagaimana komponen menyesuaikan diri.

**Screenshot 1 — Tampilan Awal**

![Screenshot TP12 Tampilan Awal](TP12-awal.png)

Keterangan: Tampilan aplikasi pada ukuran jendela normal.

**Screenshot 2 — Tampilan Diperlebar**

![Screenshot TP12 Tampilan Diperlebar](TP12-lebar.png)

Keterangan: Jendela aplikasi diperlebar untuk mengamati perubahan ruang pada daftar karakter dan komponen lainnya.

**Screenshot 3 — Tampilan Diperkecil**

![Screenshot TP12 Tampilan Diperkecil](TP12-kecil.png)

Keterangan: Jendela aplikasi diperkecil untuk menguji penyesuaian layout dan penggunaan scrollbar ketika ruang daftar karakter tidak mencukupi.

#### Tabel Pengamatan Resize

| Pengujian | Prediksi | Hasil Pengamatan |
|---|---|---|
| Ukuran normal | Semua komponen terlihat. | Komponen tampil sesuai pembagian layout. |
| Jendela diperlebar | Area daftar karakter menjadi lebih luas. | Daftar karakter memperoleh ruang lebih besar. |
| Jendela diperkecil | Ruang daftar karakter berkurang dan scrollbar muncul jika diperlukan. | Scrollbar membantu melihat daftar karakter ketika konten melebihi ruang yang tersedia. |

*Catatan: Sesuaikan hasil pengamatan dengan screenshot aktual setelah pengujian aplikasi.*

#### Alasan Pemilihan Layout Manager

**BorderLayout**

`BorderLayout` dipilih sebagai layout utama karena dapat membagi jendela menjadi lima area, yaitu `NORTH`, `SOUTH`, `EAST`, `WEST`, dan `CENTER`. Pembagian ini memudahkan penempatan header, form, daftar karakter, legenda, dan status bar.

**GridLayout**

`GridLayout` digunakan pada panel daftar karakter agar setiap kartu tersusun dalam satu kolom dengan jarak yang konsisten.

**BoxLayout**

`BoxLayout.Y_AXIS` dipilih untuk panel legenda karena komponen perlu disusun secara vertikal. Layout ini memudahkan penambahan tipe karakter baru secara berurutan.

**Layout yang Tidak Dipilih**

`FlowLayout` tidak dipilih sebagai layout utama karena penyusunan komponen mengikuti aliran kiri ke kanan dan dapat berpindah baris ketika ruang tidak mencukupi. Hal tersebut kurang sesuai untuk pembagian area aplikasi yang sudah ditentukan.

`GridLayout` juga tidak dipilih sebagai layout utama karena seluruh area akan dibagi menjadi sel yang sama, padahal header, daftar karakter, legenda, dan status bar memiliki kebutuhan ruang yang berbeda.

#### Analisis Struktur Panel

Struktur tampilan dibuat secara bertingkat atau nested panel. Panel utama menggunakan `BorderLayout` sebagai wadah seluruh komponen. Bagian `NORTH` berisi panel header, `WEST` berisi form tambah karakter, `CENTER` berisi panel pembungkus daftar karakter yang dimasukkan ke dalam `JScrollPane`, `EAST` berisi panel legenda, sedangkan `SOUTH` berisi status bar.

Struktur bertingkat ini membuat setiap bagian memiliki tanggung jawab tampilan masing-masing. Dengan demikian, pengaturan satu panel tidak harus mengubah seluruh komponen aplikasi.

#### Analisis MVC

Proyek ini menerapkan pemisahan antara bagian Model dan View.

**Model terdiri dari:**

- `Character.java`: menyimpan data karakter.
- `CharacterManager.java`: mengelola kumpulan karakter.
- `CharacterType.java`: mendefinisikan tipe karakter menggunakan enum.

**View terdiri dari:**

- `MainWindow.java`: mengatur tampilan utama aplikasi.
- `CharacterFormPanel.java`: menampilkan form untuk menambahkan karakter.
- `AppTheme.java`: mengatur warna, font, dan tema aplikasi.

`Main.java` berfungsi sebagai titik awal aplikasi, membuat data karakter, dan menjalankan tampilan menggunakan `SwingUtilities.invokeLater()`.

Pemisahan ini membuat kode lebih mudah dipelihara. Contohnya, jika daftar karakter ingin diubah dari kumpulan `JLabel` menjadi `JTable`, perubahan dapat difokuskan pada bagian View tanpa harus mengubah cara Model menyimpan data karakter.

#### Dokumen Analisis TP12

[Google Docs — Analisis Character Manager TP12](https://docs.google.com/document/d/1UBbkj-cEvfovZtb-TRMIS8zx4XC6FR_dXmFMy96oK2o/edit?usp=sharing)

---


# TP14 — Character Manager Sprint #6

### Deskripsi

Pada TP14, aplikasi Character Manager dikembangkan dengan menambahkan fitur input karakter melalui Java Swing. Pengembangan ini berfokus pada pembuatan form, validasi data pada View dan Model, serta penanganan pesan kesalahan agar data yang dimasukkan sesuai dengan aturan aplikasi.

### Implementasi Form Input

Form input dibuat menggunakan kelas `CharacterFormPanel.java` yang berada di package `view`.

Komponen yang digunakan:
- `JTextField` untuk memasukkan nama karakter.
- `JComboBox<CharacterType>` untuk memilih tipe karakter.
- `JSpinner` untuk memasukkan level karakter dengan rentang 1 sampai 99.
- Tombol Simpan untuk menambahkan karakter ke dalam `CharacterManager`.

Setelah karakter berhasil ditambahkan, daftar karakter diperbarui agar karakter baru langsung terlihat pada aplikasi.

### Implementasi Validasi

Validasi nama dilakukan melalui method `validateName()` dengan urutan pemeriksaan:

1. Kelengkapan nama: nama tidak boleh kosong.
2. Panjang nama: harus terdiri dari 3 sampai 20 karakter.
3. Format nama: hanya boleh menggunakan huruf dan spasi.
4. Keunikan nama: nama tidak boleh sama dengan karakter yang sudah terdaftar.

Selain validasi pada View, kelas `Character.java` juga melakukan validasi pada Model. Dengan demikian, aturan data tetap diterapkan meskipun objek Character dibuat tanpa melalui form.

### Validasi Tambahan (Mini Challenge)

Dua validasi tambahan yang diterapkan pada Model:

1. Nama tidak boleh memiliki spasi di awal atau akhir.
2. Nama tidak boleh memiliki spasi ganda secara berurutan.

Selain itu, tipe MAGE memiliki batas level maksimum 60. Aturan ini diterapkan pada Model sehingga karakter MAGE dengan level lebih dari 60 akan ditolak.

### Tabel Pengujian

| No. | Input | Hasil yang Diharapkan | Hasil Aktual |
|---|---|---|---|
| 1 | Nama kosong | Ditolak | Ditolak, muncul pesan "Nama wajib diisi" |
| 2 | Nama kurang dari 3 karakter | Ditolak | Ditolak |
| 3 | Nama mengandung angka | Ditolak | Ditolak |
| 4 | Nama duplikat (Arjuna) | Ditolak | Ditolak, muncul pesan nama sudah dipakai |
| 5 | Bima Baru, WARRIOR, level 5 | Berhasil | Berhasil |
| 6 | Bima Sakti, ARCHER, level 10 | Berhasil | Berhasil |
| 7 | Gandalf, MAGE, level 61 | Ditolak | Ditolak |
| 8 | Merlin Baru, MAGE, level 60 | Berhasil | Berhasil |

### Screenshot Pengujian

**1. Validasi Nama Kosong**

![Validasi nama kosong](tp14-error-nama-kosong.png)

Program menampilkan pesan kesalahan ketika nama karakter tidak diisi.

**2. Validasi Nama Duplikat**

![Validasi nama duplikat](tp14-error-nama-duplikat.png)

Program menolak penambahan karakter dengan nama yang sudah digunakan.

**3. Berhasil Menambahkan Karakter**

![Berhasil menambahkan karakter](tp14-sukses-tambah-karakter.png)

Karakter berhasil ditambahkan dan langsung ditampilkan pada daftar karakter.

### Analisis MVC

Pada pengembangan TP14, bagian View bertanggung jawab menerima input dan menampilkan pesan kesalahan kepada pengguna. Sementara itu, Model bertanggung jawab memastikan data karakter memenuhi aturan yang telah ditentukan.

Validasi pada kedua lapisan diperlukan karena objek Character dapat dibuat dari sumber lain, misalnya pembacaan file JSON, tanpa melewati form. Oleh karena itu, validasi Model tetap diperlukan untuk menjaga konsistensi data.

### Catatan Implementasi dan Kompromi Sementara

Pada Sprint #6, event tombol Simpan masih menggunakan lambda ActionListener agar implementasi lebih sederhana. Form juga memanggil `CharacterManager` secara langsung untuk menambahkan karakter. Pendekatan ini merupakan kompromi sementara agar fitur dapat berjalan sesuai kebutuhan sprint. Pada pengembangan berikutnya, tanggung jawab tersebut dapat dipindahkan ke Controller agar pemisahan MVC menjadi lebih baik.

### Dokumentasi Google Docs

Link Google Docs Analisis TP14:
https://docs.google.com/document/d/1laryMaOZ2D1erM6IhQReMYirsyhEaVT6VrHf1iMZh2U/edit?usp=sharing
