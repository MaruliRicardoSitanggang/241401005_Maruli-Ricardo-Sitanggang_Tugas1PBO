package edu.smartdevice;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("=== Simulasi SmartWatch ===");

        // 1. Membuat objek SmartWatch
        SmartWatch appleWatch = new SmartWatch();
        System.out.println("Status Awal Baterai: " + appleWatch.getBatteryLevel() + "%");

        System.out.println("\n-- Proses Charging --");
        // 2. Mengisi baterai (Contoh: cas 45 menit, lalu cas lagi 80 menit)
        appleWatch.chargeBattery(45);
        System.out.println("Baterai sekarang: " + appleWatch.getBatteryLevel() + "%");

        appleWatch.chargeBattery(80); // Seharusnya mentok di 100%
        System.out.println("Baterai sekarang: " + appleWatch.getBatteryLevel() + "%");

        System.out.println("\n-- Proses Koneksi Jaringan --");
        // 3. Mencoba koneksi wifi
        appleWatch.connectWifi("Hotspot_Kampus_USU");

        System.out.println("\n=== Laporan Status Akhir ===");
        // 4. Menampilkan status baterai dan koneksi
        System.out.println("Sisa Baterai : " + appleWatch.getBatteryLevel() + "%");

        // Menggunakan ternary operator (if-else singkat) untuk mencetak status
        if (appleWatch.isConnected()) {
            System.out.println("Status WiFi  : Terhubung ke jaringan [" + appleWatch.getSsid() + "]");
        } else {
            System.out.println("Status WiFi  : Terputus");
        }
        System.out.println("===========================");
    }
}