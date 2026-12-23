package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Entscheidet, wann im Bosskampf eine Waffe vom Himmel fällt und wer sie nehmen darf. */
public class Waffenlager {

    /** Nach so vielen Sekunden fällt das Götterschwert. */
    private static final double SCHWERT_NACH = 4;

    private final Spieler spieler;
    private final Ton ton;
    /** Sekunden seit dem Anfang vom Level oder von der Arena. */
    private double kampfzeit = 0;

    public Waffenlager(Spieler spieler, Ton ton) {
        this.spieler = spieler;
        this.ton = ton;
    }

    public void beginneKampf() {
        kampfzeit = 0;
    }

    public void pruefeKisten(Level level, double zeit) {
        kampfzeit += zeit;
        for (Kiste kiste : level.getKisten()) {
            if (!istDa(kiste, level)) {
                continue;
            }
            kiste.bewege(level, zeit);
            if (kiste.beruehrt(spieler)) {
                spieler.setWaffe(kiste.getWaffe());
                ton.spiele("extra");
            }
        }
    }

    /** Wann kann man diese Waffe nehmen? */
    private boolean istDa(Kiste kiste, Level level) {
        Boss boss = level.getBoss();
        Waffe waffe = spieler.getWaffe();
        if (boss == null) {
            return false;
        }
        return switch (kiste.getWaffe()) {
            // Das Götterschwert kommt am Anfang vom Kampf und ersetzt jede andere Waffe
            case GOETTERSCHWERT -> kampfzeit > SCHWERT_NACH && waffe != Waffe.GOETTERSCHWERT;
            // Revolver und Samurai-Schwert fallen, sobald der Kampf beginnt
            case REVOLVER -> boss.sieht(spieler) && waffe != Waffe.REVOLVER
                    && waffe != Waffe.BAZOOKA && waffe != Waffe.GOETTERSCHWERT;
            case SAMURAISCHWERT -> boss.sieht(spieler) && waffe != Waffe.SAMURAISCHWERT
                    && waffe != Waffe.GOETTERSCHWERT;
            // Die Kisten fallen bei der Hälfte vom Leben, man darf nur eine nehmen
            default -> boss.istWuetend() && waffe == Waffe.KEINE;
        };
    }

    /** Die Waffe, die man gerade nehmen kann, oder KEINE. */
    public Waffe getAngebot(Level level) {
        for (Kiste kiste : level.getKisten()) {
            if (istDa(kiste, level)) {
                return kiste.getWaffe();
            }
        }
        return Waffe.KEINE;
    }

    public void zeichne(GraphicsContext g, Level level) {
        for (Kiste kiste : level.getKisten()) {
            if (istDa(kiste, level)) {
                kiste.zeichne(g);
            }
        }
    }
}
