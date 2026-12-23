package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/** Zeichnet die Monster und Bosse aus Welt 3. */
public class FinsterGrafik {

    private static final Color SCHWARZ = Color.web("#120d18");
    private static final Color STAHL = Color.web("#2e2838");
    private static final Color STAHL_HELL = Color.web("#5a5070");
    private static final Color GLUT = Color.web("#ff2a35");

    /** Ein schwarzer Engel mit weißen Augen, 40 x 56 Pixel. */
    public static void zeichneEngel(GraphicsContext g, double x, double y, boolean nachRechts, double zeit) {
        Grafik.beginne(g, x, y, 40, nachRechts);
        double schlag = Math.sin(zeit * 6) * 10;
        g.setFill(Color.web("#c9c4ff", 0.16));
        g.fillOval(-22, -14, 84, 84);
        zeichneFederfluegel(g, 16, 20, -1, schlag, SCHWARZ);
        zeichneFederfluegel(g, 24, 20, 1, schlag, SCHWARZ);
        // Zerrissenes Gewand
        double w = Math.sin(zeit * 4) * 3;
        Grafik.zeichneFlaeche(g, Color.web("#241c30"), 11, 17, 29, 17, 33, 44, 36 + w, 58, 29 + w, 52, 24 + w, 62,
                19 + w, 53, 13 + w, 60, 9 + w, 50, 4 + w, 56, 8, 40);
        Grafik.zeichneFlaeche(g, Color.web("#3d3150"), 15, 18, 24, 18, 23, 48, 17, 48);
        Grafik.zeichneLinie(g, Color.web("#8f84b0"), 1.5, 12, 31, 28, 31);
        // Kapuze mit bleichem Gesicht und weißen Augen
        Grafik.zeichneFlaeche(g, SCHWARZ, 9, 16, 11, 3, 20, -4, 29, 3, 31, 16, 25, 21, 14, 21);
        g.setFill(Color.web("#3a3347"));
        g.fillOval(13, 2, 15, 16);
        g.setFill(Color.web("#ffffff", 0.35));
        g.fillOval(14, 6, 7, 7);
        g.fillOval(21, 6, 7, 7);
        g.setFill(Color.WHITE);
        g.fillOval(15.5, 7.5, 4, 4);
        g.fillOval(22.5, 7.5, 4, 4);
        // Zerbrochener dunkler Heiligenschein
        g.setStroke(Color.web("#8f84b0"));
        g.setLineWidth(2);
        g.strokeArc(9, -13, 22, 8, 40, 290, ArcType.OPEN);
        // Hände
        Grafik.zeichneLinie(g, Color.web("#3d3150"), 4, 27, 22, 34, 30, 40, 27);
        g.setFill(Color.web("#b7b0c9"));
        g.fillOval(38, 24, 5, 5);
        g.restore();
    }

    /** Ein Flügel aus langen Federn. seite -1 ist links, 1 ist rechts. */
    static void zeichneFederfluegel(GraphicsContext g, double x, double y, int seite, double schlag, Color farbe) {
        for (int i = 0; i < 6; i++) {
            double spitzeX = x + seite * (46 - i * 5);
            double spitzeY = y - 32 + i * 13 - schlag * (1 - i * 0.12);
            Grafik.zeichneFlaeche(g, i % 2 == 0 ? farbe : farbe.interpolate(Color.web("#8a80a8"), 0.25),
                    x, y - 4, x + seite * 24, y - 24 + i * 7 - schlag * 0.7, spitzeX, spitzeY,
                    x + seite * 22, y - 10 + i * 8 - schlag * 0.5, x, y + 8);
        }
    }

    /** Eine Walküre in Schwarz, 48 x 54 Pixel. Sie fliegt nach vorne geneigt. */
    public static void zeichneWalkuere(GraphicsContext g, double x, double y, boolean nachRechts, double zeit) {
        Grafik.beginne(g, x, y, 48, nachRechts);
        double schlag = Math.sin(zeit * 16) * 13;
        // Striche zeigen, wie schnell sie ist
        for (int i = 0; i < 4; i++) {
            Grafik.zeichneLinie(g, Color.web("#d9d3ff", 0.3), 2, -46 - i % 2 * 16, 12 + i * 11, -12, 12 + i * 11);
        }
        g.translate(24, 27);
        g.rotate(22);
        g.translate(-24, -27);
        zeichneFederfluegel(g, 16, 22, -1, schlag, Color.web("#1c1626"));
        // Beine in hohen Stiefeln, Rock aus Platten
        Grafik.zeichneLinie(g, SCHWARZ, 6, 21, 38, 13, 49, 4, 58);
        Grafik.zeichneLinie(g, STAHL, 6, 26, 38, 21, 50, 12, 61);
        Grafik.zeichneFlaeche(g, STAHL, 15, 30, 32, 30, 35, 43, 28, 40, 23, 46, 18, 40, 11, 44);
        // Brustpanzer mit silbernem Rand
        Grafik.zeichneFlaeche(g, SCHWARZ, 16, 15, 32, 15, 31, 26, 28, 33, 19, 33, 16, 26);
        Grafik.zeichneLinie(g, Color.web("#b9b3cc"), 1.6, 17, 16, 24, 24, 31, 16);
        Grafik.zeichneLinie(g, Color.web("#b9b3cc"), 1.6, 18, 32, 29, 32);
        // Lange weiße Haare, Gesicht und Helm mit Flügeln
        Grafik.zeichneFlaeche(g, Color.web("#d9d6e6"), 18, 0, 28, 2, 20, 14, 6, 20 + schlag * 0.2, -8, 18, 2, 11, 10, 8);
        g.setFill(Color.web("#e8d6cf"));
        g.fillOval(20, 0, 14, 15);
        g.setFill(GLUT);
        g.fillOval(28, 6, 4, 2.6);
        Grafik.zeichneLinie(g, Color.web("#8a2a3a"), 1.2, 29, 11.5, 32, 11.5);
        Grafik.zeichneFlaeche(g, STAHL, 18, 7, 18, -2, 26, -6, 34, -1, 35, 5, 28, 4, 24, 8);
        Grafik.zeichneFlaeche(g, Color.web("#b9b3cc"), 22, 0, 12, -16, 18, -13, 20, -19, 26, -3);
        // Speer nach vorne
        Grafik.zeichneLinie(g, Color.web("#4a4058"), 3, 4, 32, 58, 18);
        Grafik.zeichneFlaeche(g, Color.web("#d5d0e8"), 55, 15, 74, 14, 58, 22);
        Grafik.zeichneLinie(g, STAHL_HELL, 5, 29, 18, 36, 25, 41, 22);
        g.restore();
    }

    /** Eine Kugel aus Schatten, 22 x 20 Pixel. */
    public static void zeichneSchatten(GraphicsContext g, double x, double y) {
        g.setFill(Color.web("#e6e0ff", 0.4));
        g.fillOval(x - 5, y - 6, 32, 32);
        g.setFill(SCHWARZ);
        g.fillOval(x, y - 1, 22, 22);
        g.setFill(Color.web("#8a7ad6"));
        g.fillOval(x + 5, y + 3, 8, 7);
    }

    /** Der schwarze Ritter, 66 x 104 Pixel. "stoss" schiebt den Speer nach vorne. */
    public static void zeichneRitter(GraphicsContext g, double x, double y, boolean nachRechts, double schritt, double stoss) {
        Grafik.beginne(g, x, y, 66, nachRechts);
        double s = schritt * 7;
        // Zerfetzter Umhang
        Grafik.zeichneFlaeche(g, Color.web("#0d0911"), 14, 26, 52, 26, 60, 92, 52, 84, 46, 98, 38, 86, 28, 100, 20, 86,
                8, 98, 2, 84, -10, 92, 4, 56);
        // Beine mit Stacheln am Knie
        for (int seite = -1; seite <= 1; seite += 2) {
            double fuss = 33 + seite * 12 + seite * s;
            Color farbe = seite < 0 ? STAHL : STAHL.brighter();
            Grafik.zeichneFlaeche(g, farbe, 33 + seite * 4 - 8, 60, 33 + seite * 8 + 8, 60, fuss + 8, 82, fuss + 7, 98, fuss - 7, 98, fuss - 8, 80);
            Grafik.zeichneFlaeche(g, STAHL_HELL, fuss - 7, 76, fuss, 66, fuss + 7, 76, fuss, 86);
            Grafik.zeichneFlaeche(g, SCHWARZ, fuss - 8, 97, fuss + 6, 95, fuss + 17, 104, fuss - 9, 104);
            Grafik.zeichneLinie(g, GLUT, 1.2, fuss, 86, fuss, 95);
        }
        // Körper mit glühendem Kern
        Grafik.zeichneFlaeche(g, STAHL, 14, 28, 52, 28, 48, 50, 43, 66, 23, 66, 18, 50);
        Grafik.zeichneFlaeche(g, STAHL_HELL, 18, 30, 31, 30, 29, 39, 20, 41);
        Grafik.zeichneFlaeche(g, STAHL_HELL, 48, 30, 35, 30, 37, 39, 46, 41);
        g.setFill(Color.web("#ff2a35", 0.3));
        g.fillOval(18, 33, 30, 30);
        Grafik.zeichneFlaeche(g, GLUT, 33, 36, 42, 43, 39, 53, 33, 60, 27, 53, 24, 43);
        Grafik.zeichneLinie(g, Color.web("#ffd0a8"), 2, 33, 39, 30, 46, 35, 49, 32, 57);
        Grafik.zeichneFlaeche(g, SCHWARZ, 24, 64, 42, 64, 39, 88, 33, 80, 27, 88);
        // Riesige Klingen an den Schultern
        for (int seite = -1; seite <= 1; seite += 2) {
            Grafik.zeichneFlaeche(g, STAHL, 33 + seite * 14, 26, 33 + seite * 30, 20, 33 + seite * 40, 34, 33 + seite * 26, 42, 33 + seite * 15, 38);
            Grafik.zeichneFlaeche(g, STAHL_HELL, 33 + seite * 18, 26, 33 + seite * 28, 22, 33 + seite * 34, 31, 33 + seite * 22, 33);
            Grafik.zeichneFlaeche(g, STAHL, 33 + seite * 20, 24, 33 + seite * 46, 4, 33 + seite * 40, -22, 33 + seite * 58, 2,
                    33 + seite * 52, 8, 33 + seite * 60, 16, 33 + seite * 44, 18, 33 + seite * 32, 30);
            Grafik.zeichneLinie(g, GLUT, 1.4, 33 + seite * 32, 25, 33 + seite * 48, 8, 33 + seite * 44, -10);
        }
        // Helm mit Hörnern und glühenden Augen
        Grafik.zeichneFlaeche(g, STAHL, 20, 12, 25, 0, 33, -5, 41, 0, 46, 12, 43, 23, 37, 30, 29, 30, 23, 23);
        Grafik.zeichneFlaeche(g, STAHL_HELL, 30, 0, 33, -8, 36, 0, 34, 14, 32, 14);
        Grafik.zeichneFlaeche(g, SCHWARZ, 23, 10, 32, 14, 31, 18, 24, 16);
        Grafik.zeichneFlaeche(g, SCHWARZ, 43, 10, 34, 14, 35, 18, 42, 16);
        Grafik.zeichneFlaeche(g, GLUT, 24, 12, 31, 15, 30, 17, 25, 15);
        Grafik.zeichneFlaeche(g, GLUT, 42, 12, 35, 15, 36, 17, 41, 15);
        for (int i = 0; i < 5; i++) {
            Grafik.zeichneFlaeche(g, SCHWARZ, 26 + i * 3, 20, 29 + i * 3, 20, 27.5 + i * 3, 27);
        }
        Grafik.zeichneFlaeche(g, STAHL_HELL, 23, 6, 12, 0, 10, -14, 17, -24, 15, -12, 19, -5, 27, 0);
        Grafik.zeichneFlaeche(g, STAHL_HELL, 43, 6, 54, 0, 56, -14, 49, -24, 51, -12, 47, -5, 39, 0);
        // Speer mit roter Klinge, davor beide Hände
        g.translate(stoss, 0);
        Grafik.zeichneLinie(g, SCHWARZ, 6, -22, 66, 74, 54);
        Grafik.zeichneLinie(g, STAHL_HELL, 2, -22, 65, 74, 53);
        Grafik.zeichneFlaeche(g, Color.web("#ff2a35", 0.3), 66, 40, 124, 40, 78, 72);
        Grafik.zeichneFlaeche(g, STAHL, 70, 46, 64, 36, 78, 45, 82, 62, 72, 72, 74, 60);
        Grafik.zeichneFlaeche(g, GLUT, 76, 44, 96, 40, 120, 47, 98, 58, 80, 62);
        Grafik.zeichneFlaeche(g, Color.web("#ffb0a0"), 82, 47, 98, 44, 112, 47, 94, 51);
        Grafik.zeichneFlaeche(g, STAHL_HELL, -20, 62, -34, 69, -20, 70);
        Grafik.zeichneLinie(g, STAHL, 11, 8 - stoss * 0.6, 40, 4, 54, 14, 59);
        Grafik.zeichneLinie(g, STAHL.brighter(), 11, 58 - stoss * 0.6, 40, 60, 50, 52, 57);
        g.setFill(STAHL_HELL);
        g.fillOval(8, 53, 12, 12);
        g.fillOval(46, 50, 12, 12);
        g.restore();
    }

    /** Der schwarze Drache, 120 x 92 Pixel: ein Auge und zwei riesige Hörner. */
    public static void zeichneDrache(GraphicsContext g, double x, double y, boolean nachRechts, double zeit, boolean maulOffen) {
        Grafik.beginne(g, x, y, 120, nachRechts);
        Color haut = Color.web("#3d3a42");
        Color hell = Color.web("#6a6670");
        Color dunkel = Color.web("#1c1a20");
        double schlag = Math.sin(zeit * 6) * 24;
        // Roter Schein, Schwanz und hinterer Flügel
        g.setFill(Color.web("#d4201c", 0.16));
        g.fillOval(-46, -46, 220, 190);
        zeichneDrachenfluegel(g, 52, 28, schlag, dunkel);
        for (int i = 0; i < 12; i++) {
            double r = 5 + i * 1.3;
            double px = -52 + i * 7;
            double py = 62 + Math.sin(zeit * 3 - i * 0.5) * (12 - i);
            g.setFill(i % 2 == 0 ? haut : dunkel);
            g.fillOval(px - r, py - r, r * 2, r * 2);
        }
        Grafik.zeichneFlaeche(g, Color.web("#8a1414"), -50, 58, -74, 46, -66, 62, -76, 76, -50, 68);
        // Körper mit Schuppen, Bauch und Beine mit Krallen
        g.setFill(haut);
        g.fillOval(20, 30, 74, 52);
        g.setFill(hell);
        g.fillOval(42, 54, 46, 26);
        for (int i = 0; i < 10; i++) {
            g.setStroke(dunkel);
            g.setLineWidth(1.6);
            g.strokeArc(28 + i % 5 * 11, 36 + i / 5 * 10, 12, 10, 180, 180, ArcType.OPEN);
        }
        for (int i = 0; i < 2; i++) {
            double bein = 34 + i * 36;
            Grafik.zeichneLinie(g, i == 0 ? dunkel : haut, 12, bein, 70, bein - 8, 84, bein + 2, 92);
            for (int k = 0; k < 3; k++) {
                Grafik.zeichneLinie(g, Color.web("#d8cdb8"), 2.6, bein + k * 4, 92, bein + 5 + k * 5, 99);
            }
        }
        for (int i = 0; i < 5; i++) {
            Grafik.zeichneFlaeche(g, Color.web("#8a1414"), 26 + i * 12, 36 - i, 24 + i * 12, 20 - i * 2, 36 + i * 12, 34 - i);
        }
        // Hals und Kopf
        Grafik.zeichneFlaeche(g, haut, 70, 38, 84, 10, 112, 6, 116, 40, 98, 60, 80, 62);
        zeichneHorn(g, 92, 12, -1);
        Grafik.zeichneFlaeche(g, haut, 80, 14, 96, 2, 118, 6, 136, 22, 142, 34, 130, 42, 104, 44, 86, 34);
        Grafik.zeichneFlaeche(g, hell, 96, 5, 116, 8, 132, 22, 116, 18, 100, 14);
        double maul = maulOffen ? 14 : 4;
        Grafik.zeichneFlaeche(g, Color.web(maulOffen ? "#ff7a1f" : "#5a0d10"), 104, 40, 138, 34, 130, 38 + maul, 106, 42 + maul);
        Grafik.zeichneFlaeche(g, haut.darker(), 98, 40, 108, 42 + maul, 132, 38 + maul, 126, 47 + maul, 102, 52 + maul, 90, 46);
        for (int i = 0; i < 7; i++) {
            Grafik.zeichneFlaeche(g, Color.web("#efe6d0"), 108 + i * 4.4, 39 - i * 0.6, 112 + i * 4.4, 39 - i * 0.6, 110 + i * 4.4, 46 - i * 0.6);
        }
        // Das eine Auge
        g.setFill(Color.web("#ff2a1a", 0.35));
        g.fillOval(103, 11, 24, 22);
        g.setFill(Color.web("#fff3e0"));
        g.fillOval(107, 15, 16, 14);
        g.setFill(Color.web("#e01818"));
        g.fillOval(113, 17, 9, 10);
        g.setFill(Color.BLACK);
        g.fillOval(117, 18, 3, 8);
        Grafik.zeichneLinie(g, dunkel, 4, 104, 12, 124, 17);
        zeichneHorn(g, 108, 8, 1);
        zeichneDrachenfluegel(g, 44, 34, schlag, Color.web("#54202a"));
        g.restore();
    }

    /** Ein großes gebogenes Horn mit Rillen, zuerst nach hinten und dann nach vorne. */
    private static void zeichneHorn(GraphicsContext g, double x, double y, int seite) {
        Color horn = Color.web(seite > 0 ? "#37333d" : "#1c1a20");
        for (int i = 0; i <= 26; i++) {
            double t = i / 26.0;
            double u = 1 - t;
            double px = x + 3 * u * u * t * -46 + 3 * u * t * t * -44 + t * t * t * 14;
            double py = y + 3 * u * u * t * -2 + 3 * u * t * t * -64 + t * t * t * -84;
            double r = 14 - t * 12.5;
            g.setFill(horn.darker());
            g.fillOval(px - r - 1, py - r - 1, r * 2 + 2, r * 2 + 2);
            g.setFill(i % 3 == 0 ? horn.interpolate(Color.web("#b8b2c4"), 0.45) : horn);
            g.fillOval(px - r, py - r, r * 2, r * 2);
        }
    }

    private static void zeichneDrachenfluegel(GraphicsContext g, double x, double y, double schlag, Color farbe) {
        Grafik.zeichneFlaeche(g, farbe, x, y, x + 8, y - 40 - schlag, x - 30, y - 78 - schlag * 1.4, x - 34, y - 44 - schlag,
                x - 58, y - 50 - schlag, x - 48, y - 22 - schlag * 0.6, x - 66, y - 12 - schlag * 0.4, x - 34, y + 4, x - 8, y + 16);
        Color knochen = farbe.interpolate(Color.BLACK, 0.5);
        Grafik.zeichneLinie(g, knochen, 4, x, y, x + 8, y - 40 - schlag, x - 30, y - 78 - schlag * 1.4);
        Grafik.zeichneLinie(g, knochen, 2.5, x + 6, y - 38 - schlag, x - 58, y - 50 - schlag);
        Grafik.zeichneLinie(g, knochen, 2.5, x + 6, y - 36 - schlag, x - 66, y - 12 - schlag * 0.4);
    }

    /** Satan. mitte und unten sind seine Füße, bei Größe 1 ist er ca. 130 Pixel hoch, dazu kommen die Hörner. */
    public static void zeichneSatan(GraphicsContext g, double mitte, double unten, double groesse, boolean nachRechts, double zeit) {
        g.save();
        g.translate(mitte, unten);
        g.scale(nachRechts ? groesse : -groesse, groesse);
        Color haut = Color.web("#7a1a14");
        Color dunkel = Color.web("#3a0d0d");
        Color horn = Color.web("#2a1a18");
        Color lava = Color.web("#ff8a1f");
        double puls = 0.75 + Math.sin(zeit * 5) * 0.25;
        double arm = Math.sin(zeit * 2.5) * 4;
        // Feuerstrahl aus dem Kopf und Schein
        g.setFill(Color.web("#ff7a1f", 0.14));
        g.fillOval(-90, -170, 180, 180);
        Grafik.zeichneFlaeche(g, Color.web("#ffd23d", 0.35 * puls), -7, -128, 7, -128, 13, -210, -13, -210);
        Grafik.zeichneFlaeche(g, Color.web("#fff3b0", 0.7 * puls), -3, -128, 3, -128, 5, -200, -5, -200);
        // Schwanz aus Platten
        for (int i = 0; i < 13; i++) {
            double w = Math.toRadians(70 + i * 17);
            double r = 9 - i * 0.5;
            double px = -42 + Math.cos(w) * 26 - i * 1.2;
            double py = -34 + Math.sin(w) * 28;
            g.setFill(i % 2 == 0 ? dunkel : horn);
            g.fillOval(px - r, py - r, r * 2, r * 2);
        }
        // Beine mit Hufen und Dornen
        for (int seite = -1; seite <= 1; seite += 2) {
            Grafik.zeichneFlaeche(g, seite < 0 ? dunkel : haut, seite * 2, -62, seite * 24, -62, seite * 27, -40, seite * 17, -24,
                    seite * 22, -6, seite * 9, -6, seite * 7, -26, seite * 5, -42);
            Grafik.zeichneFlaeche(g, horn, seite * 23, -58, seite * 36, -66, seite * 27, -44);
            Grafik.zeichneFlaeche(g, horn, seite * 24, -44, seite * 34, -48, seite * 20, -30);
            Grafik.zeichneFlaeche(g, horn, seite * 5, -8, seite * 22, -8, seite * 28, 0, seite * 4, 0);
        }
        // Schmale Taille, breite Brust und die glühenden Rippen
        Grafik.zeichneFlaeche(g, haut, -30, -106, 30, -106, 26, -86, 16, -70, 20, -56, -20, -56, -16, -70, -26, -86);
        Grafik.zeichneFlaeche(g, Color.web("#a32a1c"), -26, -103, -4, -103, -5, -90, -20, -88);
        Grafik.zeichneFlaeche(g, Color.web("#a32a1c"), 26, -103, 4, -103, 5, -90, 20, -88);
        Color glut = Color.web("#ff8a1f", puls);
        for (int i = 0; i < 4; i++) {
            double y = -84 + i * 7;
            double b = 11 - i * 1.3;
            Grafik.zeichneLinie(g, glut, 3.4, -b, y, 0, y + 5, b, y);
            Grafik.zeichneLinie(g, Color.web("#ffe08a"), 1.2, -b + 2, y, 0, y + 4, b - 2, y);
        }
        Grafik.zeichneFlaeche(g, Color.web("#d2583a"), -17, -99, 17, -99, 13, -86, -13, -86);
        // Das Tattoo auf der Brust
        g.save();
        g.scale(nachRechts ? 1 : -1, 1);
        g.setFont(Font.font("SansSerif", FontWeight.BOLD, 12));
        g.setFill(Color.web("#14060a"));
        g.fillText("666", -12.5, -88);
        g.restore();
        // Arme mit Klingen, an den Schultern Mäuler voller Glut
        for (int seite = -1; seite <= 1; seite += 2) {
            Grafik.zeichneLinie(g, seite < 0 ? dunkel : haut, 12, seite * 31, -98, seite * 45, -78, seite * 56, -86 - arm);
            Grafik.zeichneFlaeche(g, horn, seite * 40, -84, seite * 62, -76, seite * 80, -92 - arm, seite * 66, -66, seite * 44, -68);
            for (int i = 0; i < 4; i++) {
                Grafik.zeichneLinie(g, horn, 3, seite * (54 + i * 3), -88 - arm, seite * (54 + i * 6), -104 - arm + i * 3);
            }
            Grafik.zeichneFlaeche(g, horn, seite * 22, -108, seite * 34, -118, seite * 50, -112, seite * 46, -90, seite * 30, -90);
            Grafik.zeichneFlaeche(g, horn, seite * 36, -115, seite * 46, -132, seite * 48, -108);
            Grafik.zeichneFlaeche(g, lava, seite * 31, -104, seite * 38, -109, seite * 44, -104, seite * 38, -97);
            for (int i = 0; i < 3; i++) {
                Grafik.zeichneFlaeche(g, dunkel, seite * (33 + i * 3), -107, seite * (36 + i * 3), -107, seite * (34.5 + i * 3), -101);
            }
        }
        // Kopf mit breitem Hörnerschild, Augen und Zähnen
        Grafik.zeichneFlaeche(g, haut, -11, -122, 11, -122, 12, -112, 7, -101, 0, -97, -7, -101, -12, -112);
        for (int seite = -1; seite <= 1; seite += 2) {
            Grafik.zeichneFlaeche(g, horn, 0, -132, seite * 14, -132, seite * 34, -128, seite * 54, -136, seite * 64, -152,
                    seite * 60, -130, seite * 44, -118, seite * 24, -117, seite * 10, -119);
            Grafik.zeichneLinie(g, Color.web("#6b463a"), 1.6, seite * 12, -128, seite * 34, -124, seite * 54, -131);
            Grafik.zeichneFlaeche(g, horn, seite * 5, -130, seite * 11, -146, seite * 14, -129);
            Grafik.zeichneFlaeche(g, Color.web("#ffd23d"), seite * 2, -115, seite * 9, -118, seite * 8, -113);
        }
        Grafik.zeichneFlaeche(g, Color.web("#ff7a1f"), -7, -109, 7, -109, 4, -102, -4, -102);
        for (int i = 0; i < 5; i++) {
            Grafik.zeichneFlaeche(g, Color.web("#ffe9b0"), -7 + i * 3, -110, -4 + i * 3, -110, -5.5 + i * 3, -105);
        }
        g.restore();
    }
}
