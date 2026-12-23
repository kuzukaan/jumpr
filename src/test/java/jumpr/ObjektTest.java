package jumpr;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Prüft die Kollision von zwei Rechtecken. Der Spieler ist 30 breit und 50 hoch. */
class ObjektTest {

    private final Spieler spieler = new Spieler(100, 100, 0);

    @Test
    void ueberschneidungZaehltAlsBeruehrung() {
        assertTrue(spieler.beruehrt(new Spieler(120, 120, 0)));
    }

    @Test
    void entfernteObjekteBeruehrenSichNicht() {
        assertFalse(spieler.beruehrt(new Spieler(200, 100, 0)));
    }

    @Test
    void genauAnDerKanteIstNochKeineBeruehrung() {
        assertFalse(spieler.beruehrt(new Spieler(130, 100, 0)));
        assertFalse(spieler.beruehrt(new Spieler(100, 150, 0)));
    }
}
