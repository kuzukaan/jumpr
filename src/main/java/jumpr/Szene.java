package jumpr;

import java.util.List;
import javafx.scene.canvas.GraphicsContext;

/**
 * Oberklasse für Szenen und Gespräche. Das Spiel wartet so lange.
 * Die Sätze stehen in der Sprachdatei, immer als "Name|Satz". Steht nichts da, spricht niemand.
 */
public abstract class Szene {

    /** So viele Sekunden dauert ein Satz. */
    protected final double dauer;
    private final List<String> saetze;
    protected int nr = 0;
    protected double zeit = 0;

    /** Zum Schlüssel "szene.2-1" gehören die Sätze szene.2-1.1, szene.2-1.2 und so weiter. */
    protected Szene(double dauer, String schluessel) {
        this.dauer = dauer;
        this.saetze = Texte.holeAlle(schluessel);
    }

    /** Eine Szene ohne Worte. */
    protected Szene(double dauer) {
        this.dauer = dauer;
        this.saetze = List.of("");
    }

    /** Die Szene, wenn man ein Level beginnt. In den meisten Leveln gibt es null. */
    public static Szene amAnfang(String level) {
        return switch (level) {
            case "1-1", "1-3" -> new SzenePaimon("szene." + level);
            case "2-1" -> new SzeneWeltenboss();
            default -> null;
        };
    }

    /** Die Szene, wenn der Boss von diesem Level besiegt ist, sonst null. */
    public static Szene nachBoss(String level, int figur) {
        return switch (level) {
            case "1-4" -> new SzeneFeuer(true);
            case "1-arena" -> new SzeneInarius("szene.1-arena");
            case "2-2" -> new SzeneGundi(true);
            case "2-3" -> new SzeneGundi(false);
            case "2-arena" -> new SzeneInarius("szene.2-arena");
            case "3-3" -> new SzeneVerrat();
            case "3-arena" -> new SzeneEnde(figur);
            default -> null;
        };
    }

    public void aktualisiere(double sekunden) {
        zeit += sekunden;
        if (zeit > dauer) {
            naechsterSatz();
        }
    }

    /** Mit Enter geht es schneller, aber erst nach einer Sekunde. Sonst überspringt man die Szene aus Versehen. */
    public void weiter() {
        if (zeit > 1) {
            naechsterSatz();
        }
    }

    private void naechsterSatz() {
        nr++;
        zeit = 0;
    }

    public boolean istFertig() {
        return nr >= saetze.size();
    }

    protected boolean istLetzterSatz() {
        return nr == saetze.size() - 1;
    }

    /** 0 heißt noch weg, 1 heißt ganz da. */
    protected double kommt() {
        return nr == 0 ? Math.min(1, zeit / 0.7) : 1;
    }

    /** 1 heißt noch ganz da, 0 heißt wieder weg. */
    protected double geht() {
        return istLetzterSatz() ? Math.max(0, Math.min(1, (dauer - zeit) / 0.7)) : 1;
    }

    /** spielerX ist die Stelle der Spielfigur im Bild. */
    public void zeichne(GraphicsContext g, double spielerX) {
        if (istFertig()) {
            return;
        }
        zeichneBild(g, spielerX);
        String[] teile = saetze.get(nr).split("\\|");
        if (teile.length < 2) {
            return;
        }
        if (kommt() == 1 && geht() == 1) {
            boolean figurSpricht = teile[0].equals(Texte.hole("szene.ich"));
            Grafik.zeichneSprechblase(g, name(teile[0]), teile[1], figurSpricht);
        }
        Grafik.zeichneHinweis(g, Texte.hole("szene.weiter"));
    }

    /** Unterklassen können den Namen in der Sprechblase ändern. */
    protected String name(String name) {
        return name;
    }

    protected abstract void zeichneBild(GraphicsContext g, double spielerX);
}
