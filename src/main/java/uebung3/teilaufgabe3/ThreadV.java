package uebung3.teilaufgabe3;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class ThreadV extends Thread {
    private static final Random random = new Random();
    private ThreadAYZ a;
    private ThreadI i;
    private Semaphore warten;
    private int ergebnis;

    public ThreadV(String name, ThreadAYZ a, ThreadI i, Semaphore warten) {
        super(name);
        this.a = a;
        this.i = i;
        this.warten = warten;
    }

    @Override
    public void run() {
        try {
            warten.acquire(2); // wartet auf a und i
            System.out.println(getName() + " startet");
            ergebnis = a.getErgebnis() * i.getErgebnis();
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(getName() + " = " + ergebnis);
    }

    public int getErgebnis() {
        return ergebnis;
    }
}
