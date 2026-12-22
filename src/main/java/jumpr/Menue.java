package jumpr;

import java.util.function.IntConsumer;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.VBox;

/** Eine Liste von Menüpunkten, bedient mit Pfeiltasten und Enter oder Maus. */
public class Menue extends VBox {

    private final IntConsumer aktion;
    private int auswahl = 0;

    /** Beim Bestätigen bekommt "aktion" die Nummer des Menüpunkts (ab 0). */
    public Menue(IntConsumer aktion, String... schluessel) {
        super(10);
        this.aktion = aktion;
        setAlignment(Pos.CENTER);
        for (int i = 0; i < schluessel.length; i++) {
            int nr = i;
            Label punkt = new Label(Texte.hole(schluessel[i]));
            punkt.getStyleClass().add("menuepunkt");
            punkt.setOnMouseClicked(e -> aktion.accept(nr));
            getChildren().add(punkt);
        }
        zeigeAuswahl();
    }

    public void taste(KeyCode taste) {
        if (taste == KeyCode.UP && auswahl > 0) {
            auswahl--;
        } else if (taste == KeyCode.DOWN && auswahl < getChildren().size() - 1) {
            auswahl++;
        } else if (taste == KeyCode.ENTER) {
            aktion.accept(auswahl);
        }
        zeigeAuswahl();
    }

    private void zeigeAuswahl() {
        for (int i = 0; i < getChildren().size(); i++) {
            getChildren().get(i).getStyleClass().remove("ausgewaehlt");
        }
        getChildren().get(auswahl).getStyleClass().add("ausgewaehlt");
    }
}
