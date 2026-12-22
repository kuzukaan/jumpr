package jumpr;

import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/** Screen S1: Logo und Hauptmenü. */
public class Startbildschirm {

    private final Main main;
    private final Label hinweis = Bausteine.text(Texte.hole("menue.hinweis"), Stil.HINWEIS);

    public Startbildschirm(Main main) {
        this.main = main;
    }

    public void zeige() {
        Canvas hintergrund = Hintergrund.erstelleFuerMenue();
        int boden = Main.HOEHE - Level.BLOCK;
        GraphicsContext g = hintergrund.getGraphicsContext2D();
        for (int i = 0; i < FigurenGrafik.FIGUREN; i++) {
            FigurenGrafik.zeichneStehend(g, 50 + i * 62, boden, 1.8, i);
        }
        MonsterGrafik.zeichneGolem(g, 730, boden - 64, false, false);
        MonsterGrafik.zeichneZyklop(g, 840, boden - 56, false, 35);
        MonsterGrafik.zeichneFlugauge(g, 850, 300, false, 0);

        Menue menue = new Menue(this::ausgewaehlt,
                "menue.neu", "menue.fortsetzen", "menue.highscores", "menue.optionen", "menue.beenden");
        VBox box = new VBox(10, Bausteine.text("JUMPR", Stil.LOGO), menue, hinweis);
        box.setAlignment(Pos.CENTER);
        main.zeige(new StackPane(hintergrund, box), menue::taste);
    }

    private void ausgewaehlt(int nr) {
        switch (nr) {
            case 0 -> main.zeigeNeuesSpiel();
            case 1 -> setzeFort();
            case 2 -> main.zeigeHighscores(main::zeigeStartbildschirm);
            case 3 -> main.zeigeOptionen(main::zeigeStartbildschirm);
            default -> main.beenden();
        }
    }

    private void setzeFort() {
        if (main.getSpeicher().slot >= 0) {
            main.zeigeWeltkarte();
        } else {
            hinweis.setText(Texte.hole("menue.kein_stand"));
        }
    }
}
