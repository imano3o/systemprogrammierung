package uebung3.teilaufgabe2;

public class Thread extends java.lang.Thread {
    private static final long START = System.currentTimeMillis();

    private int zahl1;
    private int zahl2;
    private int zahl3;
    private boolean dreiParameter;
    private int ergebnis;

    // Teilaufgabe 4: Thread heisst wie die berechnete Variable, z.B. "d" oder "xa"
    public Thread(String name, int zahl1, int zahl2, int zahl3) {
        super(name);
        this.zahl1 = zahl1;
        this.zahl2 = zahl2;
        this.zahl3 = zahl3;
        this.dreiParameter = true;
    }

    // Teilaufgabe 4: Thread heisst wie die berechnete Variable
    public Thread(String name, int zahl1, int zahl2) {
        super(name);
        this.zahl1 = zahl1;
        this.zahl2 = zahl2;
        this.dreiParameter = false;
    }

    @Override
    public void run() {
        log("startet");
        if (dreiParameter) {
            ergebnis = zahl1 * zahl2 * zahl3;
        } else {
            ergebnis = zahl1 * zahl2;
        }
        try {
            Thread.sleep(1000); // Teilaufgabe 4: lange Bearbeitungsdauer mit sleep nachbilden
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        log("fertig, Ergebnis = " + ergebnis);
    }

    public int getErgebnis() {
        return ergebnis;
    }

    public static void log(String text) {
        long t = System.currentTimeMillis() - START;
        System.out.printf("[%5d ms] %-4s %s%n", t, currentThread().getName(), text);
    }
}
