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

        System.out.print("Masukkan bilangan ketiga: ");
        double angka3 = input.nextDouble();

        // Operasi pengurangan
        double hasil = angka1 - angka2 - angka3;

        // Menampilkan hasil
        System.out.println("Hasil pengurangan: " + hasil);

        input.close();
    }
}
