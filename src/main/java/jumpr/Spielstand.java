package jumpr;

/** Ein gespeichertes Spiel. Die Felder mit [] haben einen Wert pro Level. */
public class Spielstand {

    public static final int START_LEBEN = 3;
    private static final int ANZAHL = Level.NAMEN.length;

    public final String name;
    public final int figur;
    public int leben = START_LEBEN;
    public int highscore = 0;

    /** Größe und Waffe der Figur nach dem letzten geschafften Level. */
    public boolean gross = false;
    public Waffe waffe = Waffe.KEINE;

    public final int[] punkte = new int[ANZAHL];
    public final int[] muenzen = new int[ANZAHL];
    public final int[] sterne = new int[ANZAHL];
    public final int[] bestzeit = new int[ANZAHL];

    public Spielstand(String name, int figur) {
        this.name = name;
        this.figur = figur;
    }

    /** Speichert das Ergebnis eines Levels. Bei den Punkten zählt immer der beste Wert. */
    public void trageEin(int nr, Spiel spiel) {
        gross = spiel.getSpieler().istGross();
        waffe = spiel.getSpieler().getWaffe();
        int gebraucht = Spiel.ZEITLIMIT - spiel.getRestzeit();
        if (!istGeschafft(nr) || gebraucht < bestzeit[nr]) {
            bestzeit[nr] = gebraucht;
        }
        punkte[nr] = Math.max(punkte[nr], spiel.gesamt());
        muenzen[nr] = Math.max(muenzen[nr], spiel.getMuenzen());
        sterne[nr] = Math.max(sterne[nr], spiel.sterne());
    }

    /** Wer das Ziel erreicht, hat mindestens einen Stern. */
    public boolean istGeschafft(int nr) {
        return sterne[nr] > 0;
    }

    /** Nur das allererste Level ist gleich offen, jedes andere erst nach dem Level davor. */
    public boolean istOffen(int nr) {
        return nr == 0 || istGeschafft(nr - 1) || istGeschafft(nr);
    }

    /** Das nächste Level nach dem letzten, das schon geschafft ist. */
    public int letztesLevel() {
        for (int nr = ANZAHL - 1; nr > 0; nr--) {
            if (istGeschafft(nr - 1)) {
                return nr;
            }
        }
        return 0;
    }

    public int allePunkte() {
        return summe(punkte);
    }

    public int alleMuenzen() {
        return summe(muenzen);
    }

    /** Trägt die Punkte als Highscore ein. Gibt true zurück, wenn er neu ist. */
    public boolean aktualisiereHighscore() {
        if (allePunkte() <= highscore) {
            return false;
        }
        highscore = allePunkte();
        return true;
    }

    private int summe(int[] werte) {
        int summe = 0;
        for (int wert : werte) {
            summe += wert;
        }
        return summe;
    }
}
