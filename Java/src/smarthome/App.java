package smarthome;

public class App {
    public static void main(String[] args) {
        System.out.println("=== Akıllı Ev Sistemine Hoş Geldiniz ===\n");

        // 1. Yöneticiyi çağırıyoruz
        SmartHomeManager manager = new SmartHomeManager();

        // 2. Cihazlarımızı oluşturuyoruz
        SmartLight salonLambasi = new SmartLight("Salon Lambası");
        SmartThermostat yatakOdasiKlimasi = new SmartThermostat("Yatak Odası Kliması");

        // 3. Cihazları akıllı eve bağlıyoruz
        manager.addDevice(salonLambasi);
        manager.addDevice(yatakOdasiKlimasi);

        // 4. Günlük simülasyon başlıyor kanka
        System.out.println("\n--- Cihazlar Çalıştırılıyor ---");
        salonLambasi.turnOn();
        salonLambasi.setBrightness(85);

        yatakOdasiKlimasi.turnOn();
        yatakOdasiKlimasi.setTemperature(24.5);

        // Durumu kontrol edelim
        manager.printReport();

        // Evden çıkış yapalım
        manager.turnOffAllDevices();
        
        // Son durum raporu
        manager.printReport();
    }
}