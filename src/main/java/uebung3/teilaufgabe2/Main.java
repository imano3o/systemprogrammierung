package uebung3.teilaufgabe2;

public class Main {
    public static void main(String[] args) {
        Thread d = new Thread(2,2);
        Thread a = new Thread(2,25,2);
        Thread y = new Thread(8,5,3);
        Thread z = new Thread(2,5);

        d.start();
        a.start();
        y.start();
        z.start();

        try {
            d.join();
        } catch (InterruptedException e) {
            System.out.println("Thread d unterbrochen");
        }

        Thread g = new Thread(d.getErgebnis(),3);
        Thread h = new  Thread(d.getErgebnis(),5);
        g.start();
        h.start();

        try {
            g.join();
            h.join();
        } catch (InterruptedException e) {
            System.out.println("Thread g oder h unterbrochen");
        }

        Thread i = new  Thread(g.getErgebnis(),h.getErgebnis());
        i.start();

        try {
            y.join();
            z.join();
        } catch (InterruptedException e) {
            System.out.println("Thread y oder z unterbrochen");
        }

        Thread u = new Thread(y.getErgebnis(),z.getErgebnis());
        u.start();

        try {
            a.join();
            i.join();
        } catch (InterruptedException e) {
            System.out.println("Thread a oder i unterbrochen");
        }

        Thread v = new Thread(a.getErgebnis(),i.getErgebnis());
        v.start();

        try {
            v.join();
            u.join();
        } catch (InterruptedException e) {
            System.out.println("Thread v oder u unterbrochen");
        }

        int c = v.getErgebnis()/u.getErgebnis();
        System.out.println("Das Ergebnis von c ist: " + c);

    }
}
