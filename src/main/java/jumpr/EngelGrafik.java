package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineCap;

/** Zeichnet Inarius, einen Engel in Weiß und Gold mit Flügeln aus Licht. */
public class EngelGrafik {

    private static final Color GOLD = Color.web("#d9a93f");
    private static final Color GOLD_HELL = Color.web("#ffe39a");
    private static final Color GOLD_DUNKEL = Color.web("#8a6420");
    private static final Color STOFF = Color.web("#ece7dc");
    private static final Color STOFF_DUNKEL = Color.web("#b9b0a2");
    private static final Color HAUT = Color.web("#e8d6c8");

    /** mitte und unten sind die Stelle unter seinen Füßen, er ist ca. 210 Pixel hoch und schaut nach links. */
    public static void zeichneInarius(GraphicsContext g, double mitte, double unten, double zeit) {
        g.save();
        g.translate(mitte, unten);
        g.setLineCap(StrokeLineCap.ROUND);
        zeichneFluegel(g, zeit);
        zeichneGewand(g, zeit);
        zeichneRuestung(g);
        zeichneKopf(g);
        zeichneSpeer(g);
        g.restore();
    }

    /** Jeder Flügel besteht aus leuchtenden Bändern, die sich langsam bewegen. */
    private static void zeichneFluegel(GraphicsContext g, double zeit) {
        g.setFill(Color.web("#fff0b8", 0.22));
        g.fillOval(-105, -235, 210, 210);
        for (int seite = -1; seite <= 1; seite += 2) {
            for (int i = 0; i < 8; i++) {
                double welle = Math.sin(zeit * 2.5 + i * 0.7) * 7;
                double endeX = seite * (62 + i * 9 - i * i * 0.7);
                double endeY = -248 + i * 27 + welle;
                g.beginPath();
                g.moveTo(seite * 8, -140);
                g.bezierCurveTo(seite * 45, -205 + i * 12, seite * 62, -165 + i * 14 + welle, endeX, endeY);
                g.setStroke(Color.web("#ffc95c", 0.4));
                g.setLineWidth(10 - i * 0.6);
                g.stroke();
                g.setStroke(Color.web("#fff8de"));
                g.setLineWidth(3);
                g.stroke();
            }
        }
    }

    /** Das lange Gewand ist unten zerrissen und weht. */
    private static void zeichneGewand(GraphicsContext g, double zeit) {
        double w = Math.sin(zeit * 2) * 4;
        Grafik.zeichneFlaeche(g, STOFF_DUNKEL, -17, -90, 17, -90, 33 + w, -12, 23 + w, -20, 17 + w, -2, 8 + w, -16,
                w, 0, -8 + w, -15, -16 + w, -3, -21 + w, -19, -30 + w, -10);
        Grafik.zeichneFlaeche(g, STOFF, -15, -90, 12, -90, 18 + w, -22, 11 + w, -9, 4 + w, -24, -6 + w, -8,
                -13 + w, -24, -22 + w, -14);
        // Goldene Bahn in der Mitte
        Grafik.zeichneFlaeche(g, GOLD, -7, -90, 4, -90, 5 + w, -32, -2 + w, -22, -9 + w, -32);
        g.setStroke(GOLD_HELL);
        g.setLineWidth(1.2);
        g.strokeLine(-1.5, -86, -2 + w, -28);
    }

    private static void zeichneRuestung(GraphicsContext g) {
        // Hinterer Arm
        Grafik.zeichneFlaeche(g, STOFF_DUNKEL, 15, -144, 25, -142, 28, -112, 20, -108);
        Grafik.zeichneFlaeche(g, GOLD_DUNKEL, 19, -114, 29, -114, 27, -92, 20, -92);
        // Brustpanzer mit Muster
        Grafik.zeichneFlaeche(g, GOLD, -20, -150, 19, -150, 21, -128, 13, -100, -14, -100, -22, -128);
        Grafik.zeichneFlaeche(g, GOLD_HELL, -17, -147, -3, -147, -4, -124, -15, -120);
        Grafik.zeichneFlaeche(g, GOLD_DUNKEL, -4, -118, 13, -122, 9, -102, -11, -102);
        g.setStroke(GOLD_DUNKEL);
        g.setLineWidth(1.6);
        g.strokePolyline(new double[] {-19, -2, 18}, new double[] {-126, -118, -128}, 3);
        g.strokeLine(-2, -148, -2, -118);
        // Edelstein und Gürtel
        Grafik.zeichneFlaeche(g, Color.web("#bff4ff"), -2, -140, 3, -133, -2, -126, -7, -133);
        Grafik.zeichneFlaeche(g, GOLD_DUNKEL, -16, -101, 15, -101, 17, -91, -17, -91);
        Grafik.zeichneFlaeche(g, GOLD_HELL, -7, -103, 4, -103, 5, -89, -8, -89);
        // Spitze Schulterplatten
        Grafik.zeichneFlaeche(g, GOLD_DUNKEL, 10, -154, 27, -160, 38, -168, 33, -146, 24, -138, 12, -142);
        Grafik.zeichneFlaeche(g, GOLD, -10, -154, -27, -160, -39, -169, -35, -147, -25, -137, -12, -141);
        g.setStroke(GOLD_HELL);
        g.setLineWidth(1.6);
        g.strokePolyline(new double[] {-37, -27, -12}, new double[] {-165, -155, -150}, 3);
        g.strokePolyline(new double[] {36, 26, 12}, new double[] {-164, -155, -150}, 3);
    }

    /** Blasses Gesicht, weiße Haare und eine Krone mit Strahlen wie ein Heiligenschein. */
    private static void zeichneKopf(GraphicsContext g) {
        // Strahlenkranz hinter dem Kopf
        for (int winkel = -80; winkel <= 80; winkel += 20) {
            g.save();
            g.translate(0, -172);
            g.rotate(winkel);
            Grafik.zeichneFlaeche(g, winkel % 40 == 0 ? GOLD_HELL : GOLD, -2.6, -18, 0, winkel % 40 == 0 ? -40 : -32, 2.6, -18);
            g.restore();
        }
        g.setStroke(GOLD);
        g.setLineWidth(3);
        g.strokeOval(-20, -192, 40, 40);
        // Lange Haare und Hals
        Grafik.zeichneFlaeche(g, Color.web("#cfc9c0"), -8, -186, 9, -186, 14, -172, 15, -143, 5, -147, -9, -146, -10, -170);
        Grafik.zeichneFlaeche(g, HAUT, -5, -160, 5, -160, 6, -149, -6, -149);
        // Gesicht, leicht nach links gedreht
        Grafik.zeichneFlaeche(g, HAUT, -10, -184, 7, -184, 8, -168, 3, -157, -4, -154, -9, -159, -11, -169);
        Grafik.zeichneFlaeche(g, Color.web("#cdb6a6"), 7, -182, 8, -168, 3, -157, -1, -155, 3, -166);
        // Leuchtende Augen, Nase und Mund
        g.setStroke(Color.web("#7b6656"));
        g.setLineWidth(1.3);
        g.strokeLine(-9.5, -174.5, -5, -173.5);
        g.strokeLine(-1, -173.5, 4, -174.5);
        g.setFill(Color.web("#fff6c9"));
        g.fillOval(-9.2, -172.8, 3.8, 2.6);
        g.fillOval(-0.8, -172.8, 3.8, 2.6);
        g.setLineWidth(1);
        g.strokePolyline(new double[] {-3.5, -5, -3}, new double[] {-171, -165.5, -165}, 3);
        g.strokeLine(-6, -160.5, -0.5, -160.5);
        // Haare vorne und Stirnreif
        Grafik.zeichneFlaeche(g, Color.web("#f3efe8"), -11, -186, 0, -191, 9, -186, 13, -168, 12, -148, 8, -160, 7, -178, -10, -180);
        Grafik.zeichneFlaeche(g, GOLD, -11, -185, 8, -185, 8, -179, -2, -180, -4, -175, -6, -180, -11, -179);
    }

    /** Der Speer aus Licht, dazu der vordere Arm. */
    private static void zeichneSpeer(GraphicsContext g) {
        g.setStroke(Color.web("#ffe9a8", 0.45));
        g.setLineWidth(9);
        g.strokeLine(-44, -190, -44, -20);
        g.setStroke(GOLD);
        g.setLineWidth(3.6);
        g.strokeLine(-44, -190, -44, -20);
        Grafik.zeichneFlaeche(g, Color.web("#fffbe8"), -44, -236, -36, -206, -40, -192, -48, -192, -52, -206);
        Grafik.zeichneFlaeche(g, GOLD, -56, -200, -44, -193, -32, -200, -38, -186, -50, -186);
        Grafik.zeichneFlaeche(g, STOFF, -28, -146, -18, -143, -22, -116, -32, -112, -36, -122);
        Grafik.zeichneFlaeche(g, GOLD, -36, -124, -25, -114, -39, -104, -47, -113);
        g.setFill(HAUT);
        g.fillOval(-50, -117, 12, 12);
    }
}
