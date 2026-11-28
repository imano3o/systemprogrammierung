package uebung3.teilaufgabe3;

import java.util.concurrent.Semaphore;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        long start = System.currentTimeMillis();

        Semaphore sG = new Semaphore(0);
        Semaphore sH = new Semaphore(0);
        Semaphore sI = new Semaphore(0);
        Semaphore sU = new Semaphore(0);
        Semaphore sV = new Semaphore(0);

        // Teilaufgabe 4: Thread heisst wie die berechnete Variable (erster Parameter)
        RechenThread d  = new StartThread("d", 2, 2, sG, sH);
        RechenThread xa = new StartThread("xa", 2, 25, 2, sV);
        RechenThread by = new StartThread("by", 8, 5, 3, sU);
        RechenThread z  = new StartThread("z", 2, 5, sU);
        RechenThread g  = new EinVorgaengerThread("g", d, 3, sG, sI);
        RechenThread h  = new EinVorgaengerThread("h", d, 5, sH, sI);
        RechenThread i  = new ZweiVorgaengerThread("i", g, h, sI, sV);
        RechenThread u  = new ZweiVorgaengerThread("u", by, z, sU);
        RechenThread v  = new ZweiVorgaengerThread("v", xa, i, sV);

        RechenThread[] alle = {v, u, i, h, g, z, by, xa, d};
        for (RechenThread t : alle) {
            t.start();
        }

        u.join();
        v.join();
        int c = v.getErgebnis() / u.getErgebnis();
        RechenThread.log("c = v/u = " + v.getErgebnis() + "/" + u.getErgebnis() + " = " + c);
        System.out.println("Gesamtdauer: " + (System.currentTimeMillis() - start) + " ms"
                + " (sequentiell waeren es 9 x " + RechenThread.DAUER_MS + " ms)");
    }
}
