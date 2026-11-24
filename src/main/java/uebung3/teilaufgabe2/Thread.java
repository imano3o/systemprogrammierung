package uebung3.teilaufgabe2;

public class Thread extends java.lang.Thread {
    private int zahl1;
    private int zahl2;
    private int zahl3;
    private int ergebnis;

    public Thread(int zahl1, int zahl2, int zahl3) {
        super();
        this.zahl1 = zahl1;
        this.zahl2 = zahl2;
        this.zahl3 = zahl3;
    }

    public Thread(int zahl1, int zahl2) {
        super();
        this.zahl1 = zahl1;
        this.zahl2 = zahl2;
    }

    @Override
    public void run() {
        if (zahl3 != 0) {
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
