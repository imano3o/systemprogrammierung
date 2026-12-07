package uebung3.teilaufgabe3;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class ThreadAYZ extends Thread {
    private static final Random random = new Random();
    private int zahl1;
    private int zahl2;
    private int zahl3;
    private boolean dreiParameter;
    private Semaphore fertig;
    private int ergebnis;

    public ThreadAYZ(String name, int zahl1, int zahl2, int zahl3, Semaphore fertig) {
        super(name);
        this.zahl1 = zahl1;
        this.zahl2 = zahl2;
        this.zahl3 = zahl3;
        this.dreiParameter = true;
        this.fertig = fertig;
    }

    public ThreadAYZ(String name, int zahl1, int zahl2, Semaphore fertig) {
        super(name);
        this.zahl1 = zahl1;
        this.zahl2 = zahl2;
        this.dreiParameter = false;
        this.fertig = fertig;
    }

    @Override
    public void run() {
        System.out.println(getName() + " startet");
        if (dreiParameter) {
            ergebnis = zahl1 * zahl2 * zahl3;
        } else {
            ergebnis = zahl1 * zahl2;
        }
        try {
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
