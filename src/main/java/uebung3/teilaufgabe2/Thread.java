package uebung3.teilaufgabe2;

public class Thread extends java.lang.Thread {
    private int zahl1;
    private int zahl2;
    private int zahl3;
    private boolean dreiParameter;
    private int ergebnis;

    // name = berechnete Variable (Aufgabe 4), z.B. "d" oder "xa"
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
        if (dreiParameter) {
            ergebnis = zahl1 * zahl2 * zahl3;
        } else {
            ergebnis = zahl1 * zahl2;
        }
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public int getErgebnis() {
        return ergebnis;
    }
}
