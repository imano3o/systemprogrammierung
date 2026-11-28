package uebung3.teilaufgabe3;

import java.util.concurrent.Semaphore;

public abstract class RechenThread extends Thread {
    public static final long DAUER_MS = 1000;          // Teilaufgabe 4: simulierte Rechenzeit
    private static final long START = System.currentTimeMillis();

    private final Semaphore[] nachfolger;
    private int ergebnis;

    // Teilaufgabe 4: Thread heisst wie die berechnete Variable
    protected RechenThread(String name, Semaphore[] nachfolger) {
        super(name);
        this.nachfolger = nachfolger;
    }

    protected void rechnen(int... faktoren) {
        log("startet Berechnung");
        int produkt = 1;
        for (int f : faktoren) {
            produkt *= f;
        }
        try {
            sleep(DAUER_MS); // Teilaufgabe 4: lange Bearbeitungsdauer mit sleep nachbilden
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        ergebnis = produkt;
        log("fertig, Ergebnis = " + ergebnis);
        for (Semaphore s : nachfolger) {
            s.release();
        }
    }

    public int getErgebnis() {
        return ergebnis;
    }

    public static void log(String text) {
        long t = System.currentTimeMillis() - START;
        System.out.printf("[%5d ms] %-4s %s%n", t, Thread.currentThread().getName(), text);
    }
}
