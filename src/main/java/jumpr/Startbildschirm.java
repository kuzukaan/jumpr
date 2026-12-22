package jumpr;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/** Screen S1: Logo und Hauptmenü, bedient mit Pfeiltasten und Enter. */
public class Startbildschirm {

    private static final String[] MENUE =
            {"Neues Spiel", "Fortsetzen", "Highscores", "Optionen", "Beenden"};

    private final Main main;
    private final Label[] punkte = new Label[MENUE.length];
    private final Label hinweis = new Label("↑ ↓ auswählen · Enter bestätigen");
    private int auswahl = 0;

    public Startbildschirm(Main main) {
        this.main = main;
    }

    public Scene erstelleScene() {
        Label logo = new Label("JUMPR");
        logo.setStyle("-fx-font-size: 90px; -fx-font-weight: bold; -fx-text-fill: white;"
                + "-fx-effect: dropshadow(gaussian, #2b2440, 6, 0.8, 0, 5);");

        VBox box = new VBox(10, logo);
        box.setAlignment(Pos.CENTER);

        for (int i = 0; i < MENUE.length; i++) {
            punkte[i] = new Label(MENUE[i]);
            punkte[i].setPrefWidth(260);
            punkte[i].setAlignment(Pos.CENTER);
            box.getChildren().add(punkte[i]);
        }
        box.getChildren().add(hinweis);
        zeigeAuswahl();

        Scene scene = new Scene(new StackPane(erstelleHintergrund(), box), Main.BREITE, Main.HOEHE);
        scene.setOnKeyPressed(e -> tasteGedrueckt(e.getCode()));
        return scene;
    }

    /** Dieselbe Landschaft wie im Spiel, mit Figur und Gegner. */
    private Canvas erstelleHintergrund() {
        Canvas canvas = new Canvas(Main.BREITE, Main.HOEHE);
        GraphicsContext g = canvas.getGraphicsContext2D();
        Grafik.zeichneHintergrund(g, 0);
        int boden = Main.HOEHE - Level.BLOCK;
        for (int x = 0; x < Main.BREITE; x += Level.BLOCK) {
            Grafik.zeichneBlock(g, x, boden, true);
        }
        Grafik.zeichneSpieler(g, 150, boden - 40, true);
        Grafik.zeichneGegner(g, 780, boden - 28);
        return canvas;
    }

    private void tasteGedrueckt(KeyCode taste) {
        if (taste == KeyCode.UP && auswahl > 0) {
            auswahl--;
        } else if (taste == KeyCode.DOWN && auswahl < MENUE.length - 1) {
            auswahl++;
        } else if (taste == KeyCode.ENTER) {
            fuehreAus();
        }
        zeigeAuswahl();
    }

    private void fuehreAus() {
        switch (MENUE[auswahl]) {
            case "Neues Spiel" -> main.starteLevel("1-1");
            case "Beenden" -> main.beenden();
            default -> hinweis.setText(MENUE[auswahl] + " gibt es noch nicht.");
        }
    }

    /** Färbt den ausgewählten Menüpunkt rot und alle anderen weiß. */
    private void zeigeAuswahl() {
        for (int i = 0; i < punkte.length; i++) {
            String farben = (i == auswahl)
                    ? "-fx-background-color: #e8405a; -fx-text-fill: white;"
                    : "-fx-background-color: white; -fx-text-fill: #2b2440;";
            punkte[i].setStyle(farben + "-fx-font-size: 20px; -fx-padding: 8px; -fx-background-radius: 12px;");
        }
    }
}
