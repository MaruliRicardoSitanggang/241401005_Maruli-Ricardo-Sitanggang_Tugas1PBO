package edu.smartdevice;

// Menggunakan koma untuk mengimplementasikan lebih dari 1 interface
public class SmartWatch implements Rechargeable, Connectable {
    private int batteryLevel;
    private boolean connected;
    private String ssid;

    // Constructor untuk mengatur nilai awal
    public SmartWatch() {
        this.batteryLevel = 0; // Baterai awal 0%
        this.connected = false;
        this.ssid = "";
    }

    // --- Implementasi dari interface Rechargeable ---
    @Override
    public void chargeBattery(int menit) {
        // 1 menit = 1%
        this.batteryLevel += menit;

        // Cek agar maksimal 100%
        if (this.batteryLevel > 100) {
            this.batteryLevel = 100;
        }
        System.out.println("Mengecas selama " + menit + " menit...");
    }

    @Override
    public int getBatteryLevel() {
        return this.batteryLevel;
    }

    // --- Implementasi dari interface Connectable ---
    @Override
    public void connectWifi(String ssid) {
        // Cek jika SSID tidak kosong atau tidak null
        if (ssid != null && !ssid.trim().isEmpty()) {
            this.ssid = ssid;
            this.connected = true;
            System.out.println("Menghubungkan ke WiFi: " + ssid + "...");
        } else {
            this.connected = false;
            System.out.println("SSID kosong. Gagal terhubung ke WiFi.");
        }
    }

    @Override
    public boolean isConnected() {
        return this.connected;
    }

    // Tambahan: Getter untuk ssid agar bisa ditampilkan nanti
    public String getSsid() {
        return this.ssid;
    }
}