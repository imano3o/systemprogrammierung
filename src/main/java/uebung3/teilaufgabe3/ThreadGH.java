package uebung3.teilaufgabe3;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class ThreadGH extends Thread {
    private static final Random random = new Random();
    private ThreadD vorgaenger;
    private int zahl;
    private Semaphore warten;
    private Semaphore fertig;
    private int ergebnis;

    public ThreadGH(String name, ThreadD vorgaenger, int zahl, Semaphore warten, Semaphore fertig) {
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
            Thread.sleep(1000 + random.nextInt(1001));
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
