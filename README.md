Berikut contoh file **`README.md`** untuk program operasi **pengurangan** dalam Java 👇

---

# ➖ Program Java – Operasi Pengurangan

## 📋 Deskripsi

Program ini dibuat untuk melakukan **operasi pengurangan dua bilangan** yang dimasukkan oleh pengguna.
Pengguna diminta untuk mengetikkan dua angka, kemudian program akan menghitung selisihnya dan menampilkan hasilnya ke layar.

Program ini menggunakan **kelas `Scanner`** untuk menerima input dari keyboard.

---

## 💻 Kode Program

```java
import java.util.Scanner;

public class Pengurangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Operasi Pengurangan ===");
        
        // Meminta input dari pengguna
        System.out.print("Masukkan bilangan pertama: ");
        double angka1 = input.nextDouble();

        System.out.print("Masukkan bilangan kedua: ");
        double angka2 = input.nextDouble();

        // Operasi pengurangan
        double hasil = angka1 - angka2;

        // Menampilkan hasil
        System.out.println("Hasil pengurangan: " + hasil);

        input.close();
    }
}
```

---

## 🧩 Penjelasan Kode

| Baris Kode                                           | Penjelasan                                                       |
| ---------------------------------------------------- | ---------------------------------------------------------------- |
| `import java.util.Scanner;`                          | Mengimpor kelas `Scanner` agar bisa membaca input dari pengguna. |
| `Scanner input = new Scanner(System.in);`            | Membuat objek `input` untuk menerima data dari keyboard.         |
| `double angka1 = input.nextDouble();`                | Menyimpan bilangan pertama yang dimasukkan pengguna.             |
| `double angka2 = input.nextDouble();`                | Menyimpan bilangan kedua.                                        |
| `double hasil = angka1 - angka2;`                    | Melakukan operasi pengurangan.                                   |
| `System.out.println("Hasil pengurangan: " + hasil);` | Menampilkan hasil ke layar.                                      |

---

## 🚀 Cara Menjalankan Program

### 1. Simpan file

Simpan kode dengan nama **`Pengurangan.java`**

### 2. Kompilasi program

Buka terminal atau command prompt, lalu ketik:

```bash
javac Pengurangan.java
```

Perintah ini akan mengubah file Java menjadi bytecode (`Pengurangan.class`).

### 3. Jalankan program

Ketik perintah berikut:

```bash
java Pengurangan
```

---

## 🖥️ Contoh Output

```
=== Program Operasi Pengurangan ===
Masukkan bilangan pertama: 15
Masukkan bilangan kedua: 8
Hasil pengurangan: 7.0
```

---

## 📚 Tujuan Pembelajaran

* Memahami cara membaca input dari pengguna menggunakan `Scanner`.
* Mempelajari penggunaan tipe data numerik (`double`).
* Memahami operasi aritmetika dasar (pengurangan) di Java.
* Mengenal struktur program dasar Java.

---

Apakah kamu ingin saya lanjutkan README ini dengan **versi tambahan** (misalnya penjumlahan, perkalian, pembagian) dalam satu proyek “Kalkulator Sederhana”?

