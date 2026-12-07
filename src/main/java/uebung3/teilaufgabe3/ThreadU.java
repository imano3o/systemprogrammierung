package uebung3.teilaufgabe3;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class ThreadU extends Thread {
    private static final Random random = new Random();
    private ThreadAYZ y;
    private ThreadAYZ z;
    private Semaphore warten;
    private int ergebnis;

    public ThreadU(String name, ThreadAYZ y, ThreadAYZ z, Semaphore warten) {
        super(name);
        this.y = y;
        this.z = z;
        this.warten = warten;
    }

    @Override
    public void run() {
        try {
            warten.acquire(2); // wartet auf y und z
            System.out.println(getName() + " startet");
            ergebnis = y.getErgebnis() * z.getErgebnis();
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
