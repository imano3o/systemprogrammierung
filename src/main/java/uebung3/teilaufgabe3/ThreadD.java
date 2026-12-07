package uebung3.teilaufgabe3;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class ThreadD extends Thread {
    private static final Random random = new Random();
    private int zahl1;
    private int zahl2;
    private Semaphore fertigG;
    private Semaphore fertigH;
    private int ergebnis;

    public ThreadD(String name, int zahl1, int zahl2, Semaphore fertigG, Semaphore fertigH) {
        super(name);
        this.zahl1 = zahl1;
        this.zahl2 = zahl2;
        this.fertigG = fertigG;
        this.fertigH = fertigH;
    }

    @Override
    public void run() {
        System.out.println(getName() + " startet");
        ergebnis = zahl1 * zahl2;
        try {
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(getName() + " = " + ergebnis);
        fertigG.release();
        fertigH.release();
    }

    public int getErgebnis() {
        return ergebnis;
    }
}
