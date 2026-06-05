package smarthome;

public abstract class SmartDevice {
    private String name;
    private boolean isOn;

    public SmartDevice(String name) {
        this.name = name;
        this.isOn = false; // Cihazlar ilk açıldığında kapalı başlasın
    }

    // Her cihazın açılıp kapanma davranışı ortaktır kanka
    public void turnOn() {
        this.isOn = true;
        System.out.println(name + " açıldı.");
    }

    public void turnOff() {
        this.isOn = false;
        System.out.println(name + " kapatıldı.");
    }

    // Her cihazın kendine has ekstra bir çalışma (durum) mesajı olacak (Polymorphism için)
    public abstract void showStatus();

    // Getter ve Setter (Encapsulation)
    public String getName() { return name; }
    public boolean isOn() { return isOn; }
}