package edu.university.staff;

public class MainApp {
    public static void main(String[] args) {

        // 1. Membuat objek Dosen dan Staf Administrasi
        // Perhatikan: Kita tidak perlu 'import' karena berada di package yang sama
        Dosen dosen1 = new Dosen("Pak Budi", 4000000, 12);
        StafAdministrasi staf1 = new StafAdministrasi("Mbak Siti", 3000000, 10);

        // 2. Memasukkan ke dalam array bertipe Pegawai
        Pegawai[] daftarPegawai = new Pegawai[2];
        daftarPegawai[0] = dosen1;
        daftarPegawai[1] = staf1;

        // 3. Menampilkan data dengan perulangan
        System.out.println("=== Daftar Gaji Pegawai USU ===");
        for (Pegawai p : daftarPegawai) {
            System.out.println("Nama       : " + p.getNama());
            System.out.println("Gaji Pokok : Rp " + p.getGajiPokok());
            // Di sini Polymorphism bekerja: p.hitungGaji() akan memanggil rumus yang sesuai
            System.out.println("Total Gaji : Rp " + p.hitungGaji());
            System.out.println("----------------------------------");
        }
    }
}