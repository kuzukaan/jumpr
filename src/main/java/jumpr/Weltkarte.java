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

    // Positionen der vier Level auf der Karte
    private static final double[] PUNKT_X = {180, 380, 580, 780};
    private static final double[] PUNKT_Y = {250, 310, 230, 290};

    private final Main main;
    private final Spielstand stand;
    private final Canvas karte = Hintergrund.erstelleFuerMenue();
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
        HBox oben = new HBox(Bausteine.text(Texte.hole("karte.titel"), Stil.TITEL_HELL), abstand(),
                Bausteine.text(werte, Stil.MARKE));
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
            auswahl--;
        } else if (taste == KeyCode.RIGHT && auswahl < stand.letztesLevel()) {
            auswahl++;
        } else if (taste == KeyCode.ENTER) {
            starte();
            return;
        } else if (taste == KeyCode.ESCAPE) {
            main.zeigeStartbildschirm();
            return;
        }
        aktualisiere();
    }

    private void starte() {
        main.starteLevel(auswahl);
    }

    private void aktualisiere() {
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
        Hintergrund.zeichne(g, Landschaft.WIESE, 0, 0);

        g.setStroke(Color.web("#fff6d6"));
        g.setLineWidth(8);
        g.strokePolyline(PUNKT_X, PUNKT_Y, PUNKT_X.length);
        g.setTextAlign(TextAlignment.CENTER);
        for (int nr = 0; nr < PUNKT_X.length; nr++) {
            zeichnePunkt(g, nr);
        }
        g.setTextAlign(TextAlignment.LEFT);
        FigurenGrafik.zeichneStehend(g, PUNKT_X[auswahl], PUNKT_Y[auswahl] - 38, 1.2, stand.figur);
    }

    /** Gold ist geschafft, Rot ist offen, Grau ist gesperrt. */
    private void zeichnePunkt(GraphicsContext g, int nr) {
        double x = PUNKT_X[nr];
        double y = PUNKT_Y[nr];
        String farbe = stand.istGeschafft(nr) ? "#ffc83d" : stand.istOffen(nr) ? "#e8405a" : "#9a93ad";
        g.setFill(Color.web("#2b2440"));
        g.fillOval(x - 38, y - 38, 76, 76);
        g.setFill(Color.web(farbe));
        g.fillOval(x - 33, y - 33, 66, 66);
        g.setFill(Color.web("#2b2440"));
        g.setFont(Font.font("SansSerif", FontWeight.BOLD, 20));
        g.fillText(Level.NAMEN[nr], x, y + 7);
        g.setFont(Font.font("SansSerif", FontWeight.BOLD, 16));
        g.fillText(stand.istOffen(nr) ? Bausteine.sterne(stand.sterne[nr]) : Texte.hole("karte.gesperrt"),
                x, y + 60);
    }
}
