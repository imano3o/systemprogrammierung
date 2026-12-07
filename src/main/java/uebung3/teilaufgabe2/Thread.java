package uebung3.teilaufgabe2;

import java.util.Random;

public class Thread extends java.lang.Thread {
    private static final Random random = new Random();

    private int zahl1;
    private int zahl2;
    private int zahl3;
    private boolean dreiParameter;
    private int ergebnis;

    public Thread(String name, int zahl1, int zahl2, int zahl3) {
        super(name);
        this.zahl1 = zahl1;
        this.zahl2 = zahl2;
        this.zahl3 = zahl3;
        this.dreiParameter = true;
    }

    public Thread(String name, int zahl1, int zahl2) {
        super(name);
        this.zahl1 = zahl1;
        this.zahl2 = zahl2;
        this.dreiParameter = false;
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
    }

    public int getErgebnis() {
        return ergebnis;
    }
}
