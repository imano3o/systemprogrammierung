package uebung4;

public class AnfragenThread extends Thread {
    private final Monitor monitor;
    private final Datenbank datenbank;
    private final int artikelNr;

    public AnfragenThread(Monitor monitor, Datenbank datenbank, int artikelNr) {
        this.monitor = monitor;
        this.datenbank = datenbank;
        this.artikelNr = artikelNr;
    }

    @Override
    public void run() {
        monitor.anfrageAnfang();
        try {
            sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        int bestand = datenbank.anfrageArtikel(artikelNr);
        System.out.println("Anfrage: Artikel A" + (artikelNr + 1) + " hat Bestand " + bestand);
        monitor.anfrageEnde();
    }
}
