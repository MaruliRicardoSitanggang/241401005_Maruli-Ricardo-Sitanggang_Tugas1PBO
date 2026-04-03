package edu.transport;

// Tambahkan kata 'abstract' pada class
public abstract class Kendaraan {
    // Menggunakan protected agar bisa diwariskan ke class anaknya
    protected String nama;
    protected double kecepatanMaks;

    // Constructor
    public Kendaraan(String nama, double kecepatanMaks) {
        this.nama = nama;
        this.kecepatanMaks = kecepatanMaks;
    }

    // Abstract method (tanpa isi/kurung kurawal, diakhiri titik koma)
    // Anak-anak class ini WAJIB membuat isi dari method ini nanti
    public abstract double hitungWaktuTempuh(double jarak);

    // Getter untuk nama
    public String getNama() {
        return nama;
    }
}