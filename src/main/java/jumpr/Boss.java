package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Der Boss: läuft der Spielfigur nach, hüpft und braucht drei Treffer. */
public class Boss extends Gegner {

    private static final double SICHTWEITE = 450;

    private int leben = 3;
    private double schutzZeit = 0;
    private double zeitBisSprung = 2;

    public Boss(double x, double y) {
        super(x, y, 84, 70);
    }

    @Override
    public void bewege(Level level, Spieler spieler, double zeit) {
        falle(level, zeit);
        schutzZeit = Math.max(0, schutzZeit - zeit);
        if (Math.abs(spieler.getX() - x) > SICHTWEITE) {
            return;
        }

        // Mit jedem Treffer wird der Boss schneller
        double tempo = 80 + (3 - leben) * 35;
        double abstand = spieler.getX() + spieler.breite / 2 - (x + breite / 2);
        if (Math.abs(abstand) > 5) {
            bewegeX(Math.signum(abstand) * tempo * zeit, level);
        }

        zeitBisSprung -= zeit;
        if (zeitBisSprung <= 0 && aufBoden) {
            tempoY = -500;
            zeitBisSprung = 2;
        }
    }

    @Override
    public boolean wirdGetroffen() {
        leben--;
        schutzZeit = 1;
        return leben == 0;
    }

    @Override
    public boolean istAktiv() {
        return schutzZeit == 0;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        if ((int) (schutzZeit * 10) % 2 == 0) {
            Grafik.zeichneBoss(g, x, y, leben);
        }
    }
}
