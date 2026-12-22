package jumpr;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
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
        logo.setStyle("-fx-font-size: 80px; -fx-font-weight: bold;");

        VBox box = new VBox(10, logo);
        box.setAlignment(Pos.CENTER);
        box.setStyle("-fx-background-color: #bfe3f5;");

        for (int i = 0; i < MENUE.length; i++) {
            punkte[i] = new Label(MENUE[i]);
            punkte[i].setPrefWidth(260);
            punkte[i].setAlignment(Pos.CENTER);
            box.getChildren().add(punkte[i]);
        }
        box.getChildren().add(hinweis);
        zeigeAuswahl();

        Scene scene = new Scene(box, Main.BREITE, Main.HOEHE);
        scene.setOnKeyPressed(e -> tasteGedrueckt(e.getCode()));
        return scene;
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

    /** Färbt den ausgewählten Menüpunkt dunkel und alle anderen weiß. */
    private void zeigeAuswahl() {
        for (int i = 0; i < punkte.length; i++) {
            String farben = (i == auswahl)
                    ? "-fx-background-color: #2b2b2b; -fx-text-fill: white;"
                    : "-fx-background-color: white; -fx-text-fill: #2b2b2b;";
            punkte[i].setStyle(farben + "-fx-font-size: 20px; -fx-padding: 8px;");
        }
    }
}
