package jumpr;

import javafx.animation.AnimationTimer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/** Screen S4 und S5: das Level mit Spielschleife, Kamera und Pausemenü. */
public class LevelScreen {

    private final Main main;
    private final Spielstand stand;
    private final int nr;
    private final Steuerung steuerung = new Steuerung();
    private final Canvas canvas = new Canvas(Main.BREITE, Main.HOEHE);
    private Spiel spiel;
    private Menue pausemenue;
    private VBox pausebox;
    private boolean pause = false;
    private long letztesBild = 0;

    /** Die Spielschleife: JavaFX ruft handle() ca. 60 Mal pro Sekunde auf. */
    private final AnimationTimer spielschleife = new AnimationTimer() {
        @Override
        public void handle(long jetzt) {
            // Höchstens 1/30 Sekunde, damit die Figur bei Rucklern
            // nicht durch einen Block springt.
            double zeit = Math.min((jetzt - letztesBild) / 1_000_000_000.0, 1.0 / 30);
            letztesBild = jetzt;
            if (!pause) {
                spiel.aktualisiere(steuerung, zeit);
            }
            zeichne();
            pruefeEnde();
        }
    };

    public LevelScreen(Main main, int nr) {
        this.main = main;
        this.stand = main.getStand();
        this.nr = nr;
        starteNeu();
    }

    /** Wird auch aufgerufen, wenn man aus den Optionen zurückkommt. */
    public void zeige() {
        Button pauseKnopf = Bausteine.knopf("pause.symbol", () -> setzePause(!pause));
        pauseKnopf.setFocusTraversable(false);
        StackPane.setAlignment(pauseKnopf, Pos.TOP_RIGHT);
        StackPane.setMargin(pauseKnopf, new Insets(14, 16, 0, 0));

        pausemenue = new Menue(this::ausgewaehlt,
                "pause.weiter", "pause.neu", "menue.optionen", "pause.karte");
        pausebox = new VBox(20, Bausteine.text(Texte.hole("pause.titel"), Stil.TITEL), pausemenue);
        pausebox.setAlignment(Pos.CENTER);
        pausebox.setStyle(Stil.KARTE);
        pausebox.setMaxSize(360, 340);
        pausebox.setVisible(pause);

        main.zeige(new StackPane(canvas, pauseKnopf, pausebox), this::taste);
        main.beiTasteLosgelassen(steuerung::loslassen);
        spielschleife.start();
    }

    private void starteNeu() {
        spiel = new Spiel(new Level(Level.NAMEN[nr]), stand.figur, main.getTon());
    }

    private void taste(KeyCode taste) {
        if (taste == KeyCode.ESCAPE) {
            setzePause(!pause);
        } else if (pause) {
            pausemenue.taste(taste);
        } else {
            steuerung.druecken(taste);
        }
    }

    private void setzePause(boolean pause) {
        this.pause = pause;
        pausebox.setVisible(pause);
        steuerung.allesLoslassen();
    }

    private void ausgewaehlt(int punkt) {
        switch (punkt) {
            case 0 -> setzePause(false);
            case 1 -> {
                starteNeu();
                setzePause(false);
            }
            case 2 -> {
                spielschleife.stop();
                main.zeigeOptionen(this::zeige);
            }
            default -> {
                spielschleife.stop();
                main.zeigeWeltkarte();
            }
        }
    }

    private void pruefeEnde() {
        if (spiel.getStatus() == Spiel.Status.GEWONNEN) {
            spielschleife.stop();
            main.getTon().spiele("ziel");
            main.zeigeErgebnis(nr, spiel);
        } else if (spiel.getStatus() == Spiel.Status.VERLOREN) {
            main.getTon().spiele("verloren");
            stand.leben--;
            if (stand.leben > 0) {
                starteNeu();
            } else {
                spielschleife.stop();
                main.zeigeGameOver(nr);
            }
            main.getSpeicher().speichere();
        }
    }

    private void zeichne() {
        GraphicsContext g = canvas.getGraphicsContext2D();
        double kameraX = kameraX();
        Grafik.zeichneHintergrund(g, kameraX, spiel.getLevel().istDuester());
        g.save();
        g.translate(-kameraX, 0);
        spiel.zeichne(g, kameraX);
        g.restore();

        String[] titel = {Texte.hole("punkte"), Texte.hole("muenzen"), Texte.hole("welt"),
                Texte.hole("zeit"), Texte.hole("leben")};
        String[] werte = {String.format("%06d", spiel.punkte()), "" + spiel.getMuenzen(),
                Level.NAMEN[nr], "" + spiel.getRestzeit(), "" + stand.leben};
        Grafik.zeichneAnzeige(g, titel, werte);

        Boss boss = spiel.getBoss();
        if (boss != null && boss.sieht(spiel.getSpieler())) {
            Grafik.zeichneBossLeben(g, Texte.hole("boss.name"), (double) boss.getLeben() / Boss.MAX_LEBEN);
        }
        if (spiel.getSpieler().getWaffe() != Waffe.KEINE) {
            Grafik.zeichneHinweis(g, Texte.hole("waffe.hinweis"));
        } else if (boss != null && boss.istWuetend()) {
            Grafik.zeichneHinweis(g, Texte.hole("waffe.waehlen"));
        }
    }

    /** Die Kamera folgt der Figur, bleibt aber innerhalb vom Level. */
    private double kameraX() {
        double kamera = spiel.getSpieler().getX() - Main.BREITE / 2.0;
        // Ganze Pixel, sonst sieht man Linien zwischen den Blöcken
        return Math.round(Math.max(0, Math.min(kamera, spiel.getLevel().breite() - Main.BREITE)));
    }
}
