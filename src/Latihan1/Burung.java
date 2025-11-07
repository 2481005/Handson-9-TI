package Latihan1;

class Burung extends Hewan {
    public Burung(String nama) {
        super(nama);
    }

    @Override
    void bersuara() {
        System.out.println(nama + " berkata: Cuit Cuit!");
    }
}
