package uebung4;

public class Datenbank {
    private int[] bestand;

    public Datenbank(int anzahlArtikel, int startbestand) {
        bestand = new int[anzahlArtikel];
        for (int i = 0; i < anzahlArtikel; i++) {
            bestand[i] = startbestand;
        }
    }
    
    public void erhoeheBestand(int artikelNr, int menge) {
        bestand[artikelNr] += menge;
        ausgebenBestand();
    }

    public void reduziereBestand(int artikelNr, int menge) {
        if (bestand[artikelNr] == 0) {
            System.out.println("Warnung: Artikel A" + (artikelNr + 1)
                    + " hat Bestand 0, Ausgang wird nicht durchgeführt.");
        } else if (bestand[artikelNr] < menge) {
            int vorhanden = bestand[artikelNr];
            bestand[artikelNr] = 0;
            System.out.println("Fehler: Bestand für Artikel A" + (artikelNr + 1)
                    + " nicht ausreichend. Angefordert: " + menge
                    + ", abgezogen: " + vorhanden);
        } else {
            bestand[artikelNr] -= menge;
        }
        ausgebenBestand();
    }

    public int anfrageArtikel(int artikelNr) {
        int wert = bestand[artikelNr];
        ausgebenBestand();
        return wert;
    }

    private void ausgebenBestand() {
        String ausgabe = "Datenbank:";
        for (int i = 0; i < bestand.length; i++) {
            ausgabe += " A" + (i + 1) + ": " + bestand[i];
        }
        System.out.println(ausgabe);
    }


}
