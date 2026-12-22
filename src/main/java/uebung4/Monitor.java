package uebung4;

import java.util.concurrent.Semaphore;

public class Monitor {
    Semaphore iws1 = new Semaphore(1);
    Semaphore iws2 = new Semaphore(0);

    // für jede anfang + ende methode
    Semaphore ausgang_warten = new Semaphore(0);
    Semaphore anfrage_warten = new Semaphore(0);
    Semaphore eingang_warten = new Semaphore(0);

    int ausgang_wartend = 0;
    int anfrage_wartend = 0;
    int eingang_wartend = 0;
    int ausgang_aktiv = 0;
    int anfrage_aktiv = 0;
    int eingang_aktiv = 0;

    int iws2_wartend = 0;

    private void betreteMonitor() {
        try {
            iws1.acquire();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void belegeMonitor() {
        // TODO eine Zeile aktiv ausgeben + eine mit wartend
        if (iws2_wartend > 0) {
            iws2_wartend--;
            iws2.release();
        } else {
            iws1.release();
        }
    }

    public void anfrageAnfang() {
        betreteMonitor();
        if (ausgang_aktiv > 0 || eingang_aktiv > 0 || ausgang_wartend > 0 || anfrage_aktiv == 5) {
            anfrage_wartend++;
            belegeMonitor();
            try {
                anfrage_warten.acquire();
                iws2.acquire();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        anfrage_aktiv++;
        belegeMonitor();
    }

    public void anfrageEnde() {
        betreteMonitor();
        anfrage_aktiv--;
        if (anfrage_aktiv == 0) {
            if (ausgang_wartend > 0) {
                ausgang_wartend--;
                iws2_wartend++;
                ausgang_warten.release();
            } else if (eingang_wartend > 0) {
                int zu_wecken = eingang_wartend;
                if (zu_wecken > 3) {
                    zu_wecken = 3;
                }
                for (int i = 0; i < zu_wecken; i++) {
                    eingang_wartend--;
                    iws2_wartend++;
                    eingang_warten.release();
                }
            }
        } else if (anfrage_wartend > 0 && ausgang_wartend == 0) {
            anfrage_wartend--;
            iws2_wartend++;
            anfrage_warten.release();
        }
        belegeMonitor();
    }
}
