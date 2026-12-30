package uebung4;

public class ArtikelausgangThread extends Thread {
    private final Monitor monitor;
    private final Datenbank datenbank;
    private final int artikelNr;
    private final int menge;

    public ArtikelausgangThread(Monitor monitor, Datenbank datenbank, int artikelNr, int menge) {
        this.monitor = monitor;
        this.datenbank = datenbank;
        this.artikelNr = artikelNr;
        this.menge = menge;
    }

    @Override
    public void run() {
        monitor.ausgangAnfang();
        try {
            sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Ausgang: Artikel A" + (artikelNr + 1) + ", Menge " + menge);
        datenbank.reduziereBestand(artikelNr, menge);
        monitor.ausgangEnde();
    }
}
