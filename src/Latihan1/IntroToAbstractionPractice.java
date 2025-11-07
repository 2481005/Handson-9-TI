package Latihan1;

public class IntroToAbstractionPractice {
    public static void main(String[] args) {
        // Membuat objek dari setiap hewan (dengan nama)
        Kucing kucing = new Kucing("Kitty");
        Anjing anjing = new Anjing("Buddy");
        Burung burung = new Burung("Rio");

        // Memanggil method dari masing-masing objek
        System.out.println("=== Kucing ===");
        kucing.bersuara();
        kucing.makan();
        kucing.tidur();

        System.out.println("\n=== Anjing ===");
        anjing.bersuara();
        anjing.makan();
        anjing.tidur();

        System.out.println("\n=== Burung ===");
        burung.bersuara();
        burung.makan();
        burung.tidur();

        // Polimorfisme
        System.out.println("\n=== Polimorfisme ===");
        Hewan hewan;

        hewan = new Kucing("Luna");
        hewan.bersuara();

        hewan = new Anjing("Rex");
        hewan.bersuara();

        hewan = new Burung("Sky");
        hewan.bersuara();
    }
}
