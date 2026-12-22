package jumpr;

import java.util.HashSet;
import java.util.Set;
import javafx.scene.input.KeyCode;

/** Merkt sich, welche Tasten gerade gedrückt sind. */
public class Steuerung {

    private final Set<KeyCode> gedrueckt = new HashSet<>();

    public void druecken(KeyCode taste) {
        gedrueckt.add(taste);
    }

    public void loslassen(KeyCode taste) {
        gedrueckt.remove(taste);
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

    public boolean rennen() {
        return gedrueckt.contains(KeyCode.SHIFT);
    }
}
