package uebung3.teilaufgabe3;

import java.util.concurrent.Semaphore;

public class EinVorgaengerThread extends RechenThread {
    private final RechenThread vorgaenger;
    private final int faktor;
    private final Semaphore warten;

    // Teilaufgabe 4: Thread heisst wie die berechnete Variable
    public EinVorgaengerThread(String name, RechenThread vorgaenger, int faktor,
                               Semaphore warten, Semaphore... nachfolger) {
        super(name, nachfolger);
        this.vorgaenger = vorgaenger;
        this.faktor = faktor;
        this.warten = warten;
    }

    @Override
    public void run() {
        try {
            log("wartet auf " + vorgaenger.getName());
            warten.acquire();
        } catch (InterruptedException e) {
            e.printStackTrace();
            return;
        }
        rechnen(vorgaenger.getErgebnis(), faktor);
    }
}
