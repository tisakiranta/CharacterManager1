# Character Manager — TP3 (Java Visual SIH-6406)

## Deskripsi

Character Manager merupakan aplikasi sederhana berbasis Java yang dikembangkan untuk memenuhi tugas TP3 mata kuliah Java Visual SIH-6406.

Project ini menerapkan konsep Object-Oriented Programming (OOP), khususnya Encapsulation, Constructor Overloading, dan Enum. Program dapat membuat objek karakter, menampilkan informasi karakter, menaikkan level, mengatur mana dengan validasi, serta memeriksa status kehidupan karakter menggunakan method `isAlive()`.

## Struktur Folder Project

```text
CharacterManager1/
├── .gitignore
├── README.md
├── output.png
└── src/
    ├── Main.java
    └── com/
        └── unpri/
            └── charactermanager/
                └── model/
                    ├── Character.java
                    └── CharacterType.java
```

## Fitur Program

1. **Constructor Overloading**  
   Menggunakan dua constructor untuk membuat karakter. Constructor pertama menerima nama dan tipe karakter, sedangkan constructor kedua menerima nama, tipe karakter, level, dan HP.

2. **Enum CharacterType**  
   Menentukan empat jenis karakter, yaitu `WARRIOR`, `MAGE`, `ARCHER`, dan `HEALER`.

3. **Encapsulation**  
   Menggunakan atribut `private` serta getter dan setter untuk mengakses dan mengubah data karakter.

4. **Level Up**  
   Method `levelUp()` menaikkan level karakter sebanyak satu tingkat dan menambahkan HP sebanyak 10 poin.

5. **Pengaturan Mana**  
   Method `getMana()` digunakan untuk mengambil nilai mana, sedangkan `setMana()` digunakan untuk mengubah nilai mana. Program menolak nilai mana negatif dengan `IllegalArgumentException`.

6. **Pemeriksaan Status Kehidupan**  
   Method `isAlive()` mengembalikan `true` apabila HP lebih dari 0 dan `false` apabila HP bernilai 0 atau kurang.

7. **toString()**  
   Menampilkan informasi karakter berupa nama, tipe, level, HP, dan mana.

## Demonstrasi Program

Pada file `Main.java`, program membuat dan menampilkan tiga objek karakter utama:

| Nama | Jenis Karakter | Level | HP |
|---|---|---:|---:|
| Arjuna | WARRIOR | 1 | 100 |
| Merlin | MAGE | 5 | 80 |
| Athena | ARCHER | 3 | 90 |

Keempat jenis karakter pada enum merupakan pilihan tipe karakter yang tersedia. Namun, pada demonstrasi tiga karakter utama hanya digunakan WARRIOR, MAGE, dan ARCHER.

Selain itu, program membuat satu karakter tambahan bernama Raven untuk menguji fitur mana dan `isAlive()`.

### Pengujian Program

Program menjalankan beberapa pengujian berikut:

- Menampilkan informasi tiga karakter utama.
- Menaikkan level Arjuna dari level 1 menjadi level 2.
- Menambahkan HP Arjuna dari 100 menjadi 110.
- Membuat karakter baru bernama Raven dengan tipe MAGE.
- Mengubah mana Raven menjadi 200.
- Memeriksa status kehidupan Raven dengan hasil `true`.
- Menguji validasi mana menggunakan nilai negatif dan menampilkan pesan kesalahan `Mana tidak boleh negatif!`.

## Screenshot Output Program

Berikut merupakan hasil eksekusi program Character Manager melalui terminal Visual Studio Code.

![Screenshot Output Character Manager]!(output.png)

## Cara Menjalankan Program

Pastikan Java Development Kit (JDK) sudah terpasang.

Buka terminal pada folder utama project, kemudian jalankan perintah berikut.

**1. Compile program**

```powershell
javac -d D:\JavaTemp src\com\unpri\charactermanager\model\CharacterType.java src\com\unpri\charactermanager\model\Character.java src\Main.java
```

**2. Jalankan program**

```powershell
java -cp D:\JavaTemp Main
```

## Identitas Mahasiswa

- **Nama Lengkap:** Tisa Kiranta Br Tarigan
- **NIM:** 253303621277
- **Mata Kuliah:** Java Visual SIH-6406
- **Tugas:** TP3 – Character Manager Sprint #1

## Google Docs Analisis Desain

Dokumen analisis dan desain TP3 dapat diakses melalui tautan berikut:

[Google Docs – Analisis Desain TP3](https://docs.google.com/document/d/1H1kSqVmylhUJ7km8Ja1zqyYtVCurgs787BVLEGl63nM/edit?usp=sharing)