package uebung3.teilaufgabe3;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class ThreadI extends Thread {
    private static final Random random = new Random();
    private ThreadGH g;
    private ThreadGH h;
    private Semaphore warten;
    private Semaphore fertig;
    private int ergebnis;

    public ThreadI(String name, ThreadGH g, ThreadGH h, Semaphore warten, Semaphore fertig) {
        super(name);
        this.g = g;
        this.h = h;
        this.warten = warten;
        this.fertig = fertig;
    }

    @Override
    public void run() {
        try {
            warten.acquire(2); // wartet auf g und h
            System.out.println(getName() + " startet");
            ergebnis = g.getErgebnis() * h.getErgebnis();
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
