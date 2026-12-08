package uebung3.teilaufgabe3;

import java.util.concurrent.Semaphore;

public class Main {
    public static void main(String[] args) {
        Semaphore s1 = new Semaphore(0);
        Semaphore s2 = new Semaphore(0);
        Semaphore s3 = new Semaphore(0);
        Semaphore s4 = new Semaphore(0);

        ThreadD d = new ThreadD("d", 2, 2, s1);
        ThreadAYZ a = new ThreadAYZ("a", 2, 25, 2, s3);
        ThreadAYZ y = new ThreadAYZ("y", 8, 5, 3, s4);
        ThreadAYZ z = new ThreadAYZ("z", 2, 5, s4);
        ThreadGH g = new ThreadGH("g", d, 3, s1, s2);
        ThreadGH h = new ThreadGH("h", d, 5, s1, s2);
        ThreadI i = new ThreadI("i", g, h, s2, s3);
        ThreadU u = new ThreadU("u", y, z, s4);
        ThreadV v = new ThreadV("v", a, i, s3);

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
