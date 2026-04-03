package edu.transport;

public class Mobil extends Kendaraan {

    // Constructor memanggil induknya (super)
    public Mobil(String nama, double kecepatanMaks) {
        super(nama, kecepatanMaks);
    }

    // Wajib meng-override abstract method dari Kendaraan
    @Override
    public double hitungWaktuTempuh(double jarak) {
        // Kecepatan efektif mobil = 80% dari kecepatan maksimal
        double kecepatanEfektif = this.kecepatanMaks * 0.80;

        // Rumus: waktu = jarak / kecepatan
        return jarak / kecepatanEfektif;
    }
}