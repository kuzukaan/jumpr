package jumpr;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Prüft, welche Level offen sind und wie Ergebnisse gespeichert werden. */
class SpielstandTest {

    private final Spielstand stand = new Spielstand("Test", 0);

    @Test
    void amAnfangIstNurLevelEinsOffen() {
        for (int nr = 0; nr < Level.NAMEN.length; nr++) {
            assertEquals(nr == 0, stand.istOffen(nr), Level.NAMEN[nr]);
        }
    }

    @Test
    void geschafftesLevelOeffnetDasNaechste() {
        stand.trageEin(0, new Spiel(new Level("1-1"), 0, new StummerTon()));
        assertTrue(stand.istGeschafft(0));
        assertTrue(stand.istOffen(1));
        assertEquals(1, stand.letztesLevel());
    }

    @Test
    void naechsteWeltOeffnetSichNachDerWeltDavor() {
        stand.sterne[2] = 1;
        assertFalse(stand.istOffen(4));
        stand.sterne[3] = 1;
        assertTrue(stand.istOffen(4));
        assertFalse(stand.istOffen(8));
    }

    @Test
    void highscoreZaehltNurWennErBesserIst() {
        stand.punkte[0] = 500;
        assertTrue(stand.aktualisiereHighscore());
        assertFalse(stand.aktualisiereHighscore());
        assertEquals(500, stand.highscore);
    }
}
