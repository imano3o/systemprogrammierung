package uebung3.teilaufgabe3;

import java.util.concurrent.Semaphore;

public class ThreadGH extends Thread {
    private ThreadDZ vorgaenger;
    private int zahl;
    private Semaphore warten;
    private Semaphore fertig;
    private int ergebnis;

    // Teilaufgabe 4: Thread heisst wie die berechnete Variable
    public ThreadGH(String name, ThreadDZ vorgaenger, int zahl, Semaphore warten, Semaphore fertig) {
        super(name);
        this.vorgaenger = vorgaenger;
        this.zahl = zahl;
        this.warten = warten;
        this.fertig = fertig;
    }

    @Override
    public void run() {
        try {
            warten.acquire();
            System.out.println(getName() + " startet");
            ergebnis = vorgaenger.getErgebnis() * zahl;
            Thread.sleep(1000); // Teilaufgabe 4: lange Rechenzeit
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(getName() + " = " + ergebnis);
        fertig.release();
    }

    public int getErgebnis() {
        return ergebnis;
    }
}
