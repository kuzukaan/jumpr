package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Die Spielfigur: laufen, rennen, springen, auf Plattformen mitfahren. */
public class Spieler extends Figur {

    // Geschwindigkeiten in Pixel pro Sekunde
    private static final double LAUFEN = 220;
    private static final double RENNEN = 360;
    private static final double SPRUNG = 760;
    private static final double ABPRALLEN = 450;

    private final int figur;
    private boolean nachRechts = true;
    private boolean stark = false;
    private double schutzZeit = 0;
    private double yVorher;
    private Plattform plattform;

    public Spieler(double x, double y, int figur) {
        super(x, y, 30, 40);
        this.figur = figur;
        this.yVorher = y;
    }

    /** Ein Schritt im Spiel. Gibt true zurück, wenn die Figur gerade abspringt. */
    public boolean bewege(Steuerung steuerung, Level level, double zeit) {
        yVorher = y;
        schutzZeit = Math.max(0, schutzZeit - zeit);
        if (plattform != null) {
            bewegeX(plattform.getWeg(), level);
        }

        double tempo = steuerung.rennen() ? RENNEN : LAUFEN;
        if (steuerung.links()) {
            bewegeX(-tempo * zeit, level);
            nachRechts = false;
        }
        if (steuerung.rechts()) {
            bewegeX(tempo * zeit, level);
            nachRechts = true;
        }

        boolean springt = steuerung.springen() && aufBoden;
        if (springt) {
            tempoY = -SPRUNG;
        }
        falle(level, zeit);
        landeAufPlattform(level);
        return springt;
    }

    /** Auf einer Plattform steht man nur, wenn man von oben kommt. */
    private void landeAufPlattform(Level level) {
        plattform = null;
        for (Plattform p : level.getPlattformen()) {
            if (tempoY >= 0 && beruehrt(p) && yVorher + hoehe <= p.getY() + 1) {
                y = p.getY() - hoehe;
                tempoY = 0;
                aufBoden = true;
                plattform = p;
            }
        }
    }

    /** Kommt die Figur von oben auf den Gegner? */
    public boolean springtAuf(Gegner gegner) {
        return y > yVorher && yVorher + hoehe <= gegner.y + gegner.hoehe / 2;
    }

    public void pralleAb() {
        tempoY = -ABPRALLEN;
    }

    /** Ein Treffer. Gibt true zurück, wenn er ein Leben kostet. */
    public boolean wirdGetroffen() {
        if (schutzZeit > 0) {
            return false;
        }
        if (stark) {
            stark = false;
            schutzZeit = 1.5;
            return false;
        }
        return true;
    }

    public void machStark() {
        stark = true;
    }

    public boolean istStark() {
        return stark;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        // Nach einem Treffer blinkt die Figur kurz
        if ((int) (schutzZeit * 10) % 2 == 0) {
            Grafik.zeichneSpieler(g, x, y, nachRechts, figur, stark);
        }
    }
}
