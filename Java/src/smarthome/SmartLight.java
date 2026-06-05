package smarthome;

public class SmartLight extends SmartDevice {
    private int brightness; // Parlaklık seviyesi %0 - %100

    public SmartLight(String name) {
        super(name);
        this.brightness = 50; // Varsayılan parlaklık
    }

    public void setBrightness(int brightness) {
        this.brightness = brightness;
        System.out.println(getName() + " parlaklığı %" + brightness + " olarak ayarlandı.");
    }

    @Override
    public void showStatus() {
        String durum = isOn() ? "Açık (Parlaklık: %" + brightness + ")" : "Kapalı";
        System.out.println("[Lamba] " + getName() + " -> Durum: " + durum);
    }
}