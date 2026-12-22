package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Oberklasse für kurze Szenen: Jemand taucht auf und verschwindet wieder. Das Spiel wartet so lange. */
public abstract class Szene {

    /** So viele Sekunden dauert ein Text. */
    protected final double dauer;
    private final String name;
    private final String[] texte;
    protected int nr = 0;
    protected double zeit = 0;

    /** Name und Texte sind Schlüssel. Ein leerer Text heißt, dass niemand spricht. */
    protected Szene(double dauer, String name, String... texte) {
        this.dauer = dauer;
        this.name = name;
        this.texte = texte;
    }

    /** Paimon kommt in 1-1 und 1-3 vorbei. In den anderen Leveln gibt es null. */
    public static Szene amAnfang(String level) {
        return switch (level) {
            case "1-1" -> new SzenePaimon("szene.1-1.a", "szene.1-1.b");
            case "1-3" -> new SzenePaimon("szene.1-3.a", "szene.1-3.b", "szene.1-3.c");
            default -> null;
        };
    }

    public void aktualisiere(double sekunden) {
        zeit += sekunden;
        if (zeit > dauer) {
            naechsterText();
        }
    }

    /** Mit Enter geht es schneller, aber erst nach einer Sekunde. Sonst überspringt man die Szene aus Versehen. */
    public void weiter() {
        if (zeit > 1) {
            naechsterText();
        }
    }

    private void naechsterText() {
        nr++;
        zeit = 0;
    }

    public boolean istFertig() {
        return nr >= texte.length;
    }

    /** 0 heißt noch weg, 1 heißt ganz da. */
    protected double kommt() {
        return nr == 0 ? Math.min(1, zeit / 0.7) : 1;
    }

    /** 1 heißt noch ganz da, 0 heißt wieder weg. */
    protected double geht() {
        return nr == texte.length - 1 ? Math.min(1, (dauer - zeit) / 0.7) : 1;
    }

    /** spielerX ist die Stelle der Spielfigur im Bild. */
    public void zeichne(GraphicsContext g, double spielerX) {
        if (istFertig()) {
            return;
        }
        zeichneFigur(g, spielerX);
        if (texte[nr].isEmpty()) {
            return;
        }
        if (kommt() == 1 && geht() == 1) {
            Grafik.zeichneSprechblase(g, Texte.hole(name), Texte.hole(texte[nr]));
        }
        Grafik.zeichneHinweis(g, Texte.hole("szene.weiter"));
    }

    protected abstract void zeichneFigur(GraphicsContext g, double spielerX);
}
