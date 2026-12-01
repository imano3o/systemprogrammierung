package uebung3.teilaufgabe3;

import java.util.concurrent.Semaphore;

public class ThreadDZ extends Thread {
    private int zahl1;
    private int zahl2;
    private Semaphore s1;
    private Semaphore s2;
    private int ergebnis;

    // Teilaufgabe 4: Thread heisst wie die berechnete Variable
    public ThreadDZ(String name, int zahl1, int zahl2, Semaphore s1, Semaphore s2) {
        super(name);
        this.zahl1 = zahl1;
        this.zahl2 = zahl2;
        this.s1 = s1;
        this.s2 = s2;
    }

    @Override
    public void run() {
        System.out.println(getName() + " startet");
        ergebnis = zahl1 * zahl2;
        try {
            Thread.sleep(1000); // Teilaufgabe 4: lange Rechenzeit
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(getName() + " = " + ergebnis);
        s1.release();
        if (s2 != null) {
            s2.release();
        }
    }

    public int getErgebnis() {
        return ergebnis;
    }
}
