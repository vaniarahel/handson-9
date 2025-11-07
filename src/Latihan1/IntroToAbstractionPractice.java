package Latihan1;

public class IntroToAbstractionPractice {
    public static void main(String[] args) {

        // ===== TANPA ABSTRACTION: CARA BIASA =====
        System.out.println("=== TANPA ABSTRACTION ===");

        // Latihan 1: Demonstrasi class biasa
        HewanBiasa hewan = new HewanBiasa("Hewan Umum");
        hewan.bersuara(); // Output: Hewan Umum bersuara... (Terlalu umum)

        // ===== DENGAN ABSTRACTION: MENGGUNAKAN ABSTRACT CLASS =====
        System.out.println("\n=== DENGAN ABSTRACTION ===");

        // Latihan 2: Menggunakan abstract class

        // Buat object Kucing
        Kucing kucing = new Kucing("Kitty");
        kucing.bersuara();
        kucing.makan();
        kucing.tidur();

        // Buat object Anjing
        Anjing anjing = new Anjing("Bobby");
        anjing.bersuara();
        anjing.makan();
        anjing.tidur();

        // Buat object Burung
        Burung burung = new Burung("Tweety");
        burung.bersuara();
        burung.makan();
        burung.tidur();

        // ===== DEMONSTRASI ABSTRACTION (POLIMORFISME) =====
        System.out.println("\n=== DEMONSTRASI ABSTRACTION ===");

        // Latihan 3: Polymorphic array
        Hewan[] hewanArray = new Hewan[3];
        hewanArray[0] = new Kucing("Kitty");
        hewanArray[1] = new Anjing("Bobby");
        hewanArray[2] = new Burung("Tweety");

        for (Hewan h : hewanArray) {
            h.bersuara(); // Panggilan method yang sama, hasil berbeda (Polimorfisme)
        }

        System.out.println("\n=== KEUNTUNGAN ABSTRACTION ===");
        /*
         * KEUNTUNGAN ABSTRACTION:
         * 1. Information Hiding (Menyembunyikan detail implementasi).
         * 2. Menentukan Kontrak (Memaksa subclass mengimplementasikan method abstrak).
         * 3. Memfasilitasi Polimorfisme.
         * 4. Meningkatkan Modularitas dan Keamanan.
         * 5. Kode lebih mudah dipelihara (Maintainability).
         */
    }
}