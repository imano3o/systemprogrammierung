package uebung3.teilaufgabe2;

public class Main {
    public static void main(String[] args) {
        java.lang.Thread.currentThread().setName("main");
        long start = System.currentTimeMillis();

        Thread d = new Thread("d", 2, 2);
        Thread a = new Thread("xa", 2, 25, 2);   // x = 2*25; a = x*2 zusammengefasst
        Thread y = new Thread("by", 8, 5, 3);    // b = 8*5;  y = b*3 zusammengefasst
        Thread z = new Thread("z", 2, 5);

        d.start();
        a.start();
        y.start();
        z.start();

        try {
            d.join();
        } catch (InterruptedException e) {
            System.out.println("Thread d unterbrochen");
        }

        Thread g = new Thread("g", d.getErgebnis(), 3);
        Thread h = new Thread("h", d.getErgebnis(), 5);
        g.start();
        h.start();

        // u braucht nur y und z -> vor g/h joinen, damit u so frueh wie moeglich startet
        try {
            y.join();
            z.join();
        } catch (InterruptedException e) {
            System.out.println("Thread y oder z unterbrochen");
        }

        Thread u = new Thread("u", y.getErgebnis(), z.getErgebnis());
        u.start();

        try {
            g.join();
            h.join();
        } catch (InterruptedException e) {
            System.out.println("Thread g oder h unterbrochen");
        }

        Thread i = new Thread("i", g.getErgebnis(), h.getErgebnis());
        i.start();

        try {
            a.join();
            i.join();
        } catch (InterruptedException e) {
            System.out.println("Thread a oder i unterbrochen");
        }

        Thread v = new Thread("v", a.getErgebnis(), i.getErgebnis());
        v.start();

        try {
            v.join();
            u.join();
        } catch (InterruptedException e) {
            System.out.println("Thread v oder u unterbrochen");
        }

        int c = v.getErgebnis() / u.getErgebnis();
        Thread.log("c = v/u = " + v.getErgebnis() + "/" + u.getErgebnis() + " = " + c);
        System.out.println("Gesamtdauer: " + (System.currentTimeMillis() - start) + " ms (sequentiell 9000 ms)");
    }
}
