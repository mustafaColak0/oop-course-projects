package smarthome;
import java.util.ArrayList;
import java.util.List;

public class SmartHomeManager {
    private List<SmartDevice> devices;

    public SmartHomeManager() {
        devices = new ArrayList<>();
    }

    // Eve yeni cihaz ekleme metodu
    public void addDevice(SmartDevice device) {
        devices.add(device);
        System.out.println(device.getName() + " sisteme başarıyla eklendi.");
    }

    // Evden çıkarken tek tuşla tüm cihazları kapatma (Polymorphism gücü!)
    public void turnOffAllDevices() {
        System.out.println("\n--- Evden Çıkılıyor: Tüm Cihazlar Kapatılıyor ---");
        for (SmartDevice device : devices) {
            if (device.isOn()) {
                device.turnOff();
            }
        }
    }

    // Tüm cihazların anlık durum raporunu basma
    public void printReport() {
        System.out.println("\n--- AKILLI EV DURUM RAPORU ---");
        for (SmartDevice device : devices) {
            device.showStatus();
        }
        System.out.println("-------------------------------\n");
    }
}