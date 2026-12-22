package jumpr;

/** Ein Objekt, das sich bewegt, fällt und an Blöcken stehen bleibt. */
public abstract class Figur extends Objekt {

    private static final double MAX_FALLEN = 900;
    private static final double SCHWERKRAFT = 1800;

    protected double tempoY = 0;
    protected boolean aufBoden = false;
    protected boolean kopfGestossen = false;

    protected Figur(double x, double y, double breite, double hoehe) {
        super(x, y, breite, hoehe);
    }

    /** Bewegt die Figur seitlich. Gibt true zurück, wenn sie an eine Wand stößt. */
    protected boolean bewegeX(double weg, Level level) {
        x += weg;
        if (!steckInBlock(level)) {
            return false;
        }
        // Zurück an die Kante des Blocks
        if (weg > 0) {
            x = spalteRechts() * Level.BLOCK - breite;
        } else {
            x = (spalteLinks() + 1) * Level.BLOCK;
        }
        return true;
    }

    /** Schwerkraft: Die Figur wird jedes Bild etwas schneller nach unten gezogen. */
    protected void falle(Level level, double zeit) {
        tempoY = Math.min(tempoY + SCHWERKRAFT * zeit, MAX_FALLEN);
        y += tempoY * zeit;
        aufBoden = false;
        kopfGestossen = false;
        if (steckInBlock(level)) {
            if (tempoY > 0) {
                y = zeileUnten() * Level.BLOCK - hoehe;
                aufBoden = true;
            } else {
                y = (zeileOben() + 1) * Level.BLOCK;
                kopfGestossen = true;
            }
            tempoY = 0;
        }
    }

    /** Prüft alle Felder, auf denen die Figur gerade steht. */
    protected boolean steckInBlock(Level level) {
        for (int zeile = zeileOben(); zeile <= zeileUnten(); zeile++) {
            for (int spalte = spalteLinks(); spalte <= spalteRechts(); spalte++) {
                if (level.istBlock(spalte, zeile)) {
                    return true;
                }
            }
        }
        return false;
    }

    protected int spalteLinks() {
        return (int) Math.floor(x / Level.BLOCK);
    }

    // Die 0.01 sorgen dafür, dass genau an der Kante noch keine Berührung zählt.
    protected int spalteRechts() {
        return (int) Math.floor((x + breite - 0.01) / Level.BLOCK);
    }

    protected int zeileOben() {
        return (int) Math.floor(y / Level.BLOCK);
    }

    protected int zeileUnten() {
        return (int) Math.floor((y + hoehe - 0.01) / Level.BLOCK);
    }
}
