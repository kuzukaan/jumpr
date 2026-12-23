package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Nach dem Sieg in der Arena schwebt der Engel Inarius herab und schickt die Figur in die nächste Welt. */
public class SzeneInarius extends Szene {

    public SzeneInarius(String schluessel) {
        super(4.5, schluessel);
    }

    @Override
    protected void zeichneBild(GraphicsContext g, double spielerX) {
        // Steht die Figur rechts, kommt er links daneben
        double mitte = spielerX > 560 ? spielerX - 190 : 730;
        Grafik.zeichneFlaeche(g, Color.web("#fff3c4", 0.35 * kommt()), mitte - 40, 0, mitte + 40, 0, mitte + 130, 450, mitte - 130, 450);
        EngelGrafik.zeichneInarius(g, mitte, -260 + kommt() * 660 + Math.sin(zeit * 2) * 6, nr * dauer + zeit);
        // Am Ende teleportiert er die Figur: Alles wird weiß
        g.setFill(Color.web("#fffbe8", 1 - geht()));
        g.fillRect(0, 0, Main.BREITE, Main.HOEHE);
    }
}
