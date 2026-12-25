package uebung4;

import java.util.concurrent.Semaphore;

public class Monitor {
    private final Semaphore iws1 = new Semaphore(1);
    private final Semaphore iws2 = new Semaphore(0);

    // für jede anfang + ende methode
    private final Semaphore ausgang_warten = new Semaphore(0);
    private final Semaphore anfrage_warten = new Semaphore(0);
    private final Semaphore eingang_warten = new Semaphore(0);

    private int ausgang_wartend = 0;
    private int anfrage_wartend = 0;
    private int eingang_wartend = 0;
    private int ausgang_aktiv = 0;
    private int anfrage_aktiv = 0;
    private int eingang_aktiv = 0;

    private int iws2_wartend = 0;

    private void betreteMonitor() {
        try {
            iws1.acquire();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void belegeMonitor() {
        statusAusgeben();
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

    public void eingangAnfang() {
        betreteMonitor();
        if (eingang_aktiv == 3 || ausgang_aktiv > 0 ||anfrage_aktiv > 0 || anfrage_wartend > 0 || ausgang_wartend > 0) {
            eingang_wartend++;
            belegeMonitor();
            try {
                eingang_warten.acquire();
                iws2.acquire();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        eingang_aktiv++;
        belegeMonitor();
    }

    public void eingangEnde() {
        betreteMonitor();
        eingang_aktiv--;
        if (eingang_aktiv == 0) {
            if (ausgang_wartend > 0) {
                ausgang_wartend--;
                ausgang_warten.release();
                iws2_wartend++;
            } else if (anfrage_wartend > 0) {
                int zu_wecken = anfrage_wartend;
                if (zu_wecken > 5) {
                    zu_wecken = 5;
                }
                for (int i = 0; i < zu_wecken; i++) {
                    anfrage_wartend--;
                    anfrage_warten.release();
                    iws2_wartend++;
                }
            }
        } else {
            if (eingang_wartend > 0 && ausgang_wartend == 0 && anfrage_wartend == 0) {
                eingang_warten.release();
                eingang_wartend--;
                iws2_wartend++;
            }
        }
        belegeMonitor();
    }

    public void ausgangAnfang() {
        betreteMonitor();
        if (ausgang_aktiv > 0 || eingang_aktiv > 0 || anfrage_aktiv > 0) {
            ausgang_wartend++;
            belegeMonitor();
            try {
                ausgang_warten.acquire();
                iws2.acquire();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        ausgang_aktiv++;
        belegeMonitor();
    }

    public void ausgangEnde() {
        betreteMonitor();
        ausgang_aktiv--;
        if (ausgang_wartend > 0) {
            ausgang_wartend--;
            ausgang_warten.release();
            iws2_wartend++;
        } else if (anfrage_wartend > 0) {
            int zu_wecken = anfrage_wartend;
            if (zu_wecken > 5) {
                zu_wecken = 5;
            }
            for (int i = 0; i < zu_wecken; i++) {
                anfrage_wartend--;
                anfrage_warten.release();
                iws2_wartend++;
            }
        } else if  (eingang_wartend > 0) {
            int zu_wecken = eingang_wartend;
            if (zu_wecken > 3) {
                zu_wecken = 3;
            }
            for (int i = 0; i < zu_wecken; i++) {
                eingang_wartend--;
                eingang_warten.release();
                iws2_wartend++;
            }
        }
        belegeMonitor();
    }

    private void statusAusgeben() {
        System.out.println(
                "Aktiv: Ausgänge: " + ausgang_aktiv + ", Eingänge: " + eingang_aktiv + ", Anfragen: " + anfrage_aktiv);
        System.out.println("Wartend: Ausgänge: " + ausgang_wartend + ", Eingänge: " + eingang_wartend + ", Anfragen: " +
                anfrage_wartend);
    }
}
