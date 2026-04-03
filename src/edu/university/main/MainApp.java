package edu.university.main;

// Import class Mahasiswa dari package model
import edu.university.model.Mahasiswa;

public class MainApp {
    public static void main(String[] args) {

        // 4.1 Pembuatan minimal 3 objek Mahasiswa
        // Menggunakan constructor dengan parameter lengkap
        Mahasiswa mhs1 = new Mahasiswa("2023001", "Andi", 3.85);
        Mahasiswa mhs2 = new Mahasiswa("2023002", "Budi", 3.20);
        Mahasiswa mhs3 = new Mahasiswa("2023003", "Citra", 2.75);

        // Objek ke-4 menggunakan constructor tanpa parameter dan setter (opsional, untuk contoh)
        Mahasiswa mhs4 = new Mahasiswa();
        mhs4.setNim("2023004");
        mhs4.setNama("Dewi");
        mhs4.setIpk(2.10);

        // 4.2 Penyimpanan objek tersebut dalam array
        Mahasiswa[] daftarMahasiswa = {mhs1, mhs2, mhs3, mhs4};

        // 4.3 Penampilan data mahasiswa beserta kategori IPK
        System.out.println("=== Data Mahasiswa Universitas ===");
        for (int i = 0; i < daftarMahasiswa.length; i++) {
            System.out.println("Mahasiswa ke-" + (i + 1));
            System.out.println("NIM          : " + daftarMahasiswa[i].getNim());
            System.out.println("Nama         : " + daftarMahasiswa[i].getNama());
            System.out.println("IPK          : " + daftarMahasiswa[i].getIpk());
            System.out.println("Kategori IPK : " + daftarMahasiswa[i].getKategoriIPK());
            System.out.println("----------------------------------");
        }
    }
}