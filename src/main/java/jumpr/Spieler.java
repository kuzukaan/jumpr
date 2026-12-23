package jumpr;

import javafx.scene.canvas.GraphicsContext;

/** Die Spielfigur: laufen, springen, wachsen, Superkraft und Waffen. */
public class Spieler extends Figur {

    public static final int KLEIN = 50;
    private static final int GROSS = 70;

    // Geschwindigkeiten in Pixel pro Sekunde
    private static final double LAUFEN = 220;
    private static final double RENNEN = 360;
    private static final double SPRUNG = 760;
    private static final double ABPRALLEN = 450;
    private static final double TRAMPOLIN = 1120;

    // Zeiten in Sekunden
    private static final double SUPERKRAFT = 15;
    private static final double ANGRIFF_PAUSE = 0.6;

    private final int figur;
    private boolean nachRechts = true;
    private boolean laeuft = false;
    private double superZeit = 0;
    private double schutzZeit = 0;
    private double angriffZeit = 0;
    private double yVorher;
    private Plattform plattform;
    private Waffe waffe = Waffe.KEINE;
    /** Reitet die Figur auf dem Wolf Gundi? */
    private boolean reitet = false;

    public Spieler(double x, double y, int figur) {
        super(x, y, 30, KLEIN);
        this.figur = figur;
        this.yVorher = y;
        // Am Anfang steht die Figur auf dem Boden
        aufBoden = true;
    }

    /** Ein Schritt im Spiel. Gibt true zurück, wenn die Figur gerade abspringt. */
    public boolean bewege(Steuerung steuerung, Level level, double zeit) {
        schutzZeit = Math.max(0, schutzZeit - zeit);
        superZeit = Math.max(0, superZeit - zeit);
        angriffZeit = Math.max(0, angriffZeit - zeit);
        if (plattform != null) {
            bewegeX(plattform.getWegX(), level);
            y += plattform.getWegY();
        }
        yVorher = y;

        double tempo = steuerung.rennen() ? RENNEN : LAUFEN;
        if (reitet) {
            tempo *= 1.15;
        }
        laeuft = steuerung.links() || steuerung.rechts();
        if (steuerung.links()) {
            bewegeX(-tempo * zeit, level);
            nachRechts = false;
        }
        if (steuerung.rechts()) {
            bewegeX(tempo * zeit, level);
            nachRechts = true;
        }

        boolean springt = steuerung.springen() && aufBoden;
        if (springt) {
            tempoY = -SPRUNG;
        }
        falle(level, zeit);
        landeAufPlattform(level);
        return springt;
    }

    /** Auf einer Plattform steht man nur, wenn man von oben kommt. */
    private void landeAufPlattform(Level level) {
        plattform = null;
        for (Plattform p : level.getPlattformen()) {
            // Fährt die Plattform nach oben, zählt ihre Höhe vor der Bewegung
            double kante = p.getY() + Math.max(0, -p.getWegY());
            if (tempoY >= 0 && beruehrt(p) && yVorher + hoehe <= kante + 1) {
                y = p.getY() - hoehe;
                tempoY = 0;
                aufBoden = true;
                plattform = p;
                p.betreten();
            }
        }
    }

    /** Stellt die Figur an eine andere Stelle, "unten" sind die Füße. */
    public void setzeAuf(double neuX, double unten) {
        x = neuX;
        y = unten - hoehe;
        yVorher = y;
        tempoY = 0;
        plattform = null;
        nachRechts = true;
    }

    /** Kommt die Figur von oben auf das Objekt? */
    public boolean springtAuf(Objekt objekt) {
        return y > yVorher && yVorher + hoehe <= objekt.y + objekt.hoehe * 0.7;
    }

    public void pralleAb() {
        tempoY = -ABPRALLEN;
    }

    public void nimmTrampolin() {
        tempoY = -TRAMPOLIN;
    }

    /** Ein Treffer. Gibt true zurück, wenn er ein Leben kostet. */
    public boolean wirdGetroffen() {
        if (schutzZeit > 0 || istSuper()) {
            return false;
        }
        if (istGross()) {
            setzeGroesse(KLEIN);
            schutzZeit = 1.5;
            return false;
        }
        return true;
    }

    /** Größe und Waffe aus dem Level davor bleiben erhalten. */
    public void uebernimm(Spielstand stand, Level level) {
        waffe = stand.waffe;
        if (stand.gross) {
            werdeGross(level);
        }
    }

    /** Der Energydrink macht groß. */
    public void werdeGross(Level level) {
        setzeGroesse(GROSS);
        // Ist oben ein Block, rutscht die Figur nach unten, bis sie Platz hat
        for (int i = 0; i < GROSS && steckInBlock(level); i++) {
            y++;
        }
    }

    /** Die Füße bleiben dabei auf derselben Höhe. */
    private void setzeGroesse(double neu) {
        y += hoehe - neu;
        yVorher += hoehe - neu;
        hoehe = neu;
    }

    /** Der Stern macht für 15 Sekunden unverwundbar. */
    public void starteSuperkraft() {
        superZeit = SUPERKRAFT;
    }

    /** Gibt true zurück, wenn gerade ein neuer Angriff beginnt. */
    public boolean greiftAn(Steuerung steuerung) {
        if (!istBewaffnet() || !steuerung.angreifen() || angriffZeit > 0) {
            return false;
        }
        angriffZeit = ANGRIFF_PAUSE;
        return true;
    }

    /** Mit Superkraft schießt die Figur Energiewellen, auf Gundi spuckt der Wolf Säure. */
    public boolean istBewaffnet() {
        return istSuper() || reitet || waffe != Waffe.KEINE;
    }

    /** Ist das Schwert nah genug am Gegner und zeigt es zu ihm? */
    public boolean erreicht(Gegner gegner) {
        double abstand = nachRechts ? gegner.x - (x + breite) : x - (gegner.x + gegner.breite);
        return abstand < waffe.reichweite && abstand > -gegner.breite - breite
                && y < gegner.y + gegner.hoehe && y + hoehe > gegner.y;
    }

    /** Die Energiewelle fliegt zum Ziel, ohne Ziel geradeaus. Rakete, Kugel und Säure fliegen immer geradeaus. */
    public Geschoss erstelleGeschoss(Gegner ziel) {
        if (istSuper() && ziel != null) {
            return new Geschoss(x + breite / 2, y + hoehe * 0.45, ziel, Geschoss.Art.ENERGIEWELLE);
        }
        Geschoss.Art art = Geschoss.Art.SAEURE;
        if (istSuper()) {
            art = Geschoss.Art.ENERGIEWELLE;
        } else if (waffe == Waffe.BAZOOKA && !reitet) {
            art = Geschoss.Art.RAKETE;
        } else if (waffe == Waffe.REVOLVER && !reitet) {
            art = Geschoss.Art.KUGEL;
        }
        return new Geschoss(nachRechts ? x + breite : x, y + hoehe * 0.35, nachRechts, art);
    }

    /** Schaut die Figur in die Richtung vom Objekt? */
    public boolean schautZu(Objekt objekt) {
        return objekt.x + objekt.breite / 2 > x + breite / 2 == nachRechts;
    }

    public boolean reitet() {
        return reitet;
    }

    public void setReitet(boolean reitet) {
        this.reitet = reitet;
    }

    public boolean istGross() {
        return hoehe == GROSS;
    }

    public boolean istSuper() {
        return superZeit > 0;
    }

    public Waffe getWaffe() {
        return waffe;
    }

    public void setWaffe(Waffe waffe) {
        this.waffe = waffe;
    }

    @Override
    public void zeichne(GraphicsContext g) {
        // Nach einem Treffer blinkt die Figur kurz
        if ((int) (schutzZeit * 10) % 2 == 0) {
            double schritt = aufBoden ? Math.sin(x / 9) : 0.8;
            boolean greiftAn = angriffZeit > ANGRIFF_PAUSE - 0.25;
            // Wer steht oder reitet, hält die Beine still
            Pose pose = new Pose(laeuft && aufBoden && !reitet ? schritt : 0, !aufBoden && !reitet, greiftAn);
            // Auf Gundi sitzt die Figur höher und der Wolf verdeckt ihre Beine
            double unten = reitet ? y + hoehe - 24 : y + hoehe;
            FigurenGrafik.zeichneSpieler(g, x + breite / 2, unten, hoehe / KLEIN, nachRechts, figur,
                    superZeit, reitet ? Waffe.KEINE : waffe, pose);
            if (reitet) {
                WuestenGrafik.zeichneGundi(g, x + breite / 2, y + hoehe, nachRechts, schritt, greiftAn);
                if (!istSuper()) {
                    FigurenGrafik.zeichneWaffeVorne(g, x + breite / 2, unten, hoehe / KLEIN, nachRechts, figur,
                            waffe, greiftAn);
                }
            }
        }
    }
}
