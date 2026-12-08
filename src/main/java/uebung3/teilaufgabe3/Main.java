package uebung3.teilaufgabe3;

import java.util.concurrent.Semaphore;

public class Main {
    public static void main(String[] args) {
        Semaphore sG = new Semaphore(0);
        Semaphore sH = new Semaphore(0);
        Semaphore sI = new Semaphore(0);
        Semaphore sU = new Semaphore(0);
        Semaphore sV = new Semaphore(0);

        ThreadD d = new ThreadD("d", 2, 2, sG, sH);
        ThreadAYZ a = new ThreadAYZ("a", 2, 25, 2, sV);
        ThreadAYZ y = new ThreadAYZ("y", 8, 5, 3, sU);
        ThreadAYZ z = new ThreadAYZ("z", 2, 5, sU);
        ThreadGH g = new ThreadGH("g", d, 3, sG, sI);
        ThreadGH h = new ThreadGH("h", d, 5, sH, sI);
        ThreadI i = new ThreadI("i", g, h, sI, sV);
        ThreadU u = new ThreadU("u", y, z, sU);
        ThreadV v = new ThreadV("v", a, i, sV);

        d.start();
        a.start();
        y.start();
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
    }
}
