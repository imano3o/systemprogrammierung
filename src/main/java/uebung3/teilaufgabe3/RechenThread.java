package uebung3.teilaufgabe3;

import java.util.concurrent.Semaphore;

// Gemeinsame Oberklasse der drei Threadklassen (kein eigener Thread im DAG).
// Enthaelt das Ergebnis, die simulierte Rechenzeit und das Freigeben der Nachfolger.
public abstract class RechenThread extends Thread {
    public static final long DAUER_MS = 1000;          // simulierte Rechenzeit (Aufgabe 4)
    private static final long START = System.currentTimeMillis();

    private final Semaphore[] nachfolger;   // ein Semaphor je Nachfolger-Thread
    private int ergebnis;

    protected RechenThread(String name, Semaphore[] nachfolger) {
        super(name);
        this.nachfolger = nachfolger;
    }

    // wird von den Unterklassen nach dem Warten aufgerufen
    protected void rechnen(int... faktoren) {
        log("startet Berechnung");
        int produkt = 1;
        for (int f : faktoren) {
            produkt *= f;
        }
        try {
            sleep(DAUER_MS); // lange Bearbeitungsdauer nachbilden
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        ergebnis = produkt;
        log("fertig, Ergebnis = " + ergebnis);
        for (Semaphore s : nachfolger) {
            s.release();          // Nachfolger duerfen jetzt rechnen
        }
    }

    // nur fuer Nachfolger-Threads und fuer die Division nach join im Hauptprogramm
    public int getErgebnis() {
        return ergebnis;
    }

    public static void log(String text) {
        long t = System.currentTimeMillis() - START;
        System.out.printf("[%5d ms] %-4s %s%n", t, Thread.currentThread().getName(), text);
    }
}
