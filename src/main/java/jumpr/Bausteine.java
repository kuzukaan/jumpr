package jumpr;

import javafx.scene.control.Button;
import javafx.scene.control.Label;

/** Kleine Helfer, damit nicht jeder Screen dasselbe neu schreibt. */
public class Bausteine {

    /** Ein Text mit einem Aussehen aus der Klasse Stil. */
    public static Label text(String text, String stil) {
        Label label = new Label(text);
        label.setStyle(stil);
        return label;
    }

    public static Button knopf(String schluessel, Runnable aktion) {
        Button knopf = new Button(Texte.hole(schluessel));
        knopf.setStyle(Stil.KNOPF);
        // Der Knopf wird dunkel, wenn er mit der Tastatur ausgewählt ist
        knopf.focusedProperty().addListener((feld, alt, fokus) ->
                knopf.setStyle(fokus ? Stil.KNOPF_FOKUS : Stil.KNOPF));
        knopf.setOnAction(e -> aktion.run());
        return knopf;
    }

    /** Zum Beispiel 2 von 3 Sternen: ★★☆ */
    public static String sterne(int anzahl) {
        return "★".repeat(anzahl) + "☆".repeat(3 - anzahl);
    }
}
