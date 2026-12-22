package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;

/** Zeichnet die drei Spielfiguren und ihre Waffen. Alle schauen nach rechts, für links wird gespiegelt. */
public class FigurenGrafik {

    /** 0 = Kurde, 1 = Aramäer, 2 = Araber. */
    public static final int FIGUREN = 3;

    private static final Color HAUT = Color.web("#e0ac7e");
    private static final Color DUNKEL = Color.web("#2b2440");
    private static final Color GOLD = Color.web("#ffd83d");
    private static final Color STAHL = Color.web("#d5dce6");
    private static final Color[] HAARE = {Color.web("#231a16"), Color.web("#7a4a24"), Color.web("#231a16")};
    private static final Color[] KLEIDUNG = {Color.web("#69704a"), Color.web("#f4efe2"), Color.web("#fbfbfb")};
    private static final Color[] HOSE = {Color.web("#5c6340"), Color.web("#3b4a78"), Color.web("#fbfbfb")};

    /** Eine Figur, die nur dasteht, zum Beispiel im Menü. */
    public static void zeichneStehend(GraphicsContext g, double mitte, double unten, double groesse, int figur) {
        zeichneSpieler(g, mitte, unten, groesse, true, 0, figur, 0, Waffe.KEINE, false);
    }

    /** Eine Karte in der Auswahl für ein neues Spiel. */
    public static void zeichneAuswahl(GraphicsContext g, double x, double y, int figur, boolean gewaehlt) {
        g.setFill(gewaehlt ? Color.web("#ffe9a3") : Color.web("#e6e3ee"));
        g.fillRoundRect(x, y, 84, 106, 14, 14);
        zeichneStehend(g, x + 42, y + 100, 1.75, figur);
    }

    /**
     * Zeichnet die Spielfigur. Der Nullpunkt liegt zwischen den Füßen, oben ist negativ.
     * "schritt" geht von -1 bis 1 und bewegt Arme und Beine.
     */
    public static void zeichneSpieler(GraphicsContext g, double mitte, double unten, double groesse,
            boolean nachRechts, double schritt, int figur, double superZeit, Waffe waffe, boolean greiftAn) {
        boolean istSuper = superZeit > 0;
        g.save();
        g.translate(mitte, unten);
        g.scale(nachRechts ? groesse : -groesse, groesse);
        if (istSuper) {
            zeichneAura(g, superZeit);
        }
        zeichneBeine(g, figur, schritt);
        zeichneArm(g, figur, -9, -schritt, istSuper);
        zeichneOberkoerper(g, figur, istSuper);
        zeichneArm(g, figur, 8, schritt, istSuper);
        zeichneKopf(g, figur, istSuper);
        zeichneWaffe(g, waffe, greiftAn);
        g.restore();
    }

    private static void zeichneAura(GraphicsContext g, double superZeit) {
        // Kurz vor dem Ende flackert die Aura
        if (superZeit < 1.5 && (int) (superZeit * 10) % 2 == 0) {
            return;
        }
        double flackern = Math.sin(superZeit * 25) * 3;
        g.setFill(Color.web("#ffe14d", 0.35));
        g.fillOval(-30 - flackern / 2, -64 - flackern, 60 + flackern, 70 + flackern);
        g.setFill(Color.web("#fff3a0", 0.5));
        for (int i = -2; i <= 2; i++) {
            double spitze = -72 + Math.abs(i) * 11 - flackern * (i % 2 == 0 ? 1 : -1);
            g.fillPolygon(new double[] {i * 11 - 8, i * 12, i * 11 + 8}, new double[] {-6, spitze, -6}, 3);
        }
    }

    private static void zeichneBeine(GraphicsContext g, int figur, double schritt) {
        double weite = schritt * 5;
        g.setFill(HOSE[figur]);
        if (figur == 2) {
            // Das lange Gewand verdeckt die Beine
            g.fillPolygon(new double[] {-9, 9, 12, -12}, new double[] {-22, -22, -3, -3}, 4);
        } else {
            g.fillRoundRect(-11 + weite, -17, 11, 15, 8, 8);
            g.fillRoundRect(0 - weite, -17, 11, 15, 8, 8);
            g.fillRoundRect(-11, -20, 22, 11, 9, 9);
        }
        g.setFill(Color.web("#4a2d1d"));
        g.fillRoundRect(-9 + weite, -4, 11, 4, 4, 4);
        g.fillRoundRect(1 - weite, -4, 11, 4, 4, 4);
    }

    private static void zeichneArm(GraphicsContext g, int figur, double x, double schritt, boolean istSuper) {
        double hand = x + schritt * 4;
        g.setStroke(istSuper ? HAUT : KLEIDUNG[figur].darker());
        g.setLineWidth(istSuper ? 9 : 6);
        g.strokeLine(istSuper ? x * 1.4 : x, -27, istSuper ? hand * 1.5 : hand, -18);
        g.setFill(HAUT);
        g.fillOval((istSuper ? hand * 1.5 : hand) - 3, -18, 6, 6);
    }

    private static void zeichneOberkoerper(GraphicsContext g, int figur, boolean istSuper) {
        double breit = istSuper ? 13 : 9;
        g.setFill(KLEIDUNG[figur]);
        g.fillPolygon(new double[] {-breit, breit, 9, -9}, new double[] {-31, -31, -16, -16}, 4);
        if (figur == 0) {
            // Westenkanten und der gemusterte Gürtel
            g.setStroke(Color.web("#474d30"));
            g.setLineWidth(1.2);
            g.strokeLine(-2, -31, -2, -20);
            g.strokeLine(3, -31, 3, -20);
            zeichneMuster(g, -10, -21, 20, 5, Color.web("#b3262e"), Color.web("#f0c04a"));
        } else if (figur == 1) {
            // Bestickte Weste über dem hellen Hemd
            g.setFill(Color.web("#8c2233"));
            g.fillPolygon(new double[] {-breit, -2, -3, -9}, new double[] {-31, -31, -16, -16}, 4);
            g.fillPolygon(new double[] {4, breit, 9, 5}, new double[] {-31, -31, -16, -16}, 4);
            g.setStroke(GOLD);
            g.setLineWidth(1.2);
            g.strokeLine(-2, -31, -3, -17);
            g.strokeLine(4, -31, 5, -17);
            zeichneMuster(g, -10, -19, 20, 4, Color.web("#2f6f73"), GOLD);
        } else {
            g.setStroke(Color.web("#cfd3da"));
            g.setLineWidth(1);
            g.strokeLine(3, -30, 3, -6);
        }
        if (istSuper) {
            // Brustmuskeln
            g.setStroke(Color.web("#2b2440", 0.45));
            g.setLineWidth(1.3);
            g.strokeArc(-9, -32, 9, 8, 180, 180, ArcType.OPEN);
            g.strokeArc(1, -32, 9, 8, 180, 180, ArcType.OPEN);
        }
    }

    /** Ein Streifen mit kleinen Rauten, wie auf einem gewebten Tuch. */
    private static void zeichneMuster(GraphicsContext g, double x, double y, double breite, double hoehe,
            Color grund, Color raute) {
        g.setFill(grund);
        g.fillRoundRect(x, y, breite, hoehe, 3, 3);
        g.setFill(raute);
        double halb = hoehe / 2;
        for (double mitte = x + 3; mitte < x + breite - 1; mitte += 5) {
            g.fillPolygon(new double[] {mitte - 1.8, mitte, mitte + 1.8, mitte},
                    new double[] {y + halb, y + 0.6, y + halb, y + hoehe - 0.6}, 4);
        }
    }

    private static void zeichneKopf(GraphicsContext g, int figur, boolean istSuper) {
        if (figur == 2 && !istSuper) {
            // Das Tuch fällt hinten über die Schultern
            g.setFill(Color.web("#e9ebef"));
            g.fillRoundRect(-13, -47, 15, 24, 9, 9);
        }
        g.setFill(HAUT);
        g.fillOval(-9, -48, 20, 19);

        // Bart: untere Hälfte vom Gesicht, dazu ein Oberlippenbart
        g.setFill(HAARE[figur]);
        g.fillArc(-9, -48, 20, 19.5, 185, 170, ArcType.CHORD);
        g.setFill(HAUT);
        g.fillOval(-2, -43, 12, 7);
        g.setStroke(Color.web("#8a4b3a"));
        g.setLineWidth(1.2);
        g.strokeLine(4, -34.5, 8, -34.5);

        // Auge und Augenbraue
        g.setFill(Color.WHITE);
        g.fillOval(3, -43, 5, 5);
        g.setFill(istSuper ? Color.web("#18b8a8") : DUNKEL);
        g.fillOval(5, -42.5, 3, 4);
        g.setStroke(istSuper ? GOLD : HAARE[figur]);
        g.setLineWidth(1.6);
        g.strokeLine(2, -44, 8, istSuper ? -42.5 : -44.5);

        if (istSuper) {
            zeichneStachelhaare(g);
        } else if (figur == 0) {
            zeichneTurban(g);
        } else if (figur == 1) {
            g.setFill(HAARE[1]);
            g.fillArc(-10, -51, 21, 19, 15, 200, ArcType.CHORD);
            g.fillOval(-11, -46, 7, 11);
            g.fillOval(0, -52, 11, 7);
        } else {
            g.setFill(Color.WHITE);
            g.fillArc(-11, -52, 23, 19, 0, 200, ArcType.CHORD);
            g.setFill(Color.web("#1b1b1f"));
            g.fillRoundRect(-11, -46.5, 22, 2.2, 2, 2);
            g.fillRoundRect(-11, -49.5, 21, 2.2, 2, 2);
        }
    }

    private static void zeichneTurban(GraphicsContext g) {
        g.setFill(Color.web("#2a2326"));
        g.fillOval(-12, -54, 24, 13);
        zeichneMuster(g, -12, -48, 24, 5, Color.web("#8c2230"), Color.web("#f3e3c0"));
        g.setFill(Color.web("#8c2230"));
        g.fillPolygon(new double[] {-11, -6, -13}, new double[] {-46, -44, -33}, 3);
    }

    private static void zeichneStachelhaare(GraphicsContext g) {
        g.setFill(GOLD);
        g.fillPolygon(new double[] {-10, -17, -11, -15, -7, -6, 0, 5, 6, 13, 10, 11},
                new double[] {-38, -47, -47, -58, -53, -66, -55, -65, -54, -57, -48, -45}, 12);
        g.setStroke(Color.web("#e0a400"));
        g.setLineWidth(1);
        g.strokeLine(-6, -60, -4, -48);
        g.strokeLine(4, -60, 3, -48);
    }

    private static void zeichneWaffe(GraphicsContext g, Waffe waffe, boolean greiftAn) {
        if (waffe == Waffe.BAZOOKA) {
            zeichneBazooka(g, -14, -31);
        } else if (waffe == Waffe.SCHWERTER) {
            zeichneSchwert(g, 11, -17, greiftAn ? 85 : 25);
            zeichneSchwert(g, 7, -15, greiftAn ? 55 : -5);
        }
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
        g.setFill(STAHL);
        g.setStroke(Color.web("#7d8796"));
        g.setLineWidth(0.8);
        g.beginPath();
        g.moveTo(-2, -4);
        g.quadraticCurveTo(-4, -20, 0, -38);
        g.lineTo(3, -27);
        g.lineTo(10, -36);
        g.quadraticCurveTo(5, -20, 2.5, -4);
        g.closePath();
        g.fill();
        g.stroke();
        g.setFill(Color.web("#d9a520"));
        g.fillRoundRect(-5, -5, 11, 2.6, 2, 2);
        g.fillRoundRect(-1.3, -3, 3, 8, 2, 2);
        g.restore();
    }

    /** Eine Kiste, auf der man die Waffe sieht. */
    public static void zeichneKiste(GraphicsContext g, double x, double y, Waffe waffe) {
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
}
