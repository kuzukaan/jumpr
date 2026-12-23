package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Am Anfang von 2-1 droht der Wüstenritter von seinem zweiköpfigen Wurm herunter. */
public class SzeneWeltenboss extends Szene {

    public SzeneWeltenboss() {
        super(4.5, "szene.2-1");
    }

    @Override
    protected void zeichneBild(GraphicsContext g, double spielerX) {
        double da = Math.min(kommt(), geht());
        g.save();
        // Er kommt aus dem Sand, deshalb ist unter dem Boden nichts zu sehen
        g.beginPath();
        g.rect(0, 0, Main.BREITE, 452);
        g.clip();
        g.translate(700, 450 + (1 - da) * 330);
        g.scale(1.25, 1.25);
        WuestenGrafik.zeichneWeltenboss(g, 0, 0, false, nr * dauer + zeit);
        g.restore();
        WuestenGrafik.zeichneStaub(g, 640, 450, da < 1 ? zeit : 0);
        WuestenGrafik.zeichneStaub(g, 760, 450, da < 1 ? zeit + 1 : 0);
    }
}
