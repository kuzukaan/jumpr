package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Eine kurze Szene: Jemand taucht auf, sagt ein paar Sätze und verschwindet. Das Spiel wartet so lange. */
public class Szene {

    private static final double DAUER = 3.5;
    private static final double BODEN = 450;

    private final boolean mitSohn;
    private final String[] texte;
    private int nr = 0;
    private double zeit = 0;

    private Szene(boolean mitSohn, String... texte) {
        this.mitSohn = mitSohn;
        this.texte = texte;
    }

    /** Der Sohn kommt in 1-1 und 1-3 vorbei. In den anderen Leveln gibt es null. */
    public static Szene amAnfang(String level) {
        if (level.equals("1-1") || level.equals("1-3")) {
            return new Szene(true, "szene." + level + ".a", "szene." + level + ".b");
        }
        return null;
    }

    /** Der Schlächter holt die Figur in seine Arena. */
    public static Szene teleport() {
        return new Szene(false, "szene.arena.a", "szene.arena.b");
    }

    public void aktualisiere(double sekunden) {
        zeit += sekunden;
        if (zeit > DAUER) {
            weiter();
        }
    }

    /** Springt zum nächsten Text, auch mit Enter. */
    public void weiter() {
        nr++;
        zeit = 0;
    }

    public boolean istFertig() {
        return nr >= texte.length;
    }

    /** spielerX ist die Stelle der Spielfigur im Bild. */
    public void zeichne(GraphicsContext g, double spielerX) {
        if (istFertig()) {
            return;
        }
        // 0 heißt weg, 1 heißt ganz da: am Anfang kommt er, am Ende geht er
        double kommt = nr == 0 ? Math.min(1, zeit / 0.7) : 1;
        double geht = nr == texte.length - 1 ? Math.min(1, (DAUER - zeit) / 0.7) : 1;
        double da = Math.min(kommt, geht);
        if (mitSohn) {
            zeichneSohn(g, da);
        } else {
            zeichneSchlaechter(g, spielerX, kommt, geht);
        }
        if (da == 1) {
            Grafik.zeichneSprechblase(g, Texte.hole(mitSohn ? "sohn.name" : "boss.name"), Texte.hole(texte[nr]));
        }
        Grafik.zeichneHinweis(g, Texte.hole("szene.weiter"));
    }

    /** Er reitet auf seinem Höllenhund von oben herein. */
    private void zeichneSohn(GraphicsContext g, double da) {
        double x = 620;
        double y = -210 + da * 400 + Math.sin(zeit * 3) * 8;
        // Zuerst der Sohn, dann der Hund: So verdeckt der Hund seine Beine
        MonsterGrafik.zeichneSohn(g, x + 48, y, false);
        g.save();
        g.translate(x, y + 42);
        g.scale(2.4, 2.4);
        MonsterGrafik.zeichneHoellenhund(g, 0, 0, false, zeit);
        g.restore();
    }

    /** Er kommt aus einem Portal. Am Ende wird alles hell. */
    private void zeichneSchlaechter(GraphicsContext g, double spielerX, double kommt, double geht) {
        double x = spielerX < 550 ? spielerX + 130 : spielerX - 230;
        double groesse = kommt * 170;
        g.setFill(Color.web("#a63dff", 0.45));
        g.fillOval(x + 52 - groesse / 2, BODEN - 70 - groesse / 2, groesse, groesse);
        g.setStroke(Color.web("#e2b3ff"));
        g.setLineWidth(5);
        g.strokeOval(x + 52 - groesse / 2, BODEN - 70 - groesse / 2, groesse, groesse);
        if (kommt == 1) {
            MonsterGrafik.zeichneSchlaechter(g, x, BODEN - 124, x < spielerX, true, false);
        }
        if (geht < 1) {
            g.setFill(Color.web("#e9ccff", 1 - geht));
            g.fillRect(0, 0, Main.BREITE, Main.HOEHE);
        }
    }
}
