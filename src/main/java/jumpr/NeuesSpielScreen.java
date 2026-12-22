package jumpr;

import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/** Screen S2: Name, Figur und Spielstand wählen. */
public class NeuesSpielScreen {

    private static final int MAX_NAME = 8;

    private final Main main;
    private final Speicher speicher;
    private final TextField name = new TextField();
    private final Canvas figuren = new Canvas(376, 110);
    private final Label warnung = Bausteine.text("", Stil.WARNUNG);
    private int figur = 0;
    private int slot = 0;

    public NeuesSpielScreen(Main main) {
        this.main = main;
        this.speicher = main.getSpeicher();
    }

    public void zeige() {
        name.setStyle(Stil.EINGABE);
        name.setPromptText(Texte.hole("neu.beispiel"));
        // Der Name darf höchstens 8 Zeichen haben
        name.textProperty().addListener((feld, alt, neu) -> {
            if (neu.length() > MAX_NAME) {
                name.setText(alt);
            }
        });

        Button links = Bausteine.knopf("neu.links", () -> waehleFigur(-1));
        Button rechts = Bausteine.knopf("neu.rechts", () -> waehleFigur(1));
        HBox auswahl = new HBox(10, links, figuren, rechts);
        auswahl.setAlignment(Pos.CENTER_LEFT);
        waehleFigur(0);

        VBox linkeSeite = new VBox(12, Bausteine.text(Texte.hole("neu.name"), Stil.UEBERSCHRIFT), name,
                Bausteine.text(Texte.hole("neu.figur"), Stil.UEBERSCHRIFT), auswahl);
        VBox rechteSeite = erstelleSlots();
        linkeSeite.setPrefWidth(490);
        rechteSeite.setPrefWidth(320);

        Button los = Bausteine.knopf("neu.los", this::starte);
        // Der Knopf geht erst, wenn ein Name dasteht
        los.disableProperty().bind(Bindings.createBooleanBinding(
                () -> name.getText().isBlank(), name.textProperty()));
        los.setDefaultButton(true);
        HBox knoepfe = new HBox(12, Bausteine.knopf("zurueck", main::zeigeStartbildschirm), los);
        knoepfe.setAlignment(Pos.CENTER_RIGHT);

        VBox karte = new VBox(16, Bausteine.text(Texte.hole("neu.titel"), Stil.TITEL),
                new HBox(30, linkeSeite, rechteSeite), knoepfe);
        karte.setStyle(Stil.KARTE);
        karte.setMaxSize(890, 390);
        StackPane.setMargin(karte, new Insets(0, 0, 20, 0));
        main.zeige(new StackPane(Hintergrund.erstelleFuerMenue(), karte), this::taste);
        name.requestFocus();
    }

    private VBox erstelleSlots() {
        VBox box = new VBox(12, Bausteine.text(Texte.hole("neu.slot"), Stil.UEBERSCHRIFT));
        ToggleGroup gruppe = new ToggleGroup();
        RadioButton erster = null;
        for (int i = 0; i < Speicher.SLOTS; i++) {
            int nr = i;
            RadioButton knopf = new RadioButton(beschreibe(i));
            knopf.setStyle(Stil.EINGABE);
            knopf.setToggleGroup(gruppe);
            knopf.setOnAction(e -> waehleSlot(nr));
            box.getChildren().add(knopf);
            // Am Anfang ist der erste freie Slot gewählt
            if (erster == null && speicher.staende[i] == null) {
                erster = knopf;
                slot = i;
            }
        }
        if (erster == null) {
            erster = (RadioButton) gruppe.getToggles().get(0);
        }
        erster.setSelected(true);
        waehleSlot(slot);
        box.getChildren().add(warnung);
        return box;
    }

    private String beschreibe(int nr) {
        Spielstand stand = speicher.staende[nr];
        if (stand == null) {
            return "Slot " + (nr + 1) + "\n" + Texte.hole("neu.leer");
        }
        return "Slot " + (nr + 1) + " · " + stand.name + "\n" + Texte.hole("welt") + " "
                + Level.NAMEN[stand.letztesLevel()] + " · " + stand.allePunkte() + " " + Texte.hole("punkte");
    }

    private void waehleSlot(int nr) {
        slot = nr;
        warnung.setText(speicher.staende[nr] == null ? "" : Texte.hole("neu.warnung"));
    }

    private void waehleFigur(int richtung) {
        figur = Math.floorMod(figur + richtung, FigurenGrafik.FIGUREN);
        GraphicsContext g = figuren.getGraphicsContext2D();
        g.clearRect(0, 0, 376, 110);
        for (int i = 0; i < FigurenGrafik.FIGUREN; i++) {
            FigurenGrafik.zeichneAuswahl(g, i * 76, 2, i, i == figur);
        }
    }

    private void taste(KeyCode taste) {
        if (taste == KeyCode.ESCAPE) {
            main.zeigeStartbildschirm();
        }
    }

    private void starte() {
        speicher.staende[slot] = new Spielstand(name.getText().trim(), figur);
        speicher.slot = slot;
        speicher.speichere();
        main.zeigeWeltkarte();
    }
}
