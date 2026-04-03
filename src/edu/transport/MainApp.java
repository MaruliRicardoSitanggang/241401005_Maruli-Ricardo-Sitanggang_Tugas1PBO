package edu.transport;

public class MainApp {
    public static void main(String[] args) {

        // Membuat objek Mobil dan Motor
        // Asumsi kecepatan maksimal ditulis dalam satuan km/jam
        Mobil mobil1 = new Mobil("Toyota Avanza", 150);
        Motor motor1 = new Motor("Honda Vario", 110);

        // Jarak yang ditentukan di soal
        double jarakTujuan = 120.0; // dalam km

        System.out.println("=== Program Hitung Waktu Tempuh ===");
        System.out.println("Jarak tempuh tujuan : " + jarakTujuan + " km\n");

        // Menghitung dan menampilkan hasil untuk Mobil
        System.out.println("Kendaraan 1 : " + mobil1.getNama());
        System.out.println("Waktu tempuh: " + mobil1.hitungWaktuTempuh(jarakTujuan) + " jam");
        System.out.println("-----------------------------------");

        // Menghitung dan menampilkan hasil untuk Motor
        System.out.println("Kendaraan 2 : " + motor1.getNama());
        System.out.println("Waktu tempuh: " + motor1.hitungWaktuTempuh(jarakTujuan) + " jam");
        System.out.println("-----------------------------------");
    }
}