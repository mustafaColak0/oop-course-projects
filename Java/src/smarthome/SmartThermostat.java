package smarthome;

public class SmartThermostat extends SmartDevice {
    private double temperature;

    public SmartThermostat(String name) {
        super(name);
        this.temperature = 22.0; // Varsayılan oda sıcaklığı
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
        System.out.println(getName() + " sıcaklığı " + temperature + "°C olarak ayarlandı.");
    }

    @Override
    public void showStatus() {
        String durum = isOn() ? "Çalışıyor (Sıcaklık: " + temperature + "°C)" : "Kapalı";
        System.out.println("[Termostat] " + getName() + " -> Durum: " + durum);
    }
}