package jumpr;

import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;

/** Screen S4: das eigentliche Spiel mit Spielschleife und Kamera. */
public class LevelScreen {

    private final Main main;
    private final Level level;
    private final Steuerung steuerung = new Steuerung();
    private final Canvas canvas = new Canvas(Main.BREITE, Main.HOEHE);
    private Spieler spieler;
    private long letztesBild = 0;

    /** Die Spielschleife: JavaFX ruft handle() ca. 60 Mal pro Sekunde auf. */
    private final AnimationTimer spielschleife = new AnimationTimer() {
        @Override
        public void handle(long jetzt) {
            if (letztesBild > 0) {
                double zeit = (jetzt - letztesBild) / 1_000_000_000.0;
                // Höchstens 1/30 Sekunde, damit die Figur bei Rucklern
                // nicht durch einen Block springt.
                aktualisiere(Math.min(zeit, 1.0 / 30));
            }
            letztesBild = jetzt;
            zeichne();
        }
    };

    public LevelScreen(Main main, Level level) {
        this.main = main;
        this.level = level;
        this.spieler = level.erstelleSpieler();
    }

    public Scene erstelleScene() {
        Scene scene = new Scene(new Pane(canvas), Main.BREITE, Main.HOEHE);
        scene.setOnKeyPressed(e -> tasteGedrueckt(e.getCode()));
        scene.setOnKeyReleased(e -> steuerung.loslassen(e.getCode()));
        spielschleife.start();
        return scene;
    }

    private void tasteGedrueckt(KeyCode taste) {
        if (taste == KeyCode.ESCAPE) {
            // Ab Schritt 4 öffnet Esc das Pausemenü.
            spielschleife.stop();
            main.zeigeStartbildschirm();
        } else {
            steuerung.druecken(taste);
        }
    }

    private void aktualisiere(double zeit) {
        spieler.bewege(steuerung, level, zeit);
        if (spieler.getY() > level.hoehe()) {
            // In den Abgrund gefallen. Ab Schritt 2 kostet das ein Leben.
            spieler = level.erstelleSpieler();
        }
    }

    private void zeichne() {
        GraphicsContext g = canvas.getGraphicsContext2D();
        Grafik.zeichneHintergrund(g, kameraX());

        g.save();
        // Ganze Pixel, sonst sieht man Linien zwischen den Blöcken
        g.translate(-Math.round(kameraX()), 0);
        level.zeichne(g);
        spieler.zeichne(g);
        g.restore();
    }

    /** Die Kamera folgt der Figur, bleibt aber innerhalb vom Level. */
    private double kameraX() {
        double kamera = spieler.getX() - Main.BREITE / 2.0;
        return Math.max(0, Math.min(kamera, level.breite() - Main.BREITE));
    }
}
