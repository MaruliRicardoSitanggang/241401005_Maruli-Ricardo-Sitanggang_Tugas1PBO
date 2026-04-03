package edu.university.staff;

public class StafAdministrasi extends Pegawai {
    private int jamLembur;

    // Constructor
    public StafAdministrasi(String nama, double gajiPokok, int jamLembur) {
        super(nama, gajiPokok);
        this.jamLembur = jamLembur;
    }

    // Override method hitungGaji
    @Override
    public double hitungGaji() {
        // Gaji pokok + (Jam Lembur * 50.000)
        return super.hitungGaji() + (this.jamLembur * 50000);
    }
}