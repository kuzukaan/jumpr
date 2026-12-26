package jumpr;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

/** Screen S3: Level auswählen und starten. */
public class Weltkarte {

    // Positionen der vier Level von einer Welt auf der Karte
    private static final double[] PUNKT_X = {180, 380, 580, 780};
    private static final double[] PUNKT_Y = {250, 310, 230, 290};

    private final Main main;
    private final Spielstand stand;
    private final Canvas karte = Hintergrund.erstelleFuerMenue();
    private static final Landschaft[] LANDSCHAFTEN = {Landschaft.WIESE, Landschaft.SAND, Landschaft.WELTENBAUM};

    private final Label titel = Bausteine.text("", Stil.TITEL_HELL);
    private final Label name = Bausteine.text("", Stil.UEBERSCHRIFT);
    private final Label info = Bausteine.text("", Stil.NORMAL);
    private int auswahl;

    public Weltkarte(Main main) {
        this.main = main;
        this.stand = main.getStand();
        this.auswahl = stand.letztesLevel();
    }

    public void zeige() {
        String werte = Texte.hole("leben") + " × " + stand.leben + "     "
                + Texte.hole("muenzen") + " × " + stand.alleMuenzen();
        HBox oben = new HBox(10, titel, abstand());
        // Für jede Welt ein Knopf, gesperrte Welten kann man nicht anklicken
        for (int welt = 0; welt < LANDSCHAFTEN.length; welt++) {
            int nr = welt;
            Button knopf = Bausteine.knopf("karte.welt" + (welt + 1), () -> zeigeWelt(nr));
            knopf.setFocusTraversable(false);
            knopf.setDisable(!istWeltOffen(nr));
            oben.getChildren().add(knopf);
        }
        oben.getChildren().add(Bausteine.text(werte, Stil.MARKE));
        oben.setAlignment(Pos.CENTER_LEFT);

        Button menue = Bausteine.knopf("hauptmenue", main::zeigeStartbildschirm);
        Button start = Bausteine.knopf("karte.start", this::starte);
        // Ohne Fokus bleiben die Pfeiltasten für die Karte frei
        menue.setFocusTraversable(false);
        start.setFocusTraversable(false);
        HBox unten = new HBox(12, new VBox(4, name, info), abstand(), menue, start);
        unten.setAlignment(Pos.CENTER_LEFT);
        unten.setStyle(Stil.KARTE);

        VBox box = new VBox(oben, new Region(), unten);
        VBox.setVgrow(box.getChildren().get(1), Priority.ALWAYS);
        box.setPadding(new Insets(20, 30, 20, 30));
        aktualisiere();
        main.zeige(new StackPane(karte, box), this::taste);
    }

    private Region abstand() {
        Region leer = new Region();
        HBox.setHgrow(leer, Priority.ALWAYS);
        return leer;
    }

    private void taste(KeyCode taste) {
        if (taste == KeyCode.LEFT && auswahl > 0) {
            // Gesperrte Level werden übersprungen
            do {
                auswahl--;
            } while (!stand.istOffen(auswahl));
        } else if (taste == KeyCode.RIGHT) {
            int nr = auswahl + 1;
            while (nr < Level.NAMEN.length && !stand.istOffen(nr)) {
                nr++;
            }
            auswahl = nr < Level.NAMEN.length ? nr : auswahl;
        } else if (taste == KeyCode.UP && welt() < LANDSCHAFTEN.length - 1 && istWeltOffen(welt() + 1)) {
            zeigeWelt(welt() + 1);
        } else if (taste == KeyCode.DOWN && welt() > 0) {
            zeigeWelt(welt() - 1);
        } else if (taste == KeyCode.ENTER) {
            starte();
            return;
        } else if (taste == KeyCode.ESCAPE) {
            main.zeigeStartbildschirm();
            return;
        }
        aktualisiere();
    }

    /** Die Welt vom ausgewählten Level, gezählt ab 0. */
    private int welt() {
        return auswahl / Level.LEVEL_PRO_WELT;
    }

    /** Eine Welt öffnet sich, wenn man die Welt davor geschafft hat. */
    private boolean istWeltOffen(int welt) {
        return stand.istOffen(welt * Level.LEVEL_PRO_WELT);
    }

    private void zeigeWelt(int welt) {
        auswahl = welt * Level.LEVEL_PRO_WELT;
        aktualisiere();
    }

    private void starte() {
        main.starteLevel(auswahl);
    }

    private void aktualisiere() {
        titel.setText(Texte.hole("karte.welt" + (welt() + 1)));
        String level = Level.NAMEN[auswahl];
        int alle = new Level(level).getMuenzen().size();
        name.setText("Level " + level + " · " + Texte.hole("level." + level));
        String status = stand.istGeschafft(auswahl)
                ? Texte.hole("karte.bestzeit") + " " + stand.bestzeit[auswahl] + " s"
                : Texte.hole("karte.offen");
        info.setText(status + " · " + Texte.hole("muenzen") + " " + stand.muenzen[auswahl] + " / " + alle
                + " · " + Bausteine.sterne(stand.sterne[auswahl]));
        zeichne();
    }

    private void zeichne() {
        GraphicsContext g = karte.getGraphicsContext2D();
        Landschaft land = LANDSCHAFTEN[welt()];
        Hintergrund.zeichne(g, land, 0, 0);
        for (int x = 0; x < Main.BREITE; x += Level.BLOCK) {
            Grafik.zeichneBlock(g, x, Main.HOEHE - Level.BLOCK, true, land);
        }

        g.setStroke(Color.web("#fff6d6"));
        g.setLineWidth(8);
        g.strokePolyline(PUNKT_X, PUNKT_Y, PUNKT_X.length);
        g.setTextAlign(TextAlignment.CENTER);
        for (int i = 0; i < Level.LEVEL_PRO_WELT; i++) {
            zeichnePunkt(g, welt() * Level.LEVEL_PRO_WELT + i);
        }
        g.setTextAlign(TextAlignment.LEFT);
        FigurenGrafik.zeichneStehend(g, PUNKT_X[auswahl % Level.LEVEL_PRO_WELT],
                PUNKT_Y[auswahl % Level.LEVEL_PRO_WELT] - 38, 1.2, stand.figur);
    }

    /** Gold ist geschafft, Rot ist offen, Grau ist gesperrt. */
    private void zeichnePunkt(GraphicsContext g, int nr) {
        double x = PUNKT_X[nr % Level.LEVEL_PRO_WELT];
        double y = PUNKT_Y[nr % Level.LEVEL_PRO_WELT];
        String farbe = stand.istGeschafft(nr) ? "#ffc83d" : stand.istOffen(nr) ? "#e8405a" : "#9a93ad";
        g.setFill(Color.web("#2b2440"));
        g.fillOval(x - 38, y - 38, 76, 76);
        g.setFill(Color.web(farbe));
        g.fillOval(x - 33, y - 33, 66, 66);
        g.setFill(Color.web("#2b2440"));
        g.setFont(Font.font("SansSerif", FontWeight.BOLD, 20));
        g.fillText(Level.NAMEN[nr], x, y + 7);
        // Das helle Schild macht den Text vor jedem Hintergrund lesbar
        g.setFill(Color.web("#ffffff", 0.9));
        g.fillRoundRect(x - 45, y + 44, 90, 23, 23, 23);
        g.setFill(Color.web("#2b2440"));
        g.setFont(Font.font("SansSerif", FontWeight.BOLD, 15));
        g.fillText(stand.istOffen(nr) ? Bausteine.sterne(stand.sterne[nr]) : Texte.hole("karte.gesperrt"),
                x, y + 61);
    }
}
