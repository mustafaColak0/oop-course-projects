// 1. Önce interface'leri (arayüzleri) tanımlıyoruz ki Java ne olduklarını bilsin
interface Instrument {
    void play();
    void tune();
}

interface ElectronicInstrument {
    void setChord();
}

// 2. Şimdi Guitar sınıfımız bu interface'leri uygulayabilir
public class Guitar implements Instrument, ElectronicInstrument {
    
    @Override
    public void play() {
        System.out.println("Playing the guitar...");
    }

    @Override
    public void setChord() {
        System.out.println("The guitar has been tuned.");
    }

    @Override
    public void tune() {
       System.out.println("Guitar is being tuned.");
    }
}