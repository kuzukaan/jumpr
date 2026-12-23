package jumpr;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Prüft Punkte, Sterne, Zeit und Kampf. */
class SpielTest {

    private static final double BILD = 1 / 60.0;

    private final StummerTon ton = new StummerTon();
    private final Level level = new Level("1-1");
    private final Spiel spiel = new Spiel(level, 0, ton);
    private final Steuerung steuerung = new Steuerung();

    /** Stellt die Figur auf ein Objekt und rechnet ein Bild weiter. */
    private void beruehre(Objekt objekt) {
        spiel.getSpieler().setzeAuf(objekt.getX(), objekt.getY() + objekt.hoehe);
        spiel.aktualisiere(steuerung, BILD);
    }

    @Test
    void eineMuenzeGibt50Punkte() {
        // Die letzte Münze im Level liegt allein
        Muenze muenze = level.getMuenzen().get(level.getMuenzen().size() - 1);
        beruehre(muenze);
        assertEquals(1, spiel.getMuenzen());
        assertEquals(50, spiel.punkte());
        assertEquals("muenze", ton.letzter);
    }

    @Test
    void zeitbonusSind10PunkteProSekunde() {
        assertEquals(Spiel.ZEITLIMIT * 10, spiel.zeitbonus());
        assertEquals(spiel.punkte() + spiel.zeitbonus(), spiel.gesamt());
    }

    @Test
    void ohneMuenzenGibtEsNurZweiSterne() {
        assertEquals(2, spiel.sterne());
    }

    @Test
    void nachAblaufDerZeitIstDasSpielVerloren() {
        spiel.aktualisiere(steuerung, Spiel.ZEITLIMIT + 1);
        assertEquals(Spiel.Status.VERLOREN, spiel.getStatus());
    }

    @Test
    void gegnerVonDerSeiteBesiegtDieKleineFigur() {
        beruehre(level.getGegner().get(0));
        assertEquals(Spiel.Status.VERLOREN, spiel.getStatus());
    }

    @Test
    void mitSuperkraftIstDerGolemSofortBesiegt() {
        Gegner golem = level.getGegner().get(0);
        spiel.getSpieler().starteSuperkraft();
        beruehre(golem);
        assertTrue(golem.istBesiegt());
        assertEquals(1, spiel.getBesiegte());
        assertEquals(100, spiel.punkte());
    }

    @Test
    void zieltorBeendetDasLevel() {
        beruehre(level.getZieltor());
        assertEquals(Spiel.Status.GEWONNEN, spiel.getStatus());
    }
}
