package uebung3.teilaufgabe3;

import java.util.concurrent.Semaphore;

// Schnittstelle 1: nur Konstanten, kein Vorgaenger (d, xa, by, z).
// Mit 2 oder 3 Parametern instanzierbar.
public class StartThread extends RechenThread {
    private final int[] faktoren;

    public StartThread(String name, int p1, int p2, Semaphore... nachfolger) {
        super(name, nachfolger);
        faktoren = new int[]{p1, p2};
    }

    public StartThread(String name, int p1, int p2, int p3, Semaphore... nachfolger) {
        super(name, nachfolger);
        faktoren = new int[]{p1, p2, p3};
    }

    @Override
    public void run() {
        rechnen(faktoren);
    }
}
