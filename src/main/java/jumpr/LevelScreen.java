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
import javafx.scene.paint.Color;

/** Screen S4 und S5: das Level mit Spielschleife, Kamera und Pausemenü. */
public class LevelScreen {

    private final Main main;
    private final Spielstand stand;
    private final int nr;
    private final Steuerung steuerung = new Steuerung();
    private final Canvas canvas = new Canvas(Main.BREITE, Main.HOEHE);
    private Spiel spiel;
    private Szene szene;
    /** Läuft gerade die eigene Musik vom Boss? */
    private boolean bossMusik = false;
    private Menue pausemenue;
    private VBox pausebox;
    private boolean pause = false;
    private long letztesBild = 0;
    /** Sekunden seit dem Start, bewegt den Hintergrund. */
    private double laufzeit = 0;

    /** Die Spielschleife: JavaFX ruft handle() ca. 60 Mal pro Sekunde auf. */
    private final AnimationTimer spielschleife = new AnimationTimer() {
        @Override
        public void handle(long jetzt) {
            // Höchstens 1/30 Sekunde, damit die Figur bei Rucklern
            // nicht durch einen Block springt.
            double zeit = Math.min((jetzt - letztesBild) / 1_000_000_000.0, 1.0 / 30);
            letztesBild = jetzt;
            if (!pause) {
                laufzeit += zeit;
                if (szene != null) {
                    szene.aktualisiere(zeit);
                    pruefeSzene();
                } else {
                    spiel.aktualisiere(steuerung, zeit);
                    pruefeBossMusik();
                }
            }
            zeichne();
            pruefeEnde();
        }
    };

    public LevelScreen(Main main, int nr) {
        this.main = main;
        this.stand = main.getStand();
        this.nr = nr;
        this.szene = Szene.amAnfang(Level.NAMEN[nr]);
        starteNeu(false);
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

    /** Wer schon in der Arena war, fängt nach einem Fehler dort wieder an. */
    private void starteNeu(boolean inArena) {
        spiel = new Spiel(new Level(Level.NAMEN[nr]), stand.figur, main.getTon());
        spiel.getSpieler().uebernimm(stand, spiel.getLevel());
        if (inArena) {
            spiel.betreteArena();
        }
        spieleLevelMusik();
    }

    /** Jedes Level und jede Arena hat ein eigenes Lied. */
    private void spieleLevelMusik() {
        bossMusik = false;
        main.getTon().spieleMusik("musik_" + spiel.getLevel().getName());
    }

    /** Sobald man einen Zwischenboss sieht, beginnt seine Musik. */
    private void pruefeBossMusik() {
        Boss boss = spiel.getBoss();
        if (!bossMusik && boss != null && boss.getMusik() != null && boss.sieht(spiel.getSpieler())) {
            bossMusik = true;
            main.getTon().spieleMusik(boss.getMusik());
        }
    }

    private void pruefeSzene() {
        if (szene instanceof SzeneEnde ende) {
            spieleMusikZumEnde(ende);
        }
        if (szene.istFertig()) {
            szene = null;
            if (spiel.getStatus() != Spiel.Status.LAEUFT) {
                geheWeiter();
            }
        }
    }

    private void spieleMusikZumEnde(SzeneEnde ende) {
        if (ende.istImBett()) {
            main.getTon().spieleMusik("musik_morgen");
        } else if (ende.istBoese()) {
            main.getTon().spieleMusik("musik_boese");
        }
    }

    /** Nach einem Boss oder dem Tor zur Arena. */
    private void geheWeiter() {
        String vorher = spiel.getLevel().getName();
        spiel.spieleWeiter();
        String jetzt = spiel.getLevel().getName();
        if (!jetzt.equals(vorher)) {
            // Die Figur ist jetzt in der Arena
            szene = jetzt.equals("2-arena") ? new SzeneLicht(Color.web("#ffe0a0"), false) : new SzeneFeuer(false);
            spieleLevelMusik();
        }
    }

    /** Der Boss ist besiegt: zuerst die Musik, dann die Szene. */
    private void bossBesiegt() {
        String level = spiel.getLevel().getName();
        steuerung.allesLoslassen();
        szene = Szene.nachBoss(level, stand.figur);
        if (level.endsWith("arena")) {
            // Jede Welt hat ihre eigene ruhige Musik zum Sieg
            main.getTon().spieleMusik("musik_sieg" + level.charAt(0));
        } else {
            spieleLevelMusik();
        }
        if (level.equals("1-4")) {
            main.getTon().spiele("teleport");
        } else if (szene == null) {
            geheWeiter();
        }
    }

    private void taste(KeyCode taste) {
        if (taste == KeyCode.ESCAPE) {
            setzePause(!pause);
        } else if (pause) {
            pausemenue.taste(taste);
        } else if (szene != null) {
            if (taste == KeyCode.ENTER) {
                szene.weiter();
            }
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
                szene = null;
                starteNeu(false);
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
        if (szene != null) {
            return;
        }
        if (spiel.getStatus() == Spiel.Status.BOSS_BESIEGT) {
            bossBesiegt();
        } else if (spiel.getStatus() == Spiel.Status.ZUR_ARENA) {
            steuerung.allesLoslassen();
            main.getTon().spiele("teleport");
            szene = new SzeneLicht(Color.web(nr < 8 ? "#ffe0a0" : "#8a0d10"), true);
        } else if (spiel.getStatus() == Spiel.Status.GEWONNEN) {
            spielschleife.stop();
            main.getTon().spiele("ziel");
            main.zeigeErgebnis(nr, spiel);
        } else if (spiel.getStatus() == Spiel.Status.VERLOREN) {
            main.getTon().spiele("verloren");
            stand.leben--;
            if (stand.leben > 0) {
                starteNeu(spiel.getLevel().getName().endsWith("arena"));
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
        Landschaft land = spiel.getLevel().getLandschaft();
        Hintergrund.zeichne(g, land, kameraX, laufzeit);
        if (land != Landschaft.ARENA) {
            Hintergrund.zeichneAbgrund(g, land);
        }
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
            Grafik.zeichneBossLeben(g, Texte.hole(boss.getName()), boss.getLebensAnteil());
        }
        if (szene != null) {
            szene.zeichne(g, spiel.getSpieler().getX() - kameraX);
        } else if (spiel.getAngebot() != Waffe.KEINE) {
            Grafik.zeichneHinweis(g, Texte.hole(switch (spiel.getAngebot()) {
                case GOETTERSCHWERT -> "waffe.schwert";
                case REVOLVER -> "waffe.revolver";
                case SAMURAISCHWERT -> "waffe.samurai";
                default -> "waffe.waehlen";
            }));
        } else if (spiel.getSpieler().istBewaffnet()) {
            boolean gundi = spiel.getSpieler().reitet() && !spiel.getSpieler().istSuper();
            Grafik.zeichneHinweis(g, Texte.hole(gundi ? "gundi.hinweis" : "waffe.hinweis"));
        }
    }

    /** Die Kamera folgt der Figur, bleibt aber innerhalb vom Level. */
    private double kameraX() {
        double kamera = spiel.getSpieler().getX() - Main.BREITE / 2.0;
        // Ganze Pixel, sonst sieht man Linien zwischen den Blöcken
        return Math.round(Math.max(0, Math.min(kamera, spiel.getLevel().breite() - Main.BREITE)));
    }
}
