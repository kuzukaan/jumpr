package jumpr;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javafx.geometry.Pos;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/** Screen S8: das beste Ergebnis von jedem Spielstand. */
public class HighscoreScreen {

    private final Main main;
    private final Runnable zurueck;

    public HighscoreScreen(Main main, Runnable zurueck) {
        this.main = main;
        this.zurueck = zurueck;
    }

    public void zeige() {
        GridPane tabelle = new GridPane(50, 14);
        tabelle.setAlignment(Pos.CENTER);
        zeile(tabelle, 0, Stil.UEBERSCHRIFT, Texte.hole("highscore.rang"), Texte.hole("highscore.name"),
                Texte.hole("highscore.slot"), Texte.hole("punkte"), Texte.hole("highscore.erreicht"));

        List<Integer> slots = sortiert(main.getSpeicher());
        for (int i = 0; i < slots.size(); i++) {
            Spielstand stand = main.getSpeicher().staende[slots.get(i)];
            String slot = "Slot " + (slots.get(i) + 1);
            if (stand == null) {
                zeile(tabelle, i + 1, Stil.NORMAL, "" + (i + 1), Texte.hole("highscore.frei"), slot, "–", "–");
            } else {
                zeile(tabelle, i + 1, Stil.NORMAL, "" + (i + 1), stand.name, slot, "" + stand.highscore,
                        Texte.hole("welt") + " " + Level.NAMEN[stand.letztesLevel()]);
            }
        }

        Menue menue = new Menue(nr -> zurueck.run(), "zurueck");
        VBox karte = new VBox(26, Bausteine.text(Texte.hole("menue.highscores"), Stil.TITEL), tabelle,
                Bausteine.text(Texte.hole("highscore.hinweis"), Stil.HINWEIS), menue);
        karte.setAlignment(Pos.CENTER);
        karte.setStyle(Stil.KARTE);
        karte.setMaxSize(760, 400);
        main.zeige(new StackPane(Hintergrund.erstelleFuerMenue(), karte), taste -> {
            if (taste == KeyCode.ESCAPE) {
                zurueck.run();
            } else {
                menue.taste(taste);
            }
        });
    }

    private void zeile(GridPane tabelle, int zeile, String stil, String... spalten) {
        for (int i = 0; i < spalten.length; i++) {
            tabelle.add(Bausteine.text(spalten[i], stil), i, zeile);
        }
    }

    /** Die Nummern der Slots, bester Highscore zuerst, freie Slots am Ende. */
    private static List<Integer> sortiert(Speicher speicher) {
        List<Integer> slots = new ArrayList<>(List.of(0, 1, 2));
        slots.sort(Comparator.comparingInt(slot ->
                speicher.staende[slot] == null ? 1 : -speicher.staende[slot].highscore));
        return slots;
    }

    public static int platz(Speicher speicher, Spielstand stand) {
        int platz = 1;
        for (Spielstand anderer : speicher.staende) {
            if (anderer != null && anderer.highscore > stand.highscore) {
                platz++;
            }
        }
        return platz;
    }
}
