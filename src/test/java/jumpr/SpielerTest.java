package jumpr;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import javafx.scene.input.KeyCode;
import org.junit.jupiter.api.Test;

/** Prüft Laufen, Springen und Treffer. */
class SpielerTest {

    private static final double BILD = 1 / 60.0;

    private final Level level = new Level("1-1");
    private final Spieler spieler = level.erstelleSpieler(0);
    private final Steuerung steuerung = new Steuerung();

    @Test
    void laeuftNachRechts() {
        double vorher = spieler.getX();
        steuerung.druecken(KeyCode.RIGHT);
        spieler.bewege(steuerung, level, BILD);
        assertTrue(spieler.getX() > vorher);
    }

    @Test
    void springtUndLandetWieder() {
        double boden = spieler.getY();
        steuerung.druecken(KeyCode.SPACE);
        assertTrue(spieler.bewege(steuerung, level, BILD));
        assertTrue(spieler.getY() < boden);
        steuerung.allesLoslassen();
        for (int i = 0; i < 120; i++) {
            spieler.bewege(steuerung, level, BILD);
        }
        assertEquals(boden, spieler.getY(), 0.01);
    }

    @Test
    void kleineFigurVerliertBeimTrefferEinLeben() {
        assertTrue(spieler.wirdGetroffen());
    }

    @Test
    void grosseFigurHaeltEinenTrefferAus() {
        spieler.werdeGross(level);
        assertFalse(spieler.wirdGetroffen());
        assertFalse(spieler.istGross());
    }

    @Test
    void sternMachtUnverwundbar() {
        spieler.starteSuperkraft();
        assertFalse(spieler.wirdGetroffen());
    }
}
