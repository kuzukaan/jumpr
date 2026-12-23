package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Der Schlächter teleportiert die Figur mit Feuer in seine Arena. Dabei sagt er nichts. */
public class SzeneFeuer extends Szene {

    private static final double BODEN = 450;

    /** true: Das Feuer steigt. false: Die Figur ist in der Arena und das Feuer sinkt wieder. */
    private final boolean abreise;

    public SzeneFeuer(boolean abreise) {
        super(abreise ? 2 : 0.8);
        this.abreise = abreise;
    }

    @Override
    protected void zeichneBild(GraphicsContext g, double spielerX) {
        if (!abreise) {
            zeichneFeuerwand(g, 1 - zeit / dauer);
            return;
        }
        // Zuerst eine Feuersäule mit dem Schlächter, dann eine um die Figur, dann brennt das ganze Bild
        double x = spielerX < 550 ? spielerX + 110 : spielerX - 190;
        double hoehe = Math.min(1, zeit / 0.4);
        zeichneSaeule(g, x + 52, 95, 260 * hoehe, zeit);
        if (hoehe == 1) {
            MonsterGrafik.zeichneSchlaechter(g, x, BODEN - 124, x < spielerX, true, true);
        }
        if (zeit > 0.6) {
            zeichneSaeule(g, spielerX + 17, 48, 190 * Math.min(1, (zeit - 0.6) / 0.4), zeit);
        }
        if (zeit > 1) {
            zeichneFeuerwand(g, zeit - 1);
        }
    }

    /** Drei Flammen übereinander: außen rot, innen gelb. */
    static void zeichneSaeule(GraphicsContext g, double mitte, double breite, double hoehe, double zeit) {
        String[] farben = {"#d9340f", "#ff7a1a", "#ffd23f"};
        for (int i = 0; i < farben.length; i++) {
            double b = breite * (1 - i * 0.28);
            double h = hoehe * (1 - i * 0.22);
            double wackeln = Math.sin(zeit * 20 + i * 2) * 10;
            Grafik.zeichneFlaeche(g, Color.web(farben[i], 0.6), mitte - b, BODEN, mitte - b * 0.8, BODEN - h * 0.5,
                    mitte - b * 0.45, BODEN - h * 0.4, mitte + wackeln, BODEN - h,
                    mitte + b * 0.4, BODEN - h * 0.45, mitte + b * 0.8, BODEN - h * 0.6, mitte + b, BODEN);
        }
    }

    /** anteil 0 heißt kein Feuer, bei 1 ist das ganze Bild voll. */
    private void zeichneFeuerwand(GraphicsContext g, double anteil) {
        String[] farben = {"#b3240c", "#f2600f", "#ffb52e"};
        for (int i = 0; i < farben.length; i++) {
            g.setFill(Color.web(farben[i]));
            // Jede Farbe beginnt etwas tiefer als die vorige
            double oben = Main.HOEHE - anteil * (Main.HOEHE + 330) + i * 95;
            g.fillRect(0, oben, Main.BREITE, Math.max(0, Main.HOEHE - oben));
            for (int x = 0; x < Main.BREITE; x += 80) {
                double spitze = 60 + 35 * Math.sin(zeit * 12 + x + i);
                Grafik.zeichneFlaeche(g, Color.web(farben[i]), x, oben + 1, x + 40, oben - spitze, x + 80, oben + 1);
            }
        }
    }
}
