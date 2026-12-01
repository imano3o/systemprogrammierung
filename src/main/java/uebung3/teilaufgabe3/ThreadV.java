package uebung3.teilaufgabe3;

import java.util.concurrent.Semaphore;

public class ThreadV extends Thread {
    private ThreadXABY a;
    private ThreadI i;
    private Semaphore warten;
    private int ergebnis;

    // Teilaufgabe 4: Thread heisst wie die berechnete Variable
    public ThreadV(String name, ThreadXABY a, ThreadI i, Semaphore warten) {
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
