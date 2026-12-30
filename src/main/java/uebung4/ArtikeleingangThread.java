package uebung4;

public class ArtikeleingangThread extends Thread {
    private final Monitor monitor;
    private final Datenbank datenbank;
    private final int artikelNr;
    private final int menge;

    public ArtikeleingangThread(Monitor monitor, Datenbank datenbank, int artikelNr, int menge) {
        this.monitor = monitor;
        this.datenbank = datenbank;
        this.artikelNr = artikelNr;
        this.menge = menge;
    }

    @Override
    public void run() {
        monitor.eingangAnfang();
        try {
            sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Eingang: Artikel A" + (artikelNr + 1) + ", Menge " + menge);
        datenbank.erhoeheBestand(artikelNr, menge);
        monitor.eingangEnde();
    }
}
