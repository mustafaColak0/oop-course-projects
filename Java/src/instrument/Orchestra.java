// 1. Önce ortak ata yapıyı (Interface) tanımlıyoruz
interface Instrument {
    void play();
}

// 2. Gitara Instrument kuralını bağlıyoruz
class Guitar implements Instrument {
    @Override
    public void play() {
        System.out.println("Gitar çalınıyor...");
    }
}

// 3. Piyanoya Instrument kuralını bağlıyoruz
class Piano implements Instrument {
    @Override
    public void play() {
        System.out.println("Piyano çalınıyor...");
    }
}

// 4. Ve senin yazdığın o efsane Orkestra sınıfı!
public class Orchestra {
    private Instrument[] instruments = { new Guitar(), new Piano() };

    public void playAll() {
        for (Instrument instrument : instruments) {
            instrument.play();
        }
    }
}