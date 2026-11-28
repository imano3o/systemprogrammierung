package uebung3.teilaufgabe3;

import java.util.concurrent.Semaphore;

// Schnittstelle 2: ein Vorgaenger-Thread * Konstante (g = d*3, h = d*5).
public class EinVorgaengerThread extends RechenThread {
    private final RechenThread vorgaenger;
    private final int faktor;
    private final Semaphore warten;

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
            warten.acquire();     // P-Operation: Vorgaenger fertig?
        } catch (InterruptedException e) {
            e.printStackTrace();
            return;
        }
        rechnen(vorgaenger.getErgebnis(), faktor);
    }
}
