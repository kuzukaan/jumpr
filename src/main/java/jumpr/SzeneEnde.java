package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

/** Das Ende: Die Figur wird zum Gott, wacht im Bett auf, und dann kommt der Sohn herein. */
public class SzeneEnde extends Szene {

    // Welcher Satz gehört zu welchem Teil?
    private static final int IM_BETT = 3;
    private static final int SOHN_KOMMT = 6;
    private static final int SOHN_BOESE = 8;
    private static final int SCHWARZ = 10;

    private final int figur;

    public SzeneEnde(int figur) {
        super(5, "szene.3-arena");
        this.figur = figur;
    }

    /** Ist man als Mann im Spiel, wacht man neben der Frau auf. Sonst ist es umgekehrt. */
    @Override
    protected String name(String name) {
        return name.equals(Texte.hole("szene.partner")) && figur == FigurenGrafik.FRAU ? Texte.hole("szene.mann") : name;
    }

    public boolean istImBett() {
        return nr >= IM_BETT && nr < SOHN_BOESE;
    }

    public boolean istBoese() {
        return nr >= SOHN_BOESE;
    }

    @Override
    protected void zeichneBild(GraphicsContext g, double spielerX) {
        if (nr < IM_BETT) {
            zeichneGott(g);
        } else if (nr < SCHWARZ) {
            zeichneZimmer(g);
        } else {
            zeichneSchluss(g);
        }
    }

    /** Die Figur schwebt nach oben, bekommt Flügel und ein weißes Gewand. */
    private void zeichneGott(GraphicsContext g) {
        double alles = nr * dauer + zeit;
        double hoch = Math.min(1, alles / 4);
        g.setFill(Color.web("#0b1030", Math.min(1, alles)));
        g.fillRect(0, 0, Main.BREITE, Main.HOEHE);
        EndeGrafik.zeichneHimmel(g, alles, hoch);
        EndeGrafik.zeichneGott(g, 480, 450 - hoch * 70 + Math.sin(alles * 2) * 5, figur, alles, Math.min(1, Math.max(0, alles - 2.2) / 2));
        // Zum Schluss wird alles weiß
        double weiss = nr == IM_BETT - 1 ? Math.max(0, (zeit - dauer + 1.5) / 1.5) : 0;
        g.setFill(Color.web("#ffffff", Math.min(1, weiss)));
        g.fillRect(0, 0, Main.BREITE, Main.HOEHE);
    }

    private void zeichneZimmer(GraphicsContext g) {
        boolean boese = istBoese();
        double rot = !boese ? 0 : nr == SOHN_BOESE ? Math.min(1, zeit / 2) : 1;
        // Der Sohn kommt durch die Tür und geht zum Bett
        double weg = nr < SOHN_KOMMT ? 0 : nr == SOHN_KOMMT ? Math.min(1, zeit / 2.5) : 1;
        EndeGrafik.zeichneZimmer(g, figur, rot, nr >= SOHN_KOMMT, nr * dauer + zeit);
        if (nr >= SOHN_KOMMT) {
            double schritt = weg < 1 ? Math.sin(zeit * 10) : 0;
            EndeGrafik.zeichneKind(g, 850 - weg * 190, 470, schritt, rot, nr * dauer + zeit);
        }
        if (nr == IM_BETT) {
            g.setFill(Color.web("#ffffff", Math.max(0, 1 - zeit / 1.5)));
            g.fillRect(0, 0, Main.BREITE, Main.HOEHE);
        }
    }

    private void zeichneSchluss(GraphicsContext g) {
        g.setFill(Color.BLACK);
        g.fillRect(0, 0, Main.BREITE, Main.HOEHE);
        // Zuerst sieht man im Dunkeln nur die Augen
        g.setFill(Color.web("#ff1a1a", Math.max(0, 1 - zeit / 2)));
        g.fillOval(440, 200, 22, 14);
        g.fillOval(498, 200, 22, 14);
        g.setTextAlign(TextAlignment.CENTER);
        g.setFill(Color.web("#d4203c", Math.min(1, Math.max(0, zeit - 1.5))));
        g.setFont(Font.font("SansSerif", FontWeight.BOLD, 84));
        g.fillText(Texte.hole("szene.schluss"), 480, 295);
        g.setTextAlign(TextAlignment.LEFT);
    }
}
