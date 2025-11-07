package Latihan1;

abstract class Hewan {
    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    // Abstract method (harus diimplementasikan di subclass)
    abstract void bersuara();

    // Method konkret (bisa langsung digunakan)
    void makan() {
        System.out.println(nama + " sedang makan");
    }

    void tidur() {
        System.out.println(nama + " sedang tidur");
    }
}
