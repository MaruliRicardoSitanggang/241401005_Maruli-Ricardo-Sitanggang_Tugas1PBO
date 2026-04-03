package edu.smartdevice;

public interface Rechargeable {
    // Method di dalam interface secara default adalah public abstract
    void chargeBattery(int menit);
    int getBatteryLevel();
}