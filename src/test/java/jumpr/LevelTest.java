package jumpr;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Prüft, ob alle Level richtig geladen werden. */
class LevelTest {

    @Test
    void alleLevelLassenSichLaden() {
        for (String name : Level.NAMEN) {
            Level level = new Level(name);
            assertEquals(12 * Level.BLOCK, level.hoehe(), name);
            assertFalse(level.getMuenzen().isEmpty(), name + " hat keine Münzen");
        }
    }

    @Test
    void ohneZieltorGibtEsEinenBoss() {
        for (String name : Level.NAMEN) {
            Level level = new Level(name);
            assertTrue(level.getZieltor() != null || level.getBoss() != null, name);
        }
    }

    @Test
    void jedeWeltEndetInEinerArenaMitBoss() {
        for (String name : new String[] {"1-4", "2-4", "3-4"}) {
            assertNotNull(new Level(new Level(name).getArena()).getBoss(), name);
        }
        assertNull(new Level("1-1").getArena());
    }

    @Test
    void amRandIstEineWand() {
        Level level = new Level("1-1");
        assertTrue(level.istBlock(-1, 5));
        assertFalse(level.istBlock(5, -1));
    }

    @Test
    void bonusblockLaesstSichNurEinmalLeeren() {
        // In 1-1 ist in Zeile 7, Spalte 12 ein Bonusblock
        Level level = new Level("1-1");
        assertTrue(level.leereBonusblock(12, 7));
        assertFalse(level.leereBonusblock(12, 7));
        assertTrue(level.istBlock(12, 7));
    }

    @Test
    void ziegelIstNachDemZerstoerenWeg() {
        Level level = new Level("1-1");
        assertTrue(level.zerstoereZiegel(10, 7));
        assertFalse(level.istBlock(10, 7));
    }
}
