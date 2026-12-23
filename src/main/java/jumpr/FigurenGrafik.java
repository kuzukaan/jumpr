package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Zeichnet Aura, Waffen und Geschosse der Spielfiguren, den Körper zeichnet die HeldenGrafik. Alle schauen nach rechts, für links wird gespiegelt. */
public class FigurenGrafik {

    /** 0 = Kurde, 1 = Armenier, 2 = Araber, 3 = blonder Mann in Tracht, 4 = Frau. */
    public static final int FIGUREN = 5;
    static final int BLOND = 3;
    static final int FRAU = 4;

    private static final Color STAHL = Color.web("#d5dce6");
    /** So stark wird das große Feld der HeldenGrafik verkleinert. */
    private static final double MASSSTAB = 0.27;

    /** Eine Figur, die nur dasteht, zum Beispiel im Menü. */
    public static void zeichneStehend(GraphicsContext g, double mitte, double unten, double groesse, int figur) {
        zeichneSpieler(g, mitte, unten, groesse, true, figur, 0, Waffe.KEINE, Pose.STEHT);
    }

    /** Eine Karte in der Auswahl für ein neues Spiel. */
    public static void zeichneAuswahl(GraphicsContext g, double x, double y, int figur, boolean gewaehlt) {
        g.setFill(gewaehlt ? Color.web("#ffe9a3") : Color.web("#e6e3ee"));
        g.fillRoundRect(x, y, 70, 106, 14, 14);
        zeichneStehend(g, x + 35, y + 101, 1.4, figur);
    }

    /** Zeichnet Aura, Figur und Waffe. Der Nullpunkt liegt zwischen den Füßen, oben ist negativ. */
    public static void zeichneSpieler(GraphicsContext g, double mitte, double unten, double groesse,
            boolean nachRechts, int figur, double superZeit, Waffe waffe, Pose pose) {
        boolean istSuper = superZeit > 0;
        g.save();
        g.translate(mitte, unten);
        g.scale(nachRechts ? groesse : -groesse, groesse);
        if (istSuper) {
            zeichneAura(g, superZeit);
        }
        beginneHeld(g);
        HeldenGrafik.zeichne(g, figur, pose, istSuper, waffe != Waffe.KEINE);
        g.restore();
        // Während der Energiewelle sind die Hände leer
        if (!istSuper || !pose.greiftAn()) {
            zeichneWaffe(g, waffe, figur, pose.greiftAn());
        }
        g.restore();
    }

    /** Nur der Kopf mit Hut oder Haaren, für die Verwandlung am Ende. */
    public static void zeichneNurKopf(GraphicsContext g, double mitte, double unten, double groesse, int figur) {
        g.save();
        g.translate(mitte, unten);
        g.scale(groesse, groesse);
        beginneHeld(g);
        HeldenGrafik.zeichneKopfMitHut(g, figur, Pose.STEHT, false);
        g.restore();
        g.restore();
    }

    /** Stellt auf das große Feld der HeldenGrafik um. Danach braucht es restore(). */
    private static void beginneHeld(GraphicsContext g) {
        g.save();
        g.scale(MASSSTAB, MASSSTAB);
        g.translate(-100, -235);
    }

    private static void zeichneAura(GraphicsContext g, double superZeit) {
        // Kurz vor dem Ende flackert die Aura
        if (superZeit < 1.5 && (int) (superZeit * 10) % 2 == 0) {
            return;
        }
        double flackern = Math.sin(superZeit * 25) * 3;
        g.setFill(Color.web("#ffe14d", 0.35));
        g.fillOval(-34 - flackern / 2, -76 - flackern, 68 + flackern, 80 + flackern);
        g.setFill(Color.web("#fff3a0", 0.5));
        for (int i = -2; i <= 2; i++) {
            double spitze = -88 + Math.abs(i) * 11 - flackern * (i % 2 == 0 ? 1 : -1);
            g.fillPolygon(new double[] {i * 11 - 8, i * 12, i * 11 + 8}, new double[] {0, spitze, 0}, 3);
        }
    }

    /** Beim Reiten wird die Waffe erst nach dem Wolf gezeichnet, sonst verdeckt er sie. */
    public static void zeichneWaffeVorne(GraphicsContext g, double mitte, double unten, double groesse,
            boolean nachRechts, int figur, Waffe waffe, boolean greiftAn) {
        g.save();
        g.translate(mitte, unten);
        g.scale(nachRechts ? groesse : -groesse, groesse);
        zeichneWaffe(g, waffe, figur, greiftAn);
        g.restore();
    }

    private static void zeichneWaffe(GraphicsContext g, Waffe waffe, int figur, boolean greiftAn) {
        if (waffe == Waffe.KEINE) {
            return;
        }
        if (waffe == Waffe.BAZOOKA) {
            zeichneBazooka(g, -8, -25);
        } else if (waffe == Waffe.SCHWERTER) {
            zeichneSchwert(g, 17, -15, greiftAn ? 85 : 48);
            zeichneSchwert(g, 13, -13, greiftAn ? 55 : 24);
        } else if (waffe == Waffe.GOETTERSCHWERT) {
            zeichneGoetterschwert(g, 17, -15, greiftAn ? 88 : 38);
        } else if (waffe == Waffe.REVOLVER) {
            zeichneRevolver(g, 17, -18, greiftAn);
        } else if (waffe == Waffe.SAMURAISCHWERT) {
            zeichneSamuraischwert(g, 17, -15, greiftAn ? 80 : 26);
        }
        beginneHeld(g);
        HeldenGrafik.zeichneHandAmGriff(g, figur);
        g.restore();
    }

    private static void zeichneBazooka(GraphicsContext g, double x, double y) {
        g.setFill(Color.web("#4d5b3c"));
        g.fillRoundRect(x, y, 38, 9, 4, 4);
        g.setFill(Color.web("#2f3826"));
        g.fillRect(x + 34, y - 1.5, 6, 12);
        g.fillRect(x - 2, y - 1, 5, 11);
        g.fillRect(x + 21, y + 8, 4, 7);
    }

    /** Ein gebogenes Schwert mit gespaltener Spitze. Der Nullpunkt ist der Griff, Winkel 0 zeigt nach oben. */
    private static void zeichneSchwert(GraphicsContext g, double x, double y, double winkel) {
        g.save();
        g.translate(x, y);
        g.rotate(winkel);
        g.beginPath();
        g.moveTo(-2, -4);
        g.quadraticCurveTo(-4, -20, 0, -38);
        g.lineTo(3, -27);
        g.lineTo(10, -36);
        g.quadraticCurveTo(5, -20, 2.5, -4);
        g.closePath();
        // Zuerst der leuchtende Rand, dann die Klinge
        g.setStroke(Color.web("#7df3ff", 0.4));
        g.setLineWidth(7);
        g.stroke();
        g.setStroke(Color.web("#c8fbff", 0.9));
        g.setLineWidth(2.5);
        g.stroke();
        g.setFill(STAHL);
        g.fill();
        g.setFill(Color.web("#d9a520"));
        g.fillRoundRect(-5, -5, 11, 2.6, 2, 2);
        g.fillRoundRect(-1.3, -3, 3, 8, 2, 2);
        g.restore();
    }

    /** Das Samurai-Schwert mit glühend roter Klinge. Der Nullpunkt ist der Griff, Winkel 0 zeigt nach oben. */
    private static void zeichneSamuraischwert(GraphicsContext g, double x, double y, double winkel) {
        g.save();
        g.translate(x, y);
        g.rotate(winkel);
        // Zuerst der rote Schein, dann der dunkle Rücken und die rote Schneide
        zeichneKlinge(g, 13, Color.web("#ff1f2f", 0.25));
        zeichneKlinge(g, 5.4, Color.web("#1c1218"));
        g.save();
        g.translate(1.3, 0);
        zeichneKlinge(g, 3.6, Color.web("#d4141f"));
        g.restore();
        // Helle Glut läuft in Wellen über die Schneide
        for (int i = 0; i < 6; i++) {
            double oben = -14 - i * 10;
            double bogen = 2.2 + i * i * 0.36;
            Grafik.zeichneFlaeche(g, Color.web(i % 2 == 0 ? "#ff8a7a" : "#ff4a4a"), bogen, oben,
                    bogen + 2.4, oben - 4, bogen + 1.4, oben - 9, bogen - 0.4, oben - 5);
        }
        // Runde Parierscheibe und umwickelter dunkler Griff
        g.setFill(Color.web("#6b5a48"));
        g.fillRoundRect(-6, -7, 13, 3, 3, 3);
        Grafik.zeichneLinie(g, Color.web("#23232e"), 4.4, 0, -3, -1.5, 14);
        for (int i = 0; i < 4; i++) {
            Grafik.zeichneLinie(g, Color.web("#7d7f94"), 1, -2, 1 + i * 3.6, 1.4, -1 + i * 3.6);
        }
        g.setFill(Color.web("#6b5a48"));
        g.fillRoundRect(-4, 14, 5, 3, 2, 2);
        g.restore();
    }

    /** Die gebogene Klinge läuft nach oben spitz zu. */
    private static void zeichneKlinge(GraphicsContext g, double dicke, Color farbe) {
        g.setFill(farbe);
        g.beginPath();
        g.moveTo(-dicke / 2, -6);
        g.quadraticCurveTo(-dicke / 2, -44, 16, -78);
        g.quadraticCurveTo(dicke / 2 + 4, -44, dicke / 2, -6);
        g.closePath();
        g.fill();
    }

    /** Das Samurai-Schwert fällt mit der Spitze nach unten vom Himmel. */
    public static void zeichneFallendesSamuraischwert(GraphicsContext g, double mitte, double unten) {
        g.setFill(Color.web("#ff1f2f", 0.2));
        g.fillRect(mitte - 34, unten - 700, 68, 700);
        g.setFill(Color.web("#ff8a7a", 0.3));
        g.fillRect(mitte - 15, unten - 700, 30, 700);
        g.save();
        g.translate(mitte + 8, unten);
        g.scale(1.5, 1.5);
        zeichneSamuraischwert(g, 0, -76, 180);
        g.restore();
    }

    /** Der Dämonenrevolver zeigt nach rechts, der Nullpunkt ist die Hand am Griff. */
    private static void zeichneRevolver(GraphicsContext g, double x, double y, boolean schiesst) {
        g.save();
        g.translate(x, y);
        // Beim Schuss schlägt er nach oben
        g.rotate(schiesst ? -14 : 0);
        // Heißer Schein um den Lauf
        g.setFill(Color.web("#ff5a1f", 0.22));
        g.fillOval(-6, -24, 60, 34);
        g.setFill(Color.web("#ffb52e", 0.25));
        g.fillOval(4, -17, 44, 20);
        Color gold = Color.web("#d9a520");
        Color rune = Color.web("#ff2a4a");
        // Weißer Griff mit goldenem Ende
        Grafik.zeichneFlaeche(g, Color.web("#f7ecd8"), 6, -11, 9, -3, 2, 1, -2, 9, -8, 7, -5, -3, 0, -10);
        Grafik.zeichneFlaeche(g, gold, -1, 6, -3, 12, -11, 9, -8, 4);
        g.setFill(gold);
        g.fillOval(-1.5, -5, 4, 5);
        // Abzug
        g.setStroke(Color.web("#2b2226"));
        g.setLineWidth(1.4);
        g.strokeOval(6, -4, 8, 7);
        Grafik.zeichneLinie(g, gold, 1.6, 10, -4, 9, 0);
        // Breiter Lauf, vorne mit zwei Spitzen
        Grafik.zeichneFlaeche(g, Color.web("#2b2226"), 13, -15, 18, -18, 50, -18, 46, -9, 50, 1, 18, 1, 13, -3);
        Grafik.zeichneFlaeche(g, Color.web("#a39a94"), 14, -14, 18, -17, 48, -17, 45, -10, 18, -10);
        Grafik.zeichneFlaeche(g, Color.web("#8a807c"), 14, -4, 18, -8, 45, -8, 48, 0, 18, 0);
        // Glühende Rille in der Mitte
        Grafik.zeichneLinie(g, Color.web("#ff8a1f"), 2.4, 18, -9, 45, -9);
        Grafik.zeichneLinie(g, Color.web("#fff0a8"), 1, 18, -9, 45, -9);
        // Rote Runen, oben kleine und unten große
        for (int i = 0; i < 5; i++) {
            double rx = 21 + i * 5;
            Grafik.zeichneLinie(g, rune, 0.9, rx, -15.5, rx, -11.5);
            Grafik.zeichneLinie(g, rune, 0.9, rx - 1.4, -14.5 + i % 2 * 2, rx + 1.6, -13);
            g.setStroke(rune);
            g.setLineWidth(1);
            if (i % 2 == 0) {
                g.strokeOval(rx - 2, -6, 4, 4);
            } else {
                g.strokeLine(rx - 1.8, -6, rx + 1.8, -2);
                g.strokeLine(rx + 1.8, -6, rx - 1.8, -2);
            }
        }
        Grafik.zeichneLinie(g, rune, 0.9, 19, -4, 44, -4);
        // Goldener Rahmen mit leuchtendem Kristall
        Grafik.zeichneFlaeche(g, gold, 1, -12, 5, -17, 17, -17, 19, -9, 16, -3, 6, -3);
        Grafik.zeichneFlaeche(g, Color.web("#5a2a0c"), 5, -11, 8, -14.5, 14, -14.5, 16, -10, 13, -6, 7, -6);
        Grafik.zeichneFlaeche(g, Color.web("#ff9d1f"), 6, -10, 9, -13.5, 14, -12.5, 15, -9.5, 11, -7);
        Grafik.zeichneFlaeche(g, Color.web("#fff0a8"), 8, -11, 10, -13, 13, -12, 11, -10.5);
        // Hitze steigt vom Lauf auf
        for (int i = 0; i < 3; i++) {
            Grafik.zeichneFlaeche(g, Color.web("#ff7a1f", 0.75), 24 + i * 8, -18, 26 + i * 8, -25 - i % 2 * 3, 28 + i * 8, -18);
        }
        if (schiesst) {
            Grafik.zeichneFlaeche(g, Color.web("#ff7a1f"), 47, -9, 54, -20, 57, -13, 70, -9, 57, -5, 54, 2);
            Grafik.zeichneFlaeche(g, Color.web("#fff0a8"), 48, -9, 54, -13, 62, -9, 54, -5);
        }
        g.restore();
    }

    /** Der Revolver schwebt leuchtend über dem Boden, bis man ihn nimmt. */
    public static void zeichneFallendenRevolver(GraphicsContext g, double mitte, double unten) {
        g.setFill(Color.web("#ff5a1f", 0.2));
        g.fillRect(mitte - 34, unten - 600, 68, 600);
        g.setFill(Color.web("#ffb52e", 0.3));
        g.fillRect(mitte - 16, unten - 600, 32, 600);
        g.fillOval(mitte - 52, unten - 62, 104, 66);
        g.save();
        g.translate(mitte - 28, unten - 16);
        g.scale(1.3, 1.3);
        zeichneRevolver(g, 0, 0, false);
        g.restore();
    }

    /** Eine glühende Kugel, 24 x 20 Pixel, mit Feuerschweif. */
    public static void zeichneKugel(GraphicsContext g, double x, double y, boolean nachRechts) {
        Grafik.beginne(g, x, y, 24, nachRechts);
        Grafik.zeichneFlaeche(g, Color.web("#ff5a1f", 0.6), 16, 2, -30, 10, 16, 18);
        Grafik.zeichneFlaeche(g, Color.web("#ffb52e", 0.8), 16, 5, -14, 10, 16, 15);
        g.setFill(Color.web("#ff2a4a"));
        g.fillOval(6, 2, 18, 16);
        g.setFill(Color.web("#fff0a8"));
        g.fillOval(12, 5, 10, 9);
        g.restore();
    }

    /** Das Götterschwert: außen weiß, innen blau. Der Nullpunkt ist der Griff, Winkel 0 zeigt nach oben. */
    private static void zeichneGoetterschwert(GraphicsContext g, double x, double y, double winkel) {
        g.save();
        g.translate(x, y);
        g.rotate(winkel);
        // Blauer Schein um die Klinge
        Grafik.zeichneFlaeche(g, Color.web("#6cc8ff", 0.3), -12, -8, -18, -30, -15, -72, 0, -100, 15, -72, 18, -30, 12, -8);
        // Weiße Klinge mit Zacken, die rechte Seite liegt im Schatten
        Grafik.zeichneFlaeche(g, Color.WHITE, 0, -8, -6, -10, -15, -19, -7.5, -24, -7, -34, -11, -40, -8.5, -44, -10.5, -70, 0, -90);
        Grafik.zeichneFlaeche(g, Color.web("#ccd8ea"), 0, -8, 6, -10, 15, -19, 7.5, -24, 7, -34, 11, -40, 8.5, -44, 10.5, -70, 0, -90);
        // Blaues Inneres, oben heller
        Grafik.zeichneFlaeche(g, Color.web("#1f6fe0"), -4, -14, 4, -14, 4.6, -68, 0, -77, -4.6, -68);
        Grafik.zeichneFlaeche(g, Color.web("#5cc4ff"), -4, -14, 0, -14, 0, -77, -4.6, -68);
        Grafik.zeichneFlaeche(g, Color.web("#dff6ff"), -3, -64, 3, -64, 0, -76);
        // Dunkler Griff mit gebogener Parierstange und blauen Steinen
        Color dunkel = Color.web("#2b2e3a");
        Grafik.zeichneFlaeche(g, dunkel, 0, -4, -9, -4, -16, -9, -15, -16, -9, -10, 0, -12, 9, -10, 15, -16, 16, -9, 9, -4);
        Grafik.zeichneLinie(g, dunkel, 4, 0, -5, 0, 9);
        g.setFill(dunkel);
        g.fillOval(-4, 8, 8, 8);
        g.setFill(Color.web("#5cc4ff"));
        g.fillOval(-2.2, 9.8, 4.4, 4.4);
        Grafik.zeichneFlaeche(g, Color.web("#5cc4ff"), 0, -12, 3, -8, 0, -4, -3, -8);
        g.restore();
    }

    /** Das Götterschwert fällt mit der Spitze nach unten vom Himmel. */
    public static void zeichneFallendesSchwert(GraphicsContext g, double mitte, double unten) {
        // Lichtstrahl bis zum Himmel
        g.setFill(Color.web("#bfe6ff", 0.25));
        g.fillRect(mitte - 42, unten - 700, 84, 700);
        g.setFill(Color.web("#ffffff", 0.35));
        g.fillRect(mitte - 20, unten - 700, 40, 700);
        g.save();
        g.translate(mitte, unten);
        g.scale(1.6, 1.6);
        zeichneGoetterschwert(g, 0, -84, 180);
        g.restore();
    }

    /** Eine Kiste, auf der man die Waffe sieht. */
    public static void zeichneKiste(GraphicsContext g, double x, double y, Waffe waffe) {
        // Ein Lichtstrahl, damit man die Kiste sofort sieht
        g.setFill(Color.web("#ffe98a", 0.25));
        g.fillRect(x - 6, y - 160, 54, 202);
        g.setFill(Color.web("#fff6cf", 0.3));
        g.fillRect(x + 6, y - 160, 30, 202);
        g.setFill(Color.web("#9a6233"));
        g.fillRoundRect(x, y, 42, 42, 5, 5);
        g.setFill(Color.web("#c98d55"));
        g.fillRect(x + 5, y + 5, 32, 32);
        g.setStroke(Color.web("#6e4320"));
        g.setLineWidth(2);
        g.strokeRoundRect(x + 1, y + 1, 40, 40, 5, 5);
        if (waffe == Waffe.BAZOOKA) {
            zeichneBazooka(g, x + 2, y + 15);
        } else {
            zeichneSchwert(g, x + 11, y + 37, 20);
            zeichneSchwert(g, x + 30, y + 37, -20);
        }
    }

    public static void zeichneRakete(GraphicsContext g, double x, double y, boolean nachRechts) {
        g.save();
        g.translate(nachRechts ? x : x + 26, y);
        g.scale(nachRechts ? 1 : -1, 1);
        g.setFill(Color.web("#ff9d2e"));
        g.fillPolygon(new double[] {4, -12, 4}, new double[] {5, 10, 15}, 3);
        g.setFill(Color.web("#5b6b49"));
        g.fillRoundRect(2, 5, 18, 10, 4, 4);
        g.setFill(Color.web("#e8405a"));
        g.fillPolygon(new double[] {18, 28, 18}, new double[] {4, 10, 16}, 3);
        g.restore();
    }

    /** Eine blaue Energiewelle, 60 x 20 Pixel. Winkel 0 zeigt nach rechts, x und y sind die Mitte. */
    public static void zeichneEnergiewelle(GraphicsContext g, double x, double y, double winkel) {
        g.save();
        g.translate(x, y);
        g.rotate(winkel);
        g.translate(-30, -10);
        g.setFill(Color.web("#2f8dff", 0.35));
        g.fillRoundRect(-26, 1, 70, 18, 18, 18);
        g.fillOval(26, -7, 38, 34);
        g.setFill(Color.web("#6cc8ff", 0.8));
        g.fillRoundRect(-14, 5, 58, 10, 10, 10);
        g.fillOval(32, -2, 28, 24);
        g.setFill(Color.WHITE);
        g.fillRoundRect(0, 8, 44, 4, 4, 4);
        g.fillOval(38, 3, 16, 14);
        g.restore();
    }
}
