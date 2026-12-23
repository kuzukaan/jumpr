package jumpr;

import java.util.HashMap;
import java.util.Map;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;

/**
 * Werkzeuge für runde, glänzende Formen.
 * Ein Weg ist ein Text wie "M10 20L30 40Q50 60 70 80Z": M = Start, L = gerade Linie,
 * Q = Bogen (zuerst der Punkt, zu dem er sich biegt, dann das Ende), Z = schließen.
 */
class Pinsel {

    private static final Color KANTE = Color.web("#1c0c26");
    private static final Color SCHATTEN = Color.web("#2a1038");
    /** Jeder Farbverlauf wird nur einmal erstellt, das spart Zeit. */
    private static final Map<Color, RadialGradient> VERLAEUFE = new HashMap<>();

    /** Eine Fläche mit Licht von links oben und dunkler Kante. */
    static void flaeche(GraphicsContext g, String farbe, String weg) {
        flaeche(g, Color.web(farbe), weg);
    }

    static void flaeche(GraphicsContext g, Color farbe, String weg) {
        beginneWeg(g, weg);
        g.setFill(verlauf(farbe));
        g.fill();
        g.setStroke(dunkel(farbe));
        g.setLineWidth(1.6);
        g.stroke();
    }

    /** Ein Oval mit Licht und Kante, x und y sind die Mitte. */
    static void oval(GraphicsContext g, Color farbe, double x, double y, double breit, double hoch) {
        g.setFill(verlauf(farbe));
        g.fillOval(x - breit, y - hoch, breit * 2, hoch * 2);
        g.setStroke(dunkel(farbe));
        g.setLineWidth(1.5);
        g.strokeOval(x - breit, y - hoch, breit * 2, hoch * 2);
    }

    /** Eine einfarbige Fläche ohne Kante. */
    static void fuelle(GraphicsContext g, Color farbe, String weg) {
        beginneWeg(g, weg);
        g.setFill(farbe);
        g.fill();
    }

    /** Ein einfarbiges Oval ohne Kante. */
    static void fleck(GraphicsContext g, Color farbe, double x, double y, double breit, double hoch) {
        g.setFill(farbe);
        g.fillOval(x - breit, y - hoch, breit * 2, hoch * 2);
    }

    static void linie(GraphicsContext g, String farbe, double dicke, String weg) {
        linie(g, Color.web(farbe), dicke, weg);
    }

    static void linie(GraphicsContext g, Color farbe, double dicke, String weg) {
        beginneWeg(g, weg);
        g.setStroke(farbe);
        g.setLineWidth(dicke);
        g.stroke();
    }

    /** Ein schräger weißer Lichtfleck. */
    static void glanz(GraphicsContext g, double x, double y, double breit, double hoch, double staerke) {
        g.save();
        g.translate(x, y);
        g.rotate(-15);
        fleck(g, Color.gray(1, staerke), 0, 0, breit, hoch);
        g.restore();
    }

    /** Ein runder Arm oder ein rundes Bein: vier Linien übereinander, von dunkel nach hell. */
    static void schlauch(GraphicsContext g, Color farbe, double dicke, String weg) {
        linie(g, dunkel(farbe), dicke + 3.2, weg);
        linie(g, farbe.interpolate(SCHATTEN, 0.3), dicke, weg);
        g.save();
        g.translate(-0.5, -dicke * 0.1);
        linie(g, farbe, dicke * 0.72, weg);
        g.translate(-1.5, -dicke * 0.1);
        linie(g, durchsichtig(farbe.interpolate(Color.WHITE, 0.4), 0.55), dicke * 0.28, weg);
        g.restore();
    }

    /** Falten im Stoff: ein dunkler Strich und daneben ein heller. */
    static void falten(GraphicsContext g, String farbe, String... wege) {
        Color dunkel = durchsichtig(dunkel(Color.web(farbe)), 0.45);
        for (String weg : wege) {
            linie(g, dunkel, 2, weg);
            g.save();
            g.translate(2.4, 0.5);
            linie(g, Color.gray(1, 0.27), 1.4, weg);
            g.restore();
        }
    }

    /** Haarsträhnen, abwechselnd dunkel und hell. */
    static void straehnen(GraphicsContext g, Color haar, String... wege) {
        Color dunkel = durchsichtig(haar.interpolate(KANTE, 0.45), 0.7);
        Color hell = durchsichtig(haar.interpolate(Color.web("#ffd9a0"), 0.45), 0.45);
        for (int i = 0; i < wege.length; i++) {
            linie(g, i % 2 == 0 ? dunkel : hell, 2, wege[i]);
        }
    }

    /** Kleine Rauten wie auf einem gewebten Tuch: abwechselnd x und y der Mitte. */
    static void rauten(GraphicsContext g, String farbe, double... mitten) {
        g.setFill(Color.web(farbe));
        for (int i = 0; i < mitten.length; i += 2) {
            double x = mitten[i];
            double y = mitten[i + 1];
            g.fillPolygon(new double[] {x - 3.7, x, x + 3.7, x}, new double[] {y, y - 4.3, y, y + 4.3}, 4);
        }
    }

    static Color dunkel(Color farbe) {
        return farbe.interpolate(KANTE, 0.66);
    }

    static Color durchsichtig(Color farbe, double staerke) {
        return Color.color(farbe.getRed(), farbe.getGreen(), farbe.getBlue(), staerke);
    }

    private static void beginneWeg(GraphicsContext g, String weg) {
        g.setLineCap(StrokeLineCap.ROUND);
        g.setLineJoin(StrokeLineJoin.ROUND);
        g.beginPath();
        g.appendSVGPath(weg);
    }

    private static RadialGradient verlauf(Color farbe) {
        return VERLAEUFE.computeIfAbsent(farbe, f -> {
            // Weiße Sachen brauchen weniger Schatten, dunkle ein wärmeres Licht
            double staerke = f.getSaturation() < 0.08 && f.getBrightness() > 0.8 ? 0.55 : 1;
            Color licht = f.getBrightness() > 0.5 ? Color.WHITE : f.interpolate(Color.web("#ffb070"), 0.5);
            return new RadialGradient(0, 0, 0.42, 0.28, 0.82, true, CycleMethod.NO_CYCLE,
                    new Stop(0, f.interpolate(licht, 0.42 * staerke)),
                    new Stop(0.42, f),
                    new Stop(0.86, f.interpolate(SCHATTEN, 0.44 * staerke)),
                    new Stop(1, f.interpolate(Color.web("#5a3a6a"), 0.34 * staerke)));
        });
    }
}
