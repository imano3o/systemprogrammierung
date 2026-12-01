package uebung3.teilaufgabe3;

import java.util.concurrent.Semaphore;

public class ThreadXABY extends Thread {
    private int zahl1;
    private int zahl2;
    private int zahl3;
    private Semaphore s;
    private int ergebnis;

    // Teilaufgabe 4: Thread heisst wie die berechnete Variable
    public ThreadXABY(String name, int zahl1, int zahl2, int zahl3, Semaphore s) {
        super(name);
        this.zahl1 = zahl1;
        this.zahl2 = zahl2;
        this.zahl3 = zahl3;
        this.s = s;
    }

    @Override
    public void run() {
        System.out.println(getName() + " startet");
        ergebnis = zahl1 * zahl2 * zahl3;
        try {
            Thread.sleep(1000); // Teilaufgabe 4: lange Rechenzeit
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(getName() + " = " + ergebnis);
        s.release();
    }

    public int getErgebnis() {
        return ergebnis;
    }
}
