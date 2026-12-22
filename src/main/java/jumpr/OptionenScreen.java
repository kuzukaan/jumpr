package jumpr;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/** Screen S9: Lautstärke, Vollbild, Sprache und die Tastenbelegung. */
public class OptionenScreen {

    private final Main main;
    private final Einstellungen einstellungen;
    private final Runnable zurueck;
    private final Slider musik = new Slider(0, 100, 0);
    private final Slider effekte = new Slider(0, 100, 0);
    private final CheckBox vollbild = new CheckBox();
    private final ChoiceBox<String> sprache = new ChoiceBox<>();

    public OptionenScreen(Main main, Runnable zurueck) {
        this.main = main;
        this.einstellungen = main.getSpeicher().einstellungen;
        this.zurueck = zurueck;
    }

    public void zeige() {
        sprache.setStyle(Stil.EINGABE);
        sprache.getItems().setAll("Deutsch", "English");
        zeigeWerte();

        GridPane werte = new GridPane(16, 18);
        werte.addRow(0, Bausteine.text(Texte.hole("optionen.musik"), Stil.NORMAL), musik, prozent(musik));
        werte.addRow(1, Bausteine.text(Texte.hole("optionen.effekte"), Stil.NORMAL), effekte, prozent(effekte));
        werte.addRow(2, Bausteine.text(Texte.hole("optionen.vollbild"), Stil.NORMAL), vollbild);
        werte.addRow(3, Bausteine.text(Texte.hole("optionen.sprache"), Stil.NORMAL), sprache);

        GridPane tasten = new GridPane(24, 12);
        tasten.addRow(0, Bausteine.text(Texte.hole("optionen.steuerung"), Stil.UEBERSCHRIFT));
        for (int i = 0; i < Steuerung.BELEGUNG.length; i++) {
            tasten.addRow(i + 1, Bausteine.text(Texte.hole(Steuerung.BELEGUNG[i][0]), Stil.NORMAL),
                    Bausteine.text(Texte.hole(Steuerung.BELEGUNG[i][1]), Stil.TASTE));
        }

        Button standard = Bausteine.knopf("optionen.standard", () -> {
            einstellungen.setzeStandard();
            zeigeWerte();
        });
        HBox knoepfe = new HBox(12, standard, Bausteine.knopf("optionen.speichern", this::speichere));
        knoepfe.setAlignment(Pos.CENTER_RIGHT);

        VBox karte = new VBox(22, Bausteine.text(Texte.hole("menue.optionen"), Stil.TITEL),
                new HBox(50, werte, tasten), knoepfe);
        karte.setStyle(Stil.KARTE);
        karte.setMaxSize(880, 380);
        main.zeige(new StackPane(Hintergrund.erstelleFuerMenue(), karte), taste -> {
            if (taste == KeyCode.ESCAPE) {
                speichere();
            }
        });
    }

    private void zeigeWerte() {
        musik.setValue(einstellungen.musik);
        effekte.setValue(einstellungen.effekte);
        vollbild.setSelected(einstellungen.vollbild);
        sprache.getSelectionModel().select(einstellungen.sprache.equals("de") ? 0 : 1);
    }

    /** Ein Text, der immer den aktuellen Wert vom Slider zeigt. */
    private Label prozent(Slider slider) {
        Label label = Bausteine.text("", Stil.NORMAL);
        label.setMinWidth(60);
        label.textProperty().bind(slider.valueProperty().asString("%.0f %%"));
        return label;
    }

    private void speichere() {
        einstellungen.musik = (int) Math.round(musik.getValue());
        einstellungen.effekte = (int) Math.round(effekte.getValue());
        einstellungen.vollbild = vollbild.isSelected();
        einstellungen.sprache = sprache.getSelectionModel().getSelectedIndex() == 0 ? "de" : "en";
        main.getSpeicher().speichere();
        main.wendeEinstellungenAn();
        main.getTon().starteMusik();
        zurueck.run();
    }
}
