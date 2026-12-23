package jumpr;

import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/** Screen S6: Punkteabrechnung und Sterne nach einem geschafften Level. */
public class ErgebnisScreen {

    private final Main main;
    private final int nr;
    private final Spiel spiel;
    private boolean naechsteWelt;

    public ErgebnisScreen(Main main, int nr, Spiel spiel) {
        this.main = main;
        this.nr = nr;
        this.spiel = spiel;
    }

    public void zeige() {
        Spielstand stand = main.getStand();
        stand.trageEin(nr, spiel);
        // Nach dem vierten Level ist die ganze Welt geschafft
        boolean letztes = nr % Level.LEVEL_PRO_WELT == Level.LEVEL_PRO_WELT - 1;
        naechsteWelt = letztes && nr < Level.NAMEN.length - 1;
        if (letztes) {
            // Das zählt für den Highscore wie ein Spielende
            stand.aktualisiereHighscore();
        }
        main.getSpeicher().speichere();

        GridPane tabelle = new GridPane(60, 10);
        tabelle.setAlignment(Pos.CENTER);
        zeile(tabelle, 0, Texte.hole("ergebnis.zeit"), spiel.getRestzeit() + " s × 10", spiel.zeitbonus());
        zeile(tabelle, 1, Texte.hole("muenzen"), spiel.getMuenzen() + " × 50", spiel.getMuenzen() * 50);
        zeile(tabelle, 2, Texte.hole("ergebnis.gegner"), spiel.getBesiegte() + " × 100", spiel.getBesiegte() * 100);
        zeile(tabelle, 3, Texte.hole("ergebnis.gesamt"), "", spiel.gesamt());

        Menue menue = new Menue(this::ausgewaehlt, naechsteWelt ? "ergebnis.naechste" : "ergebnis.weiter", "ergebnis.nochmal");
        String titel = letztes ? Texte.hole("welt") + " " + Level.NAMEN[nr].charAt(0) + " " + Texte.hole("ergebnis.titel")
                : "Level " + Level.NAMEN[nr] + " " + Texte.hole("ergebnis.titel");
        VBox karte = new VBox(18, Bausteine.text(titel, Stil.TITEL),
                Bausteine.text(Bausteine.sterne(spiel.sterne()), Stil.STERNE), tabelle, menue);
        karte.setAlignment(Pos.CENTER);
        karte.setStyle(Stil.KARTE);
        karte.setMaxSize(560, 440);
        main.zeige(new StackPane(Hintergrund.erstelleFuerMenue(), karte), menue::taste);
    }

    private void zeile(GridPane tabelle, int zeile, String was, String rechnung, int punkte) {
        String stil = zeile == 3 ? Stil.UEBERSCHRIFT : Stil.NORMAL;
        tabelle.addRow(zeile, Bausteine.text(was, stil), Bausteine.text(rechnung, stil),
                Bausteine.text("" + punkte, stil));
    }

    private void ausgewaehlt(int punkt) {
        if (punkt == 0 && naechsteWelt) {
            // Inarius hat die Figur schon in die nächste Welt teleportiert
            main.starteLevel(nr + 1);
        } else if (punkt == 0) {
            main.zeigeWeltkarte();
        } else {
            main.starteLevel(nr);
        }
    }
}
