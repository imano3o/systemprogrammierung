package uebung3.teilaufgabe3;

import java.util.concurrent.Semaphore;

// Schnittstelle 3: Vorgaenger1 * Vorgaenger2 (i = g*h, u = y*z, v = a*i).
// Beide Vorgaenger geben dasselbe Semaphor frei, deshalb acquire(2).
public class ZweiVorgaengerThread extends RechenThread {
    private final RechenThread vorgaenger1;
    private final RechenThread vorgaenger2;
    private final Semaphore warten;

    public ZweiVorgaengerThread(String name, RechenThread vorgaenger1, RechenThread vorgaenger2,
                                Semaphore warten, Semaphore... nachfolger) {
        super(name, nachfolger);
        this.vorgaenger1 = vorgaenger1;
        this.vorgaenger2 = vorgaenger2;
        this.warten = warten;
    }

    @Override
    public void run() {
        try {
            log("wartet auf " + vorgaenger1.getName() + " und " + vorgaenger2.getName());
            warten.acquire(2);    // P-Operation: beide Vorgaenger fertig?
        } catch (InterruptedException e) {
            e.printStackTrace();
            return;
        }
        rechnen(vorgaenger1.getErgebnis(), vorgaenger2.getErgebnis());
    }
}
