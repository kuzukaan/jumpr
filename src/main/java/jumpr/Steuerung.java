package jumpr;

import java.util.HashSet;
import java.util.Set;
import javafx.scene.input.KeyCode;

/** Merkt sich, welche Tasten gerade gedrückt sind. */
public class Steuerung {

    /** Aktion und Taste für die Tabelle in den Optionen (Namen aus der Sprachdatei). */
    public static final String[][] BELEGUNG = {
            {"taste.links", "taste.links.wert"},
            {"taste.rechts", "taste.rechts.wert"},
            {"taste.springen", "taste.springen.wert"},
            {"taste.rennen", "taste.rennen.wert"},
            {"taste.angriff", "taste.angriff.wert"},
            {"taste.pause", "taste.pause.wert"}};

    private final Set<KeyCode> gedrueckt = new HashSet<>();

    public void druecken(KeyCode taste) {
        gedrueckt.add(taste);
    }

    public void loslassen(KeyCode taste) {
        gedrueckt.remove(taste);
    }

    public void allesLoslassen() {
        gedrueckt.clear();
    }

    public boolean links() {
        return gedrueckt.contains(KeyCode.LEFT) || gedrueckt.contains(KeyCode.A);
    }

    public boolean rechts() {
        return gedrueckt.contains(KeyCode.RIGHT) || gedrueckt.contains(KeyCode.D);
    }

    public boolean springen() {
        return gedrueckt.contains(KeyCode.SPACE) || gedrueckt.contains(KeyCode.W);
    }

    public boolean angreifen() {
        return gedrueckt.contains(KeyCode.E);
    }

    public boolean rennen() {
        return gedrueckt.contains(KeyCode.SHIFT);
    }
}
