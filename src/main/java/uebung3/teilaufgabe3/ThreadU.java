package uebung3.teilaufgabe3;

import java.util.concurrent.Semaphore;

public class ThreadU extends Thread {
    private ThreadXABY y;
    private ThreadDZ z;
    private Semaphore warten;
    private int ergebnis;

    // Teilaufgabe 4: Thread heisst wie die berechnete Variable
    public ThreadU(String name, ThreadXABY y, ThreadDZ z, Semaphore warten) {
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
            Thread.sleep(1000); // Teilaufgabe 4: lange Rechenzeit
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(getName() + " = " + ergebnis);
    }

    public int getErgebnis() {
        return ergebnis;
    }
}
