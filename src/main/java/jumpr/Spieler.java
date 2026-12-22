package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Die Spielfigur: laufen, rennen, springen und an Blöcken stehen bleiben. */
public class Spieler {

    private static final int BREITE = 30;
    private static final int HOEHE = 40;

    // Geschwindigkeiten in Pixel pro Sekunde
    private static final double LAUFEN = 220;
    private static final double RENNEN = 360;
    private static final double SPRUNG = 720;
    private static final double MAX_FALLEN = 900;
    private static final double SCHWERKRAFT = 1800;

    private double x;
    private double y;
    private double tempoY = 0;
    private boolean aufBoden = false;
    private boolean nachRechts = true;

    public Spieler(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /** Ein Schritt im Spiel. "zeit" sind die Sekunden seit dem letzten Bild. */
    public void bewege(Steuerung steuerung, Level level, double zeit) {
        double tempo = steuerung.rennen() ? RENNEN : LAUFEN;
        if (steuerung.links()) {
            bewegeX(-tempo * zeit, level);
            nachRechts = false;
        }
        if (steuerung.rechts()) {
            bewegeX(tempo * zeit, level);
            nachRechts = true;
        }

        if (steuerung.springen() && aufBoden) {
            tempoY = -SPRUNG;
        }
        tempoY = Math.min(tempoY + SCHWERKRAFT * zeit, MAX_FALLEN);
        bewegeY(tempoY * zeit, level);
    }

    private void bewegeX(double weg, Level level) {
        x += weg;
        if (beruehrtBlock(level)) {
            // Zurück an die Kante des Blocks
            if (weg > 0) {
                x = spalteRechts() * Level.BLOCK - BREITE;
            } else {
                x = (spalteLinks() + 1) * Level.BLOCK;
            }
        }
    }

    private void bewegeY(double weg, Level level) {
        y += weg;
        aufBoden = false;
        if (beruehrtBlock(level)) {
            if (weg > 0) {
                y = zeileUnten() * Level.BLOCK - HOEHE;
                aufBoden = true;
            } else {
                y = (zeileOben() + 1) * Level.BLOCK;
            }
            tempoY = 0;
        }
    }

    /** Die Figur ist kleiner als ein Block, also reicht es, die 4 Ecken zu prüfen. */
    private boolean beruehrtBlock(Level level) {
        return level.istBlock(spalteLinks(), zeileOben())
                || level.istBlock(spalteRechts(), zeileOben())
                || level.istBlock(spalteLinks(), zeileUnten())
                || level.istBlock(spalteRechts(), zeileUnten());
    }

    private int spalteLinks() {
        return (int) Math.floor(x / Level.BLOCK);
    }

    // Die 0.01 sorgen dafür, dass genau an der Kante noch keine Berührung zählt.
    private int spalteRechts() {
        return (int) Math.floor((x + BREITE - 0.01) / Level.BLOCK);
    }

    private int zeileOben() {
        return (int) Math.floor(y / Level.BLOCK);
    }

    private int zeileUnten() {
        return (int) Math.floor((y + HOEHE - 0.01) / Level.BLOCK);
    }

    public void zeichne(GraphicsContext g) {
        Grafik.zeichneSpieler(g, x, y, nachRechts);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}
