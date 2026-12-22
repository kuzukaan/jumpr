package jumpr;

import javafx.geometry.Pos;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/** Screen S7: alle Leben sind weg. */
public class GameOverScreen {

    private final Main main;
    private final int nr;
    private final boolean neuerHighscore;

    public GameOverScreen(Main main, int nr) {
        this.main = main;
        this.nr = nr;
        // Der Highscore wird automatisch gespeichert, danach gibt es wieder volle Leben
        neuerHighscore = main.getStand().aktualisiereHighscore();
        main.getStand().leben = Spielstand.START_LEBEN;
        main.getSpeicher().speichere();
    }

    public void zeige() {
        Spielstand stand = main.getStand();
        String ergebnis = stand.name + " · " + Texte.hole("welt") + " " + Level.NAMEN[nr] + " · "
                + stand.allePunkte() + " " + Texte.hole("punkte");
        String highscore = neuerHighscore
                ? Texte.hole("ende.neu") + " " + HighscoreScreen.platz(main.getSpeicher(), stand) + "!"
                : Texte.hole("ende.alt") + " " + stand.highscore;

        Menue menue = new Menue(this::ausgewaehlt, "ende.nochmal", "menue.highscores", "hauptmenue");
        VBox karte = new VBox(16, Bausteine.text("GAME OVER", Stil.TITEL), Bausteine.text(ergebnis, Stil.NORMAL),
                Bausteine.text(highscore, Stil.UEBERSCHRIFT), menue);
        karte.setAlignment(Pos.CENTER);
        karte.setStyle(Stil.KARTE);
        karte.setMaxSize(520, 380);
        main.zeige(new StackPane(Hintergrund.erstelleFuerMenue(), karte), menue::taste);
    }

    private void ausgewaehlt(int punkt) {
        switch (punkt) {
            case 0 -> main.starteLevel(nr);
            case 1 -> main.zeigeHighscores(this::zeige);
            default -> main.zeigeStartbildschirm();
        }
    }
}
