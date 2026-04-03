package edu.university.staff;

public class Pegawai {
    // Menggunakan protected agar bisa diakses langsung oleh class anaknya (Dosen & Staf)
    // Atau bisa juga private dengan bantuan Getter/Setter
    private String nama;
    private double gajiPokok;

    // Constructor
    public Pegawai(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    // Method hitungGaji default
    public double hitungGaji() {
        return this.gajiPokok;
    }

    // Getter untuk mengambil data nama dan gaji
    public String getNama() {
        return nama;
    }

    public double getGajiPokok() {
        return gajiPokok;
    }
}