package uebung3.teilaufgabe3;

import java.util.concurrent.Semaphore;

public class Main {
    public static void main(String[] args) {
        long start = System.currentTimeMillis();

        Semaphore sG = new Semaphore(0);
        Semaphore sH = new Semaphore(0);
        Semaphore sI = new Semaphore(0);
        Semaphore sU = new Semaphore(0);
        Semaphore sV = new Semaphore(0);

        // Teilaufgabe 4: Threads heissen wie die berechnete Variable
        ThreadDZ d = new ThreadDZ("d", 2, 2, sG, sH);
        ThreadXABY xa = new ThreadXABY("xa", 2, 25, 2, sV);
        ThreadXABY by = new ThreadXABY("by", 8, 5, 3, sU);
        ThreadDZ z = new ThreadDZ("z", 2, 5, sU, null);
        ThreadGH g = new ThreadGH("g", d, 3, sG, sI);
        ThreadGH h = new ThreadGH("h", d, 5, sH, sI);
        ThreadI i = new ThreadI("i", g, h, sI, sV);
        ThreadU u = new ThreadU("u", by, z, sU);
        ThreadV v = new ThreadV("v", xa, i, sV);

        d.start();
        xa.start();
        by.start();
        z.start();
        g.start();
        h.start();
        i.start();
        u.start();
        v.start();

        try {
            u.join();
            v.join();
        } catch (InterruptedException e) {
            System.out.println("Thread u oder v unterbrochen");
        }

        int c = v.getErgebnis() / u.getErgebnis();
        System.out.println("Das Ergebnis von c ist: " + c);
        System.out.println("Dauer: " + (System.currentTimeMillis() - start) + " ms");
    }
}
