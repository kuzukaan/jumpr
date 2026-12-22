package jumpr;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javafx.scene.canvas.GraphicsContext;

/** Die Spielregeln für einen Versuch in einem Level. */
public class Spiel {

    public enum Status { LAEUFT, GEWONNEN, VERLOREN }

    public static final int ZEITLIMIT = 300;
    private static final int ZEIT_FUER_STERN = 150;

    private final Level level;
    private final Spieler spieler;
    private final Ton ton;
    private final List<Extra> extras = new ArrayList<>();
    private final int alleMuenzen;
    private Status status = Status.LAEUFT;
    private double restzeit = ZEITLIMIT;
    private int muenzen = 0;
    private int besiegte = 0;

    public Spiel(Level level, int figur, Ton ton) {
        this.level = level;
        this.spieler = level.erstelleSpieler(figur);
        this.ton = ton;
        this.alleMuenzen = level.getMuenzen().size();
    }

    /** Wird ca. 60 Mal pro Sekunde aufgerufen. */
    public void aktualisiere(Steuerung steuerung, double zeit) {
        restzeit -= zeit;
        for (Plattform p : level.getPlattformen()) {
            p.bewege(zeit);
        }
        if (spieler.bewege(steuerung, level, zeit)) {
            ton.spiele("sprung");
        }
        pruefeMuenzen();
        pruefeBonusblock();
        pruefeExtras(zeit);
        pruefeGegner(zeit);
        pruefeZiel();
        if (spieler.getY() > level.hoehe() || restzeit <= 0) {
            status = Status.VERLOREN;
        }
    }

    private void pruefeMuenzen() {
        // removeIf löscht alle Münzen, die berührt werden
        int vorher = level.getMuenzen().size();
        level.getMuenzen().removeIf(m -> m.beruehrt(spieler));
        int gesammelt = vorher - level.getMuenzen().size();
        if (gesammelt > 0) {
            muenzen += gesammelt;
            ton.spiele("muenze");
        }
    }

    private void pruefeBonusblock() {
        if (!spieler.kopfGestossen) {
            return;
        }
        int zeile = spieler.zeileOben() - 1;
        for (int spalte = spieler.spalteLinks(); spalte <= spieler.spalteRechts(); spalte++) {
            if (level.leereBonusblock(spalte, zeile)) {
                extras.add(new Extra(spalte * Level.BLOCK + 8, zeile * Level.BLOCK - 28));
                ton.spiele("extra");
            }
        }
    }

    private void pruefeExtras(double zeit) {
        for (Extra extra : extras) {
            extra.bewege(level, zeit);
        }
        if (extras.removeIf(e -> e.beruehrt(spieler))) {
            spieler.machStark();
            ton.spiele("extra");
        }
    }

    private void pruefeGegner(double zeit) {
        // Mit dem Iterator darf man während der Schleife löschen
        Iterator<Gegner> liste = level.getGegner().iterator();
        while (liste.hasNext()) {
            Gegner gegner = liste.next();
            gegner.bewege(level, spieler, zeit);
            if (!gegner.istAktiv() || !gegner.beruehrt(spieler)) {
                continue;
            }
            if (spieler.springtAuf(gegner)) {
                ton.spiele("treffer");
                spieler.pralleAb();
                if (gegner.wirdGetroffen()) {
                    liste.remove();
                    besiegte++;
                }
            } else if (spieler.wirdGetroffen()) {
                status = Status.VERLOREN;
            }
        }
    }

    private void pruefeZiel() {
        boolean bossLebt = level.getGegner().stream().anyMatch(g -> g instanceof Boss);
        level.getZieltor().setOffen(!bossLebt);
        if (!bossLebt && spieler.beruehrt(level.getZieltor()) && status == Status.LAEUFT) {
            status = Status.GEWONNEN;
        }
    }

    public void zeichne(GraphicsContext g, double kameraX) {
        level.zeichne(g, kameraX);
        level.getZieltor().zeichne(g);
        level.getMuenzen().forEach(m -> m.zeichne(g));
        level.getPlattformen().forEach(p -> p.zeichne(g));
        extras.forEach(e -> e.zeichne(g));
        level.getGegner().forEach(e -> e.zeichne(g));
        spieler.zeichne(g);
    }

    /** Punkte im Level, noch ohne Zeitbonus. */
    public int punkte() {
        return muenzen * 50 + besiegte * 100;
    }

    public int zeitbonus() {
        return getRestzeit() * 10;
    }

    public int gesamt() {
        return punkte() + zeitbonus();
    }

    /** Ein Stern fürs Ziel, einer für die Zeit, einer für alle Münzen. */
    public int sterne() {
        int sterne = 1;
        if (getRestzeit() >= ZEIT_FUER_STERN) {
            sterne++;
        }
        if (muenzen == alleMuenzen) {
            sterne++;
        }
        return sterne;
    }

    public Status getStatus() {
        return status;
    }

    public Spieler getSpieler() {
        return spieler;
    }

    public Level getLevel() {
        return level;
    }

    public int getRestzeit() {
        return (int) Math.ceil(Math.max(0, restzeit));
    }

    public int getMuenzen() {
        return muenzen;
    }

    public int getBesiegte() {
        return besiegte;
    }
}
