package Latihan1;

// ===== TANPA ABSTRACTION: CARA BIASA =====
class HewanBiasa {
    String nama;

    HewanBiasa(String nama) {
        this.nama = nama;
    }

    void bersuara() {
        System.out.println(nama + " mengeluarkan suara tidak jelas...");
    }
}
