package uebung3.teilaufgabe3;

import java.util.concurrent.Semaphore;

public class StartThread extends RechenThread {
    private final int[] faktoren;

    // Teilaufgabe 4: Thread heisst wie die berechnete Variable
    public StartThread(String name, int p1, int p2, Semaphore... nachfolger) {
        super(name, nachfolger);
        faktoren = new int[]{p1, p2};
    }

    // Teilaufgabe 4: Thread heisst wie die berechnete Variable
    public StartThread(String name, int p1, int p2, int p3, Semaphore... nachfolger) {
        super(name, nachfolger);
        faktoren = new int[]{p1, p2, p3};
    }

    @Override
    public void run() {
        rechnen(faktoren);
    }
}
