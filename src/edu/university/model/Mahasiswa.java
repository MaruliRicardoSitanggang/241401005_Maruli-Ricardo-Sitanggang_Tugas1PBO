package edu.university.model;

public class Mahasiswa {
    // Atribut dengan private access modifier (Encapsulation)
    private String nim;
    private String nama;
    private double ipk;

    // 2. Constructor tanpa parameter
    public Mahasiswa() {
    }

    // 2. Constructor dengan parameter lengkap
    public Mahasiswa(String nim, String nama, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.ipk = ipk;
    }

    // Getter dan Setter
    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    // 3. Method getKategoriIPK
    public String getKategoriIPK() {
        if (this.ipk >= 3.5) {
            return "Cumlaude";
        } else if (this.ipk >= 3.0 && this.ipk <= 3.49) {
            return "Sangat Memuaskan";
        } else if (this.ipk >= 2.5 && this.ipk <= 2.99) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }
}