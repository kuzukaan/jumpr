package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;

/** Zeichnet die Monster. Alle schauen nach rechts, für links wird gespiegelt. */
public class MonsterGrafik {

    private static final Color DUNKEL = Color.web("#2b2440");

    /** Verschiebt den Nullpunkt an die linke obere Ecke und spiegelt, wenn nötig. */
    private static void beginne(GraphicsContext g, double x, double y, double breite, boolean nachRechts) {
        g.save();
        g.translate(nachRechts ? x : x + breite, y);
        g.scale(nachRechts ? 1 : -1, 1);
    }

    /** Der Golem, 58 x 64 Pixel. Nach dem ersten Treffer hat er Risse. */
    public static void zeichneGolem(GraphicsContext g, double x, double y, boolean nachRechts, boolean kaputt) {
        beginne(g, x, y, 58, nachRechts);
        Color hell = Color.web("#a779d8");
        Color mittel = Color.web("#7d4fb3");
        Color dunkel = Color.web("#553180");
        // Beine und hinterer Arm
        Grafik.zeichneFlaeche(g, dunkel, 10, 44, 26, 44, 27, 64, 8, 64);
        Grafik.zeichneFlaeche(g, dunkel, 32, 44, 48, 44, 51, 64, 32, 64);
        Grafik.zeichneFlaeche(g, dunkel, 2, 19, 13, 17, 12, 38, 14, 52, 0, 54, -4, 38);
        // Körper aus einzelnen Steinplatten
        Grafik.zeichneFlaeche(g, mittel, 7, 18, 20, 13, 42, 13, 54, 19, 49, 48, 11, 48);
        Grafik.zeichneFlaeche(g, hell, 20, 15, 40, 15, 45, 26, 32, 33, 17, 27);
        Grafik.zeichneFlaeche(g, dunkel, 14, 36, 30, 38, 28, 46, 14, 46);
        // Kopf
        Grafik.zeichneFlaeche(g, mittel, 19, 3, 28, -2, 41, 0, 46, 9, 42, 19, 22, 19);
        Grafik.zeichneFlaeche(g, hell, 28, -2, 41, 0, 45, 7, 26, 6);
        Grafik.zeichneFlaeche(g, Color.web("#6ff2ff"), 29, 9, 34, 10, 34, 13, 29, 12);
        Grafik.zeichneFlaeche(g, Color.web("#6ff2ff"), 38, 10, 43, 9, 42, 12, 38, 13);
        // Vorderer Arm mit Faust, dazu ein leuchtender Kristall
        Grafik.zeichneFlaeche(g, mittel, 47, 17, 60, 21, 62, 38, 50, 38);
        Grafik.zeichneFlaeche(g, hell, 47, 37, 62, 36, 65, 50, 58, 56, 46, 52);
        Grafik.zeichneFlaeche(g, Color.web("#6ff2ff"), 32, 20, 36, 25, 32, 31, 28, 25);
        if (kaputt) {
            g.setStroke(DUNKEL);
            g.setLineWidth(2);
            g.strokePolyline(new double[] {22, 29, 22, 33, 28}, new double[] {14, 23, 30, 38, 48}, 5);
            g.strokePolyline(new double[] {47, 41, 46}, new double[] {20, 28, 38}, 3);
        }
        g.restore();
    }

    /** Der Zyklop, 38 x 56 Pixel. Der Winkel bewegt sein Schwert: 0 ist oben, 90 ist vorne. */
    public static void zeichneZyklop(GraphicsContext g, double x, double y, boolean nachRechts, double winkel) {
        beginne(g, x, y, 38, nachRechts);
        Color hell = Color.web("#a9adb3");
        Color mittel = Color.web("#868b93");
        Color dunkel = Color.web("#61666f");
        // Beine und hinterer Arm
        Grafik.zeichneFlaeche(g, dunkel, 8, 40, 18, 40, 17, 56, 6, 56);
        Grafik.zeichneFlaeche(g, mittel, 20, 40, 30, 40, 33, 56, 21, 56);
        Grafik.zeichneFlaeche(g, dunkel, 3, 21, 10, 20, 8, 40, 0, 41, -2, 31);
        // Körper mit Muskeln und Lendenschurz
        Grafik.zeichneFlaeche(g, mittel, 5, 20, 13, 17, 27, 17, 35, 21, 31, 42, 8, 42);
        g.setStroke(dunkel);
        g.setLineWidth(1.3);
        g.strokeArc(9, 19, 11, 9, 180, 180, ArcType.OPEN);
        g.strokeArc(20, 19, 11, 9, 180, 180, ArcType.OPEN);
        g.strokeLine(20, 29, 20, 37);
        Grafik.zeichneFlaeche(g, Color.web("#5a3a24"), 7, 37, 32, 37, 34, 48, 26, 45, 20, 50, 14, 45, 6, 48);
        // Kopf mit Horn und einem Auge
        Grafik.zeichneFlaeche(g, Color.web("#efe3c4"), 16, 2, 22, -9, 25, 2);
        g.setFill(hell);
        g.fillRoundRect(8, -1, 25, 22, 15, 15);
        g.setFill(mittel);
        g.fillRoundRect(14, 13, 19, 8, 8, 8);
        g.setFill(Color.web("#fff6df"));
        g.fillOval(17, 3, 14, 10);
        g.setFill(Color.web("#c22a2a"));
        g.fillOval(23, 4, 7, 8);
        g.setFill(DUNKEL);
        g.fillOval(26, 6, 3, 4);
        g.setStroke(dunkel);
        g.setLineWidth(2.4);
        g.strokeLine(15, 2.5, 31, 4);
        Grafik.zeichneFlaeche(g, Color.WHITE, 22, 17, 24, 13, 26, 17);

        // Schwert, Arm und Hand
        g.save();
        g.translate(37, 32);
        g.rotate(winkel);
        Grafik.zeichneFlaeche(g, Color.web("#d5dce6"), -3, -5, -3, -40, 0, -47, 3, -40, 3, -5);
        Grafik.zeichneFlaeche(g, Color.web("#929cab"), 0, -5, 0, -47, 3, -40, 3, -5);
        g.setFill(Color.web("#7a5a2c"));
        g.fillRect(-7, -6, 14, 3);
        g.fillRect(-1.5, -4, 3, 11);
        g.restore();
        Grafik.zeichneFlaeche(g, hell, 28, 20, 36, 22, 41, 31, 36, 37, 29, 31);
        g.restore();
    }

    /** Das fliegende Auge, 38 x 34 Pixel. Die Zeit bewegt die Flügel. */
    public static void zeichneFlugauge(GraphicsContext g, double x, double y, boolean nachRechts, double zeit) {
        beginne(g, x, y, 38, nachRechts);
        double schlag = Math.sin(zeit * 14) * 9;
        g.setFill(Color.web("#5b3a78"));
        g.fillPolygon(new double[] {8, -15, -9, -11, 8}, new double[] {12, 2 - schlag, 12, 20 - schlag / 2, 22}, 5);
        g.fillPolygon(new double[] {30, 53, 47, 49, 30}, new double[] {12, 2 - schlag, 12, 20 - schlag / 2, 22}, 5);
        g.setFill(Color.web("#8553a8"));
        g.fillOval(2, 0, 34, 34);
        g.setFill(Color.WHITE);
        g.fillOval(8, 6, 26, 22);
        g.setFill(Color.web("#e8a21c"));
        g.fillOval(17, 9, 15, 16);
        g.setFill(DUNKEL);
        g.fillOval(23, 11, 5, 12);
        g.setStroke(Color.web("#5b3a78"));
        g.setLineWidth(3);
        g.strokeLine(9, 7, 32, 9);
        g.restore();
    }

    /** Der Endboss, 104 x 124 Pixel: ein massiger Dämon mit Schürze, Narben und Eisen. */
    public static void zeichneSchlaechter(GraphicsContext g, double x, double y, boolean nachRechts,
            boolean wuetend, boolean mundOffen) {
        beginne(g, x, y, 104, nachRechts);
        if (wuetend) {
            zeichneDaemon(g, Color.web("#d4483a"), Color.web("#b02a26"), Color.web("#701616"), mundOffen);
        } else {
            zeichneDaemon(g, Color.web("#a8483c"), Color.web("#86332c"), Color.web("#55201d"), mundOffen);
        }
        g.restore();
    }

    /** Sein Sohn, 68 x 81 Pixel: gleich gebaut, aber kleiner und orange. */
    public static void zeichneSohn(GraphicsContext g, double x, double y, boolean nachRechts) {
        beginne(g, x, y, 68, nachRechts);
        g.scale(0.65, 0.65);
        zeichneDaemon(g, Color.web("#e08a4a"), Color.web("#b9622d"), Color.web("#7a3a1a"), false);
        g.restore();
    }

    private static void zeichneDaemon(GraphicsContext g, Color hell, Color haut, Color dunkel, boolean mundOffen) {
        // Hinterer Arm mit Machete und die Beine mit Hufen
        zeichneMachete(g, 2, 76, -28);
        Grafik.zeichneFlaeche(g, dunkel, 8, 34, 24, 32, 20, 56, 12, 80, -4, 80, -6, 56);
        Grafik.zeichneFlaeche(g, dunkel, 22, 92, 46, 92, 44, 116, 24, 116);
        Grafik.zeichneFlaeche(g, haut, 56, 92, 82, 92, 82, 116, 60, 116);
        Grafik.zeichneFlaeche(g, DUNKEL, 22, 114, 45, 114, 48, 124, 19, 124);
        Grafik.zeichneFlaeche(g, DUNKEL, 59, 114, 83, 114, 88, 124, 57, 124);

        // Massiger Körper mit dickem Bauch
        g.setFill(haut);
        g.fillRoundRect(10, 24, 84, 50, 44, 44);
        g.fillOval(12, 42, 82, 64);
        g.setFill(hell);
        g.fillOval(26, 34, 30, 19);
        g.fillOval(56, 34, 30, 19);
        g.fillOval(32, 52, 52, 36);

        zeichneSchuerze(g);
        zeichneNaht(g, 34, 40, 50, 56);
        zeichneNaht(g, 74, 52, 84, 70);

        zeichneSchlaechterKopf(g, hell, haut, dunkel, mundOffen);

        // Eisenplatte mit Stacheln auf der Schulter, vorderer Arm und zweite Machete
        zeichneMachete(g, 105, 78, 24);
        Grafik.zeichneFlaeche(g, haut, 82, 34, 100, 36, 110, 56, 112, 80, 96, 82, 90, 60);
        g.setFill(hell);
        g.fillOval(86, 38, 18, 24);
        Color eisen = Color.web("#6f747d");
        for (int i = 0; i < 3; i++) {
            Grafik.zeichneFlaeche(g, Color.web("#c3c8d0"), 78 + i * 9, 32 + i * 3, 86 + i * 10, 14 + i * 6,
                    87 + i * 9, 35 + i * 3);
        }
        Grafik.zeichneFlaeche(g, eisen, 74, 30, 90, 28, 106, 38, 106, 47, 90, 42, 76, 42);
        g.setFill(DUNKEL);
        g.fillRect(96, 70, 16, 6);
    }

    private static void zeichneSchuerze(GraphicsContext g) {
        // Leder mit Gürtel, Kette und Flecken
        Grafik.zeichneFlaeche(g, Color.web("#4b3324"), 28, 70, 84, 70, 82, 106, 70, 112, 62, 106, 52, 114, 40, 107, 28, 110);
        g.setFill(Color.web("#6e1a18"));
        g.fillOval(38, 80, 14, 17);
        g.fillOval(58, 88, 17, 11);
        g.fillOval(50, 99, 7, 10);
        g.setFill(Color.web("#241a17"));
        g.fillRect(17, 68, 73, 8);
        g.setFill(Color.web("#aab0ba"));
        g.fillOval(46, 65, 14, 14);
        g.setFill(DUNKEL);
        g.fillOval(50, 69, 6, 6);
        g.setStroke(Color.web("#aab0ba"));
        g.setLineWidth(1.6);
        for (int i = 0; i < 6; i++) {
            g.strokeOval(61 + i * 4.5, 73 + Math.sin(i * 0.6) * 5, 5, 4);
        }
    }

    /** Eine zugenähte Narbe von einem Punkt zum anderen. */
    private static void zeichneNaht(GraphicsContext g, double vonX, double vonY, double bisX, double bisY) {
        g.setStroke(Color.web("#3a1212"));
        g.setLineWidth(1.6);
        g.strokeLine(vonX, vonY, bisX, bisY);
        for (double teil = 0.1; teil < 1; teil += 0.2) {
            double x = vonX + (bisX - vonX) * teil;
            double y = vonY + (bisY - vonY) * teil;
            g.strokeLine(x - 3, y + 2, x + 3, y - 2);
        }
    }

    private static void zeichneSchlaechterKopf(GraphicsContext g, Color hell, Color haut, Color dunkel,
            boolean mundOffen) {
        Color horn = Color.web("#d9c8a0");
        Grafik.zeichneFlaeche(g, horn, 38, 12, 27, 7, 22, -10, 33, -2, 45, 5);
        Grafik.zeichneFlaeche(g, horn, 72, 12, 83, 7, 88, -10, 77, -2, 65, 5);
        // Der Kopf sitzt ohne Hals auf den Schultern
        g.setFill(haut);
        g.fillRoundRect(35, 2, 41, 40, 26, 26);
        g.setFill(hell);
        g.fillRoundRect(40, 3, 32, 15, 14, 14);
        Grafik.zeichneFlaeche(g, dunkel, 40, 15, 55, 20, 58, 20, 73, 15, 71, 23, 59, 25, 54, 25, 42, 23);
        Grafik.zeichneFlaeche(g, Color.web("#ffd23d"), 44, 19, 53, 22, 51, 24, 45, 23);
        Grafik.zeichneFlaeche(g, Color.web("#ffd23d"), 69, 19, 60, 22, 62, 24, 68, 23);
        Grafik.zeichneFlaeche(g, dunkel, 54, 24, 59, 24, 61, 29, 52, 29);
        // Breites Maul mit Hauern
        g.setFill(mundOffen ? Color.web("#ff8a1f") : Color.web("#240d0d"));
        g.fillRoundRect(42, 31, 29, mundOffen ? 13 : 7, 7, 7);
        Grafik.zeichneFlaeche(g, horn, 43, 37, 46, 26, 49, 37);
        Grafik.zeichneFlaeche(g, horn, 64, 37, 67, 26, 70, 37);
        for (int i = 0; i < 3; i++) {
            Grafik.zeichneFlaeche(g, Color.WHITE, 51 + i * 4, 31, 53 + i * 4, 35, 55 + i * 4, 31);
        }
        zeichneNaht(g, 62, 5, 69, 14);
    }

    /** Eine breite Machete. Der Nullpunkt ist der Griff, Winkel 0 zeigt nach oben. */
    private static void zeichneMachete(GraphicsContext g, double x, double y, double winkel) {
        g.save();
        g.translate(x, y);
        g.rotate(winkel);
        g.setFill(Color.web("#3c2619"));
        g.fillRoundRect(-3.5, -6, 7, 20, 3, 3);
        Grafik.zeichneFlaeche(g, Color.web("#8f97a3"), -5, -6, -7, -54, 0, -64, 14, -54, 12, -40, 14, -28, 7, -6);
        Grafik.zeichneFlaeche(g, Color.web("#d3dae4"), 7, -6, 4, -58, 14, -54, 12, -40, 14, -28);
        g.setFill(Color.web("#7c1a18"));
        g.fillOval(5, -52, 7, 13);
        g.setFill(DUNKEL);
        g.fillOval(-3, -54, 4, 4);
        g.restore();
    }

    /** Der Höllenhund, 58 x 38 Pixel. Die Zeit bewegt Flügel und Beine. */
    public static void zeichneHoellenhund(GraphicsContext g, double x, double y, boolean nachRechts, double zeit) {
        beginne(g, x, y, 58, nachRechts);
        Color fell = Color.web("#33232b");
        Color dunkel = Color.web("#1d1319");
        double weite = Math.sin(zeit * 8) * 6;
        double schlag = Math.sin(zeit * 12) * 12;
        zeichneFluegel(g, 30, 14, schlag, Color.web("#4a1420"));
        Grafik.zeichneFlaeche(g, dunkel, 10, 20, 17, 20, 14 - weite, 38, 8 - weite, 38);
        Grafik.zeichneFlaeche(g, dunkel, 36, 20, 43, 20, 42 - weite, 38, 36 - weite, 38);
        Grafik.zeichneFlaeche(g, fell, 5, 18, 14, 18, 12 + weite, 38, 6 + weite, 38);
        Grafik.zeichneFlaeche(g, fell, 32, 20, 41, 20, 40 + weite, 38, 34 + weite, 38);
        // Brennender Schwanz und brennende Mähne
        Grafik.zeichneFlaeche(g, Color.web("#ff6a1a"), 8, 14, -4, 8, -14, -4, -2, 0, 3, -6, 10, 10);
        Grafik.zeichneFlaeche(g, Color.web("#ff6a1a"), 12, 14, 14, 2, 20, 8, 24, -4, 30, 5, 36, -9, 42, 8, 40, 16);
        Grafik.zeichneFlaeche(g, Color.web("#ffd23d"), 18, 14, 21, 8, 26, 11, 31, 3, 35, 9, 38, 14);
        Grafik.zeichneFlaeche(g, fell, 4, 13, 20, 11, 40, 10, 45, 18, 40, 27, 24, 24, 8, 26);
        zeichneFluegel(g, 20, 14, schlag, Color.web("#7a2030"));
        // Kopf mit Ohren, Auge und Zähnen
        Grafik.zeichneFlaeche(g, dunkel, 38, 6, 39, -5, 45, 4);
        Grafik.zeichneFlaeche(g, fell, 36, 6, 48, 3, 54, 9, 65, 12, 65, 17, 54, 20, 43, 21);
        Grafik.zeichneFlaeche(g, dunkel, 50, 20, 63, 19, 60, 24, 49, 24);
        Grafik.zeichneFlaeche(g, Color.WHITE, 55, 17, 57, 22, 59, 17);
        Grafik.zeichneFlaeche(g, Color.WHITE, 60, 17, 62, 21, 63, 17);
        Grafik.zeichneFlaeche(g, Color.web("#ffd23d"), 47, 8, 53, 10, 48, 12);
        g.restore();
    }

    private static void zeichneFluegel(GraphicsContext g, double x, double y, double schlag, Color farbe) {
        Grafik.zeichneFlaeche(g, farbe, x + 8, y, x + 2, y - 20 - schlag, x - 20, y - 34 - schlag * 1.6,
                x - 16, y - 18 - schlag, x - 24, y - 12 - schlag, x - 12, y - 6 - schlag / 2, x - 8, y + 2);
        g.setStroke(Color.web("#1d1319"));
        g.setLineWidth(1.5);
        g.strokeLine(x + 4, y - 2, x - 19, y - 33 - schlag * 1.6);
    }

    /** Der Schleim vom fliegenden Auge, 20 x 20 Pixel. */
    public static void zeichneSchleim(GraphicsContext g, double x, double y) {
        g.setFill(Color.web("#b86bff", 0.4));
        g.fillOval(x - 4, y - 4, 28, 28);
        g.setFill(Color.web("#8b35d6"));
        g.fillOval(x, y, 20, 20);
        g.setFill(Color.web("#e0b8ff"));
        g.fillOval(x + 4, y + 3, 7, 6);
    }

    /** Ein Feuerball, 26 x 20 Pixel. */
    public static void zeichneFeuerball(GraphicsContext g, double x, double y, boolean nachRechts) {
        beginne(g, x, y, 26, nachRechts);
        g.setFill(Color.web("#ff5a1f", 0.8));
        g.fillPolygon(new double[] {16, -16, 6, -10, 16}, new double[] {0, 5, 10, 16, 20}, 5);
        g.fillOval(4, 0, 22, 20);
        g.setFill(Color.web("#ffd23d"));
        g.fillOval(11, 4, 13, 12);
        g.restore();
    }
}
