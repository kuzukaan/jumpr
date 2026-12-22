package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Was aus dem Bonusblock kommt: ein Energydrink oder ein Stern. */
public class Extra extends Figur {

    private final boolean stern;
    private double tempoX = 80;

    public Extra(double x, double y, boolean stern) {
        super(x, y, 28, 32);
        this.stern = stern;
    }

    public void bewege(Level level, double zeit) {
        falle(level, zeit);
        if (bewegeX(tempoX * zeit, level)) {
            tempoX = -tempoX;
        }
        // Der Stern hüpft, der Energydrink rutscht
        if (stern && aufBoden) {
            tempoY = -480;
        }
    }

    public boolean istStern() {
        return stern;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        if (stern) {
            Grafik.zeichneStern(g, x, y);
        } else {
            Grafik.zeichneEnergydrink(g, x, y);
        }
    }
}
