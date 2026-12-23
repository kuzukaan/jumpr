package jumpr;

import java.util.ArrayList;
import java.util.List;
import javafx.scene.canvas.GraphicsContext;

/** Die Spielregeln für einen Versuch in einem Level. */
public class Spiel {

    public enum Status { LAEUFT, BOSS_BESIEGT, ZUR_ARENA, GEWONNEN, VERLOREN }

    public static final int ZEITLIMIT = 300;
    private static final int ZEIT_FUER_STERN = 150;

    private Level level;
    private final Spieler spieler;
    private final Ton ton;
    private final List<Extra> extras = new ArrayList<>();
    private final Kampf kampf;
    private final Waffenlager waffenlager;
    private final int alleMuenzen;
    private Status status = Status.LAEUFT;
    private double restzeit = ZEITLIMIT;
    private int muenzen = 0;
    private int besiegte = 0;
    /** Muss man in diesem Level zuerst einen Boss besiegen? */
    private boolean mitBoss;

    public Spiel(Level level, int figur, Ton ton) {
        this.level = level;
        this.spieler = level.erstelleSpieler(figur);
        this.ton = ton;
        this.kampf = new Kampf(spieler, ton);
        this.waffenlager = new Waffenlager(spieler, ton);
        this.alleMuenzen = level.getMuenzen().size();
        spieler.setReitet(level.istMitGundi());
        beginneLevel();
    }

    private void beginneLevel() {
        mitBoss = getBoss() != null;
        waffenlager.beginneKampf();
        status = Status.LAEUFT;
        if (level.getZieltor() != null) {
            // Das Tor ist zu, solange ein Boss lebt
            level.getZieltor().setOffen(!mitBoss);
        }
    }

    /** Weiter in der Arena. Punkte, Zeit und Größe der Figur bleiben. */
    public void betreteArena() {
        level = new Level(level.getArena());
        level.setzeAnStart(spieler);
        extras.clear();
        kampf.loescheGeschosse();
        beginneLevel();
    }

    /** Nach der Szene geht es weiter: in die Arena, zum Tor, oder das Level ist geschafft. */
    public void spieleWeiter() {
        if (level.getName().equals("2-2")) {
            // Nach dem Riesenwurm ist Gundi gezähmt
            spieler.setReitet(true);
        }
        if (status == Status.ZUR_ARENA || level.getZieltor() == null && level.getArena() != null) {
            betreteArena();
        } else if (level.getZieltor() == null) {
            status = Status.GEWONNEN;
        } else {
            status = Status.LAEUFT;
        }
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
        kampf.pruefeAngriff(steuerung, level);
        kampf.pruefeGegner(level, zeit);
        waffenlager.pruefeKisten(level, zeit);
        kampf.pruefeGeschosse(level, zeit);
        if (kampf.istVerloren()) {
            status = Status.VERLOREN;
        }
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
                kampf.verletzeSpieler();
            }
        }
        for (Trampolin t : level.getTrampoline()) {
            if (t.beruehrt(spieler) && spieler.tempoY >= 0) {
                spieler.nimmTrampolin();
                ton.spiele("sprung");
            }
        }
    }

    /** Der Boss, oder null wenn es keinen gibt oder er besiegt ist. */
    public Boss getBoss() {
        return level.getBoss();
    }

    /** Die Waffe, die man gerade nehmen kann, oder KEINE. */
    public Waffe getAngebot() {
        return waffenlager.getAngebot(level);
    }

    private void pruefeZiel() {
        if (getBoss() != null || status != Status.LAEUFT) {
            return;
        }
        if (mitBoss) {
            // Der Boss ist gerade gefallen: Das Tor geht auf und die Szene beginnt
            mitBoss = false;
            kampf.loescheGeschosse();
            if (level.getZieltor() != null) {
                level.getZieltor().setOffen(true);
            }
            // Nach dem Kampf in 2-3 steigt man von Gundi ab, er geht für immer
            spieler.setReitet(false);
            status = Status.BOSS_BESIEGT;
        } else if (spieler.beruehrt(level.getZieltor())) {
            status = level.getArena() == null ? Status.GEWONNEN : Status.ZUR_ARENA;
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
        waffenlager.zeichne(g, level);
        spieler.zeichne(g);
        kampf.zeichneGeschosse(g);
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
