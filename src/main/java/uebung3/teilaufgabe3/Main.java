package uebung3.teilaufgabe3;

import java.util.concurrent.Semaphore;

// Teilaufgabe 3: maximal paralleles System mit Semaphoren.
// Alle Threads werden zu Beginn gestartet, die Semaphore sorgen fuer die Reihenfolge.
// Jeder Thread mit Vorgaengern hat ein eigenes Semaphor (Startwert 0);
// jeder Vorgaenger macht darauf ein release().
public class Main {
    public static void main(String[] args) throws InterruptedException {
        long start = System.currentTimeMillis();
        Thread.currentThread().setName("main");

        Semaphore sG = new Semaphore(0);
        Semaphore sH = new Semaphore(0);
        Semaphore sI = new Semaphore(0);
        Semaphore sU = new Semaphore(0);
        Semaphore sV = new Semaphore(0);

        RechenThread d  = new StartThread("d", 2, 2, sG, sH);
        RechenThread xa = new StartThread("xa", 2, 25, 2, sV);
        RechenThread by = new StartThread("by", 8, 5, 3, sU);
        RechenThread z  = new StartThread("z", 2, 5, sU);
        RechenThread g  = new EinVorgaengerThread("g", d, 3, sG, sI);
        RechenThread h  = new EinVorgaengerThread("h", d, 5, sH, sI);
        RechenThread i  = new ZweiVorgaengerThread("i", g, h, sI, sV);
        RechenThread u  = new ZweiVorgaengerThread("u", by, z, sU);
        RechenThread v  = new ZweiVorgaengerThread("v", xa, i, sV);

        // absichtlich in "falscher" Reihenfolge starten: die Semaphore regeln das
        RechenThread[] alle = {v, u, i, h, g, z, by, xa, d};
        for (RechenThread t : alle) {
            t.start();
        }

        // vor der Division auf das Ende der Threads warten
        u.join();
        v.join();
        int c = v.getErgebnis() / u.getErgebnis();
        RechenThread.log("c = v/u = " + v.getErgebnis() + "/" + u.getErgebnis() + " = " + c);
        System.out.println("Gesamtdauer: " + (System.currentTimeMillis() - start) + " ms"
                + " (sequentiell waeren es 9 x " + RechenThread.DAUER_MS + " ms)");
    }
}
