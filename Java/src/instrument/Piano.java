public class Piano implements Instrument,KeyboardInstrument {
    @Override
    public void play() {
        System.out.println("Playing the piano...");
    }

    @Override
    public void press() {
       System.out.println("They has been pressed.");
    }

    @Override
    public void tune() {
        throw new UnsupportedOperationException("Unimplemented method 'tune'");
    }

    
}
