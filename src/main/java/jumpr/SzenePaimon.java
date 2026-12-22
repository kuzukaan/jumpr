package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Paimon, der Sohn vom Schlächter, fliegt auf seinem Höllenhund herein und beschimpft die Figur. */
public class SzenePaimon extends Szene {

    public SzenePaimon(String... texte) {
        super(3.5, "sohn.name", texte);
    }

    @Override
    protected void zeichneFigur(GraphicsContext g, double spielerX) {
        double x = 620;
        double y = -210 + Math.min(kommt(), geht()) * 400 + Math.sin(zeit * 3) * 8;
        g.save();
        g.translate(x, y + 42);
        g.scale(2.4, 2.4);
        MonsterGrafik.zeichneHoellenhund(g, 0, 0, false, zeit);
        g.restore();
        // Paimon sitzt oben drauf: Alles unter dem Rücken vom Hund wird abgeschnitten
        g.save();
        g.beginPath();
        g.rect(x, y - 60, 180, 124);
        g.clip();
        MonsterGrafik.zeichneSohn(g, x + 40, y - 4, false);
        g.restore();
    }
}
