package edu.university.staff;

// Menggunakan kata kunci 'extends' untuk mewarisi class Pegawai
public class Dosen extends Pegawai {
    private int jumlahSKS;

    // Constructor
    public Dosen(String nama, double gajiPokok, int jumlahSKS) {
        super(nama, gajiPokok); // Memanggil constructor class induk (Pegawai)
        this.jumlahSKS = jumlahSKS;
    }

    // Override method hitungGaji dari class induk
    @Override
    public double hitungGaji() {
        // Gaji pokok + (SKS * 150.000)
        return super.hitungGaji() + (this.jumlahSKS * 150000);
    }
}