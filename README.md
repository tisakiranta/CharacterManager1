# Character Manager — Java Visual SIH-6406

**Universitas Prima Indonesia (UNPRI)**  
**Program Studi Sistem Informasi**

Repository ini berisi kumpulan tugas praktikum Java Visual yang dikerjakan berdasarkan tahapan sprint. Setiap sprint mengembangkan aplikasi Character Manager dengan menerapkan konsep pemrograman Java, Object-Oriented Programming (OOP), Java Swing, pengelolaan data, serta konsep Model-View-Controller (MVC).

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

Aplikasi juga menampilkan jumlah karakter dan rata-rata level berdasarkan data yang dikelola oleh `CharacterManager`. Dengan adanya tampilan GUI, informasi karakter dapat dilihat secara lebih terstruktur dan mudah dipahami.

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

### TP10 — Sprint #4

**Character Manager — Component Properties, Theming & MVC Analysis**

Pada TP10, aplikasi Character Manager dikembangkan lebih lanjut dengan memperhatikan pengaturan properti komponen Java Swing, penerapan tema tampilan (theming), serta pemisahan tanggung jawab berdasarkan konsep Model-View-Controller (MVC).

Pengembangan ini berfokus pada penggunaan properti komponen Swing seperti `setForeground()`, `setBackground()`, `setOpaque()`, `setPreferredSize()`, dan pengaturan ukuran jendela menggunakan `pack()`.

Selain itu, peng