package jumpr;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javafx.scene.canvas.GraphicsContext;

/** Die Spielregeln für einen Versuch in einem Level. */
public class Spiel {

    public enum Status { LAEUFT, SOHN_BESIEGT, SCHLAECHTER_BESIEGT, GEWONNEN, VERLOREN }

    public static final int ZEITLIMIT = 300;
    private static final int ZEIT_FUER_STERN = 150;

    private Level level;
    private final Spieler spieler;
    private final Ton ton;
    private final List<Extra> extras = new ArrayList<>();
    private final List<Geschoss> geschosse = new ArrayList<>();
    private final int alleMuenzen;
    private Status status = Status.LAEUFT;
    private double restzeit = ZEITLIMIT;
    private int muenzen = 0;
    private int besiegte = 0;

    public Spiel(Level level, int figur, Ton ton) {
        this.level = level;
        this.spieler = level.erstelleSpieler(figur);
        this.ton = ton;
        this.alleMuenzen = level.getMuenzen().size();
        if (level.getZieltor() != null) {
            // Das Tor ist zu, solange ein Boss lebt
            level.getZieltor().setOffen(getBoss() == null);
        }
    }

    /** Weiter in der Arena. Punkte, Zeit und Größe der Figur bleiben. */
    public void betreteArena() {
        level = new Level(Level.ARENA);
        level.setzeAnStart(spieler);
        level.getZieltor().setOffen(false);
        extras.clear();
        geschosse.clear();
        status = Status.LAEUFT;
    }

    /** Nach der Szene mit Inarius kann man zum Tor gehen. */
    public void spieleWeiter() {
        status = Status.LAEUFT;
    }

    /** Wird ca. 60 Mal pro Sekunde aufgerufen. */
    public void aktualisiere(Steuerung steuerung, double zeit) {
        restzeit -= zeit;
        for (Plattform p : level.getPlattformen()) {
            p.bewege(zeit);
        }
        if (spieler.bewege(steuerung, level, zeit)) {
            ton.spiele("sprung");
        }
        pruefeMuenzen();
        pruefeBloecke();
        pruefeExtras(zeit);
        pruefeHindernisse();
        pruefeAngriff(steuerung);
        pruefeGegner(zeit);
        pruefeKisten(zeit);
        pruefeGeschosse(zeit);
        // Alle besiegten Gegner verschwinden
        int vorher = level.getGegner().size();
        level.getGegner().removeIf(Gegner::istBesiegt);
        besiegte += vorher - level.getGegner().size();
        pruefeZiel();
        if (spieler.getY() > level.hoehe() || restzeit <= 0) {
            status = Status.VERLOREN;
        }
    }

    private void pruefeMuenzen() {
        // removeIf löscht alle Münzen, die berührt werden
        int vorher = level.getMuenzen().size();
        level.getMuenzen().removeIf(m -> m.beruehrt(spieler));
        int gesammelt = vorher - level.getMuenzen().size();
        if (gesammelt > 0) {
            muenzen += gesammelt;
            ton.spiele("muenze");
        }
    }

    /** Bonusblöcke und Ziegel reagieren, wenn man von unten dagegen springt. */
    private void pruefeBloecke() {
        if (!spieler.kopfGestossen) {
            return;
        }
        int zeile = spieler.zeileOben() - 1;
        for (int spalte = spieler.spalteLinks(); spalte <= spieler.spalteRechts(); spalte++) {
            if (level.leereBonusblock(spalte, zeile)) {
                // Wer schon groß ist, bekommt einen Stern
                extras.add(new Extra(spalte * Level.BLOCK + 8, zeile * Level.BLOCK - 32, spieler.istGross()));
                ton.spiele("extra");
            } else if (spieler.istGross() && level.zerstoereZiegel(spalte, zeile)) {
                ton.spiele("treffer");
            }
        }
    }

    private void pruefeExtras(double zeit) {
        for (Extra extra : extras) {
            extra.bewege(level, zeit);
            if (extra.beruehrt(spieler)) {
                if (extra.istStern()) {
                    spieler.starteSuperkraft();
                    ton.spiele("super");
                } else {
                    spieler.werdeGross(level);
                    ton.spiele("trinken");
                }
            }
        }
        extras.removeIf(e -> e.beruehrt(spieler));
    }

    private void pruefeHindernisse() {
        for (Stacheln s : level.getStacheln()) {
            if (s.beruehrt(spieler)) {
                verletzeSpieler();
            }
        }
        for (Trampolin t : level.getTrampoline()) {
            if (t.beruehrt(spieler) && spieler.tempoY >= 0) {
                spieler.nimmTrampolin();
                ton.spiele("sprung");
            }
        }
    }

    private void pruefeAngriff(Steuerung steuerung) {
        if (!spieler.greiftAn(steuerung)) {
            return;
        }
        if (spieler.istSuper() || spieler.getWaffe() == Waffe.BAZOOKA) {
            geschosse.add(spieler.erstelleGeschoss(sucheZiel()));
            ton.spiele(spieler.istSuper() ? "welle" : "rakete");
        } else {
            ton.spiele("schwert");
            for (Gegner gegner : level.getGegner()) {
                if (gegner.istAktiv() && spieler.erreicht(gegner)) {
                    triff(gegner, Waffe.SCHWERTER.schaden);
                }
            }
        }
    }

    /** Das nächste Monster, zu dem die Figur schaut, oder null. */
    private Gegner sucheZiel() {
        Gegner ziel = null;
        double kleinster = 550;
        for (Gegner gegner : level.getGegner()) {
            double abstand = Math.hypot(gegner.x - spieler.x, gegner.y - spieler.y);
            if (abstand < kleinster && spieler.schautZu(gegner)) {
                ziel = gegner;
                kleinster = abstand;
            }
        }
        return ziel;
    }

    private void pruefeGegner(double zeit) {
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
            if (!gegner.istAktiv() || !gegner.beruehrt(spieler)) {
                continue;
            }
            if (spieler.istSuper()) {
                triff(gegner, gegner instanceof Boss ? 1 : 2);
            } else if (spieler.springtAuf(gegner)) {
                triff(gegner, 1);
                spieler.pralleAb();
            } else {
                verletzeSpieler();
            }
        }
    }

    /** Mit halbem Leben vom Schlächter fallen die Kisten herunter, man darf nur eine nehmen. */
    private void pruefeKisten(double zeit) {
        if (!sindKistenDa()) {
            return;
        }
        for (Kiste kiste : level.getKisten()) {
            kiste.bewege(level, zeit);
            if (kiste.beruehrt(spieler)) {
                spieler.setWaffe(kiste.getWaffe());
                ton.spiele("extra");
            }
        }
    }

    public boolean sindKistenDa() {
        Boss boss = getBoss();
        return boss != null && boss.istWuetend() && !level.getKisten().isEmpty()
                && spieler.getWaffe() == Waffe.KEINE;
    }

    private void pruefeGeschosse(double zeit) {
        // Mit dem Iterator darf man während der Schleife löschen
        Iterator<Geschoss> liste = geschosse.iterator();
        while (liste.hasNext()) {
            Geschoss geschoss = liste.next();
            geschoss.bewege(zeit);
            if (geschoss.istWeg(level) || trifftEtwas(geschoss)) {
                liste.remove();
            }
        }
    }

    private boolean trifftEtwas(Geschoss geschoss) {
        if (geschoss.istVomGegner()) {
            if (geschoss.beruehrt(spieler)) {
                verletzeSpieler();
                return true;
            }
            return false;
        }
        for (Gegner gegner : level.getGegner()) {
            if (gegner.istAktiv() && geschoss.beruehrt(gegner)) {
                // Ein Boss hält Energiewellen besser aus
                boolean schwach = gegner instanceof Boss && geschoss.istEnergiewelle();
                triff(gegner, schwach ? 1 : geschoss.getSchaden());
                return true;
            }
        }
        return false;
    }

    private void triff(Gegner gegner, int schaden) {
        gegner.wirdGetroffen(schaden);
        ton.spiele("treffer");
    }

    private void verletzeSpieler() {
        if (spieler.wirdGetroffen()) {
            status = Status.VERLOREN;
        }
    }

    /** Der Boss, oder null wenn es keinen gibt oder er besiegt ist. */
    public Boss getBoss() {
        for (Gegner gegner : level.getGegner()) {
            if (gegner instanceof Boss boss) {
                return boss;
            }
        }
        return null;
    }

    private void pruefeZiel() {
        if (getBoss() != null || status != Status.LAEUFT) {
            return;
        }
        Zieltor tor = level.getZieltor();
        if (tor == null) {
            // Ohne Tor geht es weiter, sobald der Sohn besiegt ist
            status = Status.SOHN_BESIEGT;
            return;
        }
        if (!tor.istOffen()) {
            // Der Schlächter ist gerade gefallen: Das Tor geht auf und Inarius kommt
            tor.setOffen(true);
            geschosse.clear();
            status = Status.SCHLAECHTER_BESIEGT;
            return;
        }
        if (spieler.beruehrt(tor)) {
            status = Status.GEWONNEN;
        }
    }

    public void zeichne(GraphicsContext g, double kameraX) {
        level.zeichne(g, kameraX);
        if (level.getZieltor() != null) {
            level.getZieltor().zeichne(g);
        }
        level.getStacheln().forEach(s -> s.zeichne(g));
        level.getTrampoline().forEach(t -> t.zeichne(g));
        level.getMuenzen().forEach(m -> m.zeichne(g));
        level.getPlattformen().forEach(p -> p.zeichne(g));
        extras.forEach(e -> e.zeichne(g));
        level.getGegner().forEach(e -> e.zeichne(g));
        if (sindKistenDa()) {
            level.getKisten().forEach(k -> k.zeichne(g));
        }
        spieler.zeichne(g);
        geschosse.forEach(s -> s.zeichne(g));
    }

    /** Punkte im Level, noch ohne Zeitbonus. */
    public int punkte() {
        return muenzen * 50 + besiegte * 100;
    }

    public int zeitbonus() {
        return getRestzeit() * 10;
    }

    public int gesamt() {
        return punkte() + zeitbonus();
    }

    /** Ein Stern fürs Ziel, einer für die Zeit, einer für alle Münzen. */
    public int sterne() {
        int sterne = 1;
        if (getRestzeit() >= ZEIT_FUER_STERN) {
            sterne++;
        }
        if (muenzen == alleMuenzen) {
            sterne++;
        }
        return sterne;
    }

    public Status getStatus() {
        return status;
    }

    public Spieler getSpieler() {
        return spieler;
    }

    public Level getLevel() {
        return level;
    }

    public int getRestzeit() {
        return (int) Math.ceil(Math.max(0, restzeit));
    }

    public int getMuenzen() {
        return muenzen;
    }

    public int getBesiegte() {
        return besiegte;
    }
}
