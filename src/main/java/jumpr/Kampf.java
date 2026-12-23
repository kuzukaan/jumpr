package jumpr;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javafx.scene.canvas.GraphicsContext;

/** Der Kampf: Angriffe der Figur, Berührungen mit Gegnern und alle Geschosse. */
public class Kampf {

    /** So viele Pixel stößt das Samurai-Schwert einen Gegner zurück. */
    private static final double RUECKSTOSS = 130;
    /** So weit entfernt darf ein Ziel für die Energiewelle sein. */
    private static final double ZIELWEITE = 550;

    private final Spieler spieler;
    private final Ton ton;
    private final List<Geschoss> geschosse = new ArrayList<>();
    private boolean verloren = false;

    public Kampf(Spieler spieler, Ton ton) {
        this.spieler = spieler;
        this.ton = ton;
    }

    public void pruefeAngriff(Steuerung steuerung, Level level) {
        if (!spieler.greiftAn(steuerung)) {
            return;
        }
        boolean mitSchwert = spieler.getWaffe().istSchwert() && !spieler.istSuper();
        if (mitSchwert) {
            schlageZu(level);
        }
        // Auf Gundi geht beides gleichzeitig: Die Figur schlägt zu und er spuckt Säure
        if (!mitSchwert || spieler.reitet()) {
            geschosse.add(spieler.erstelleGeschoss(sucheZiel(level)));
            ton.spiele(schussTon());
        }
    }

    private void schlageZu(Level level) {
        ton.spiele("schwert");
        for (Gegner gegner : level.getGegner()) {
            if (gegner.istAktiv() && spieler.erreicht(gegner)) {
                triff(gegner, spieler.getWaffe().schaden);
                if (spieler.getWaffe() == Waffe.SAMURAISCHWERT) {
                    // Der Schlag ist so stark, dass der Gegner nach hinten rutscht
                    gegner.bewegeX(gegner.x > spieler.x ? RUECKSTOSS : -RUECKSTOSS, level);
                }
            }
        }
    }

    private String schussTon() {
        if (spieler.istSuper()) {
            return "welle";
        }
        if (spieler.reitet()) {
            return "saeure";
        }
        return spieler.getWaffe() == Waffe.REVOLVER ? "schuss" : "rakete";
    }

    /** Das nächste Monster, zu dem die Figur schaut, oder null. */
    private Gegner sucheZiel(Level level) {
        Gegner ziel = null;
        double kleinster = ZIELWEITE;
        for (Gegner gegner : level.getGegner()) {
            double abstand = Math.hypot(gegner.x - spieler.x, gegner.y - spieler.y);
            if (abstand < kleinster && spieler.schautZu(gegner)) {
                ziel = gegner;
                kleinster = abstand;
            }
        }
        return ziel;
    }

    public void pruefeGegner(Level level, double zeit) {
        for (Gegner gegner : level.getGegner()) {
            gegner.bewege(level, spieler, zeit);
            Geschoss neu = gegner.schiesse(spieler);
            if (neu != null) {
                geschosse.add(neu);
                ton.spiele(gegner instanceof Boss ? "feuer" : "wurf");
            }
            if (gegner.trifftMitWaffe(spieler)) {
                verletzeSpieler();
            }
            if (gegner.istAktiv() && gegner.beruehrt(spieler)) {
                beruehre(gegner);
            }
        }
    }

    /** Wer von oben kommt oder Superkraft hat, trifft das Monster. Sonst trifft es die Figur. */
    private void beruehre(Gegner gegner) {
        boolean boss = gegner instanceof Boss;
        if (spieler.istSuper()) {
            triff(gegner, boss ? 1 : 2);
        } else if (spieler.springtAuf(gegner)) {
            // Gundi ist so schwer, dass ein Sprung normalen Monstern doppelt schadet
            triff(gegner, spieler.reitet() && !boss ? 2 : 1);
            spieler.pralleAb();
        } else {
            verletzeSpieler();
        }
    }

    public void pruefeGeschosse(Level level, double zeit) {
        // Mit dem Iterator darf man während der Schleife löschen
        Iterator<Geschoss> liste = geschosse.iterator();
        while (liste.hasNext()) {
            Geschoss geschoss = liste.next();
            geschoss.bewege(zeit);
            if (geschoss.istWeg(level) || trifftEtwas(geschoss, level)) {
                liste.remove();
            }
        }
    }

    private boolean trifftEtwas(Geschoss geschoss, Level level) {
        if (geschoss.istVomGegner()) {
            if (geschoss.beruehrt(spieler)) {
                verletzeSpieler();
                return true;
            }
            return false;
        }
        for (Gegner gegner : level.getGegner()) {
            if (gegner.istAktiv() && geschoss.beruehrt(gegner)) {
                triff(gegner, geschoss.getSchaden(gegner));
                return true;
            }
        }
        return false;
    }

    private void triff(Gegner gegner, int schaden) {
        gegner.wirdGetroffen(schaden);
        ton.spiele("treffer");
    }

    public void verletzeSpieler() {
        if (spieler.wirdGetroffen()) {
            verloren = true;
        }
    }

    /** Hat ein Treffer die Figur ein Leben gekostet? */
    public boolean istVerloren() {
        return verloren;
    }

    public void loescheGeschosse() {
        geschosse.clear();
    }

    public void zeichneGeschosse(GraphicsContext g) {
        geschosse.forEach(s -> s.zeichne(g));
    }
}
