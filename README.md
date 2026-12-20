# Character Manager — TP5 Sprint #2
### CharacterManager, Analytics & Object Reference
**Java Visual SIH-6406 | Universitas Prima Indonesia**

## Deskripsi

Character Manager merupakan aplikasi berbasis Java yang dikembangkan untuk memenuhi tugas TP5 Sprint #2 mata kuliah Java Visual SIH-6406.

Pada sprint ini, aplikasi dikembangkan dengan menerapkan konsep Object-Oriented Programming (OOP), khususnya pengelolaan objek, encapsulation, object reference, static variable, serta penggunaan ArrayList.

Aplikasi dilengkapi dengan fitur pengelolaan karakter, pencarian berdasarkan nama dan jenis karakter, penghapusan data, analisis level, validasi nama duplikat, dan pencarian karakter dengan attackPower tertinggi.

## Struktur Project

CharacterManager1
├── README.md
├── output-tp5.png
└── src
    ├── Main.java
    └── com
        └── unpri
            └── charactermanager
                └── model
                    ├── Character.java
                    ├── CharacterType.java
                    └── CharacterManager.java
                    
## Implementasi Sprint #2

### 1. Character.equals()

Method equals() digunakan untuk membandingkan dua objek Character berdasarkan nama karakter.

Dengan implementasi ini, dua objek dengan nama yang sama dianggap memiliki identitas karakter yang sama meskipun merupakan objek yang berbeda.

Method hashCode() juga disesuaikan dengan atribut nama agar konsisten dengan equals().

### 2. CharacterManager

Class CharacterManager digunakan untuk mengelola kumpulan objek Character menggunakan ArrayList.

Fitur yang diimplementasikan:

- addCharacter(): menambahkan karakter ke dalam daftar dan menolak nama duplikat.
- findByName(): mencari karakter berdasarkan nama.
- removeCharacter(): menghapus karakter berdasarkan nama.
- getTotalCharacters(): menghitung jumlah karakter.
- getAllCharacters(): mengembalikan salinan daftar karakter.

### 3. Analytics

Fitur analytics digunakan untuk mendapatkan informasi dari kumpulan karakter.

- getAverageLevel(): menghitung rata-rata level seluruh karakter.
- findByType(): mencari seluruh karakter berdasarkan jenis karakter.
- Penanganan daftar kosong: getAverageLevel() mengembalikan nilai 0 jika tidak ada karakter.

### 4. Custom Feature — findStrongest()

Custom feature yang dibuat adalah method findStrongest().

Method ini digunakan untuk mencari karakter dengan attackPower tertinggi dari seluruh karakter yang tersimpan di CharacterManager.

Apabila daftar karakter kosong, method akan mengembalikan null.

Fitur ini membantu pengguna mengetahui karakter dengan kekuatan serangan tertinggi tanpa membandingkan data secara manual.

### 5. Encapsulation dan Defensive Copy

Atribut characterList menggunakan access modifier private sehingga daftar karakter tidak dapat diakses langsung dari luar class CharacterManager.

Method getAllCharacters() menggunakan:

```java
return new ArrayList<>(characterList);
```

Dengan demikian, method mengembalikan salinan daftar, bukan ArrayList asli.

Jika daftar hasil salinan diubah atau dihapus menggunakan clear(), struktur daftar asli tetap aman.

Salinan ini merupakan shallow copy. Artinya, objek Character di dalam daftar salinan masih merujuk pada objek yang sama dengan daftar asli.

### 6. Javadoc

Javadoc ditambahkan pada class dan method utama CharacterManager.

Dokumentasi tersebut menjelaskan fungsi class, tujuan method, parameter yang diterima, dan nilai yang dikembalikan.

Javadoc membantu programmer memahami kode dan mempermudah pemeliharaan program.

### 7. Static Variable

Aplikasi menggunakan static variable totalCharacterCreated untuk menghitung jumlah objek Character yang telah dibuat.

Karena bersifat static, variabel ini dimiliki bersama oleh seluruh objek dalam class Character, bukan disimpan secara terpisah pada setiap objek.

### 8. Object Reference dan Copy Constructor

Pengujian object reference dilakukan menggunakan dua variabel yang menunjuk ke objek yang sama.

Ketika level objek diubah melalui variabel b, perubahan tersebut juga terlihat melalui variabel a karena keduanya merujuk pada objek yang sama.

Copy constructor digunakan untuk membuat objek Character baru yang independen sehingga perubahan pada objek salinan tidak mengubah objek asli.

## Hasil Pengujian

Pengujian dilakukan melalui Main.java.

| Fitur yang Diuji | Hasil |
|---|---|
| Membuat objek Character | Berhasil |
| equals() berdasarkan nama | Berhasil |
| Menolak nama duplikat | Berhasil |
| addCharacter() | Berhasil |
| findByName() | Berhasil |
| removeCharacter() | Berhasil |
| getTotalCharacters() | Berhasil |
| getAllCharacters() | Berhasil |
| getAverageLevel() | Berhasil |
| findByType() | Berhasil |
| findStrongest() | Berhasil |
| Defensive copy | Berhasil |
| Javadoc | Ditambahkan |
| Static variable | Berhasil |
| Object reference | Berhasil |
| Copy constructor | Berhasil |
| Pengujian daftar kosong | Berhasil |

### Contoh Hasil Pengujian Program

Berdasarkan hasil eksekusi program:

- Total karakter sebelum penghapusan: 4.
- Rata-rata level karakter: 2.75.
- Karakter dengan tipe MAGE: Merlin dan Raven.
- Karakter dengan attackPower tertinggi: Merlin.
- Penambahan karakter bernama Arjuna untuk kedua kalinya ditolak.
- Setelah daftar salinan dihapus menggunakan clear(), jumlah karakter pada daftar asli tetap 4.
- Rata-rata level pada daftar kosong menghasilkan 0.0.
- Variabel a dan b menunjukkan bahwa keduanya menunjuk objek yang sama.
- Copy constructor menghasilkan objek independen.

## Cara Menjalankan Program

Pastikan Java JDK sudah terpasang.

### 1. Masuk ke folder project

```powershell
cd D:\CharacterManager1
```

### 2. Compile program

```powershell
javac -d D:\JavaTemp src\com\unpri\charactermanager\model\CharacterType.java src\com\unpri\charactermanager\model\Character.java src\com\unpri\charactermanager\model\CharacterManager.java src\Main.java
```

### 3. Jalankan program

```powershell
java -cp D:\JavaTemp Main
```

## Screenshot Hasil Program

Berikut merupakan dokumentasi hasil pengujian aplikasi Character Manager Sprint #2.

![Screenshot Output Character Manager](output-tp5.png)

## Identitas Mahasiswa

- Nama: Tisa Kiranta Br Tarigan
- NIM: 253303621277
- Program Studi: Sistem Informasi
- Mata Kuliah: Java Visual SIH-6406
- Universitas: Universitas Prima Indonesia

## Dokumentasi Tugas

**TP5 — Character Manager Sprint #2**
**Dokumentasi Google Docs TP5:**

[Klik di sini untuk membuka dokumentasi TP5 Sprint #2](https://docs.google.com/document/d/1d1Vn8ArelyxVKwGujmrTHSKaJhGMk7xp4i-FObSx1ro/edit?usp=sharing)

**Character Manager — Sprint #2**

Java Visual SIH-6406 | Universitas Prima Indonesia
