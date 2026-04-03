package edu.transport;

public class Motor extends Kendaraan {

    // Constructor
    public Motor(String nama, double kecepatanMaks) {
        super(nama, kecepatanMaks);
    }

    // Wajib meng-override abstract method dari Kendaraan
    @Override
    public double hitungWaktuTempuh(double jarak) {
        // Kecepatan efektif motor = 90% dari kecepatan maksimal
        double kecepatanEfektif = this.kecepatanMaks * 0.90;

        return jarak / kecepatanEfektif;
    }
}