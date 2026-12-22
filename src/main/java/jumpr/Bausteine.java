package jumpr;

import javafx.scene.control.Button;
import javafx.scene.control.Label;

/** Kleine Helfer, damit nicht jeder Screen dasselbe neu schreibt. */
public class Bausteine {

    /** Ein Text mit einem Stil aus stil.css. */
    public static Label text(String text, String stil) {
        Label label = new Label(text);
        label.getStyleClass().add(stil);
        return label;
    }

    public static Button knopf(String schluessel, Runnable aktion) {
        Button knopf = new Button(Texte.hole(schluessel));
        knopf.getStyleClass().add("knopf");
        knopf.setOnAction(e -> aktion.run());
        return knopf;
    }

    /** Zum Beispiel 2 von 3 Sternen: ★★☆ */
    public static String sterne(int anzahl) {
        return "★".repeat(anzahl) + "☆".repeat(3 - anzahl);
    }
}
