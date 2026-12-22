package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;

/** Zeichnet die drei Spielfiguren und ihre Waffen. Alle schauen nach rechts, für links wird gespiegelt. */
public class FigurenGrafik {

    /** 0 = Kurde, 1 = Armenier, 2 = Araber. */
    public static final int FIGUREN = 3;

    private static final Color HAUT = Color.web("#d9a272");
    private static final Color HAUT_SCHATTEN = Color.web("#b57d52");
    private static final Color DUNKEL = Color.web("#241c22");
    private static final Color GOLD = Color.web("#ffd83d");
    private static final Color BORTE = Color.web("#d8a93a");
    private static final Color STAHL = Color.web("#d5dce6");
    private static final Color SCHATTEN = Color.web("#1a1026", 0.2);
    private static final Color[] HAARE = {Color.web("#231a16"), Color.web("#6b4023"), Color.web("#1d1614")};
    private static final Color[] AERMEL = {Color.web("#666d48"), Color.web("#3f7f9e"), Color.web("#f1f2f5")};
    private static final Color[] HOSE = {Color.web("#565d3c"), Color.web("#5f8796"), Color.web("#fafafa")};

    /** Eine Figur, die nur dasteht, zum Beispiel im Menü. */
    public static void zeichneStehend(GraphicsContext g, double mitte, double unten, double groesse, int figur) {
        zeichneSpieler(g, mitte, unten, groesse, true, 0, figur, 0, Waffe.KEINE, false);
    }

    /** Eine Karte in der Auswahl für ein neues Spiel. */
    public static void zeichneAuswahl(GraphicsContext g, double x, double y, int figur, boolean gewaehlt) {
        g.setFill(gewaehlt ? Color.web("#ffe9a3") : Color.web("#e6e3ee"));
        g.fillRoundRect(x, y, 84, 106, 14, 14);
        zeichneStehend(g, x + 42, y + 101, 1.6, figur);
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
        zeichneArm(g, figur, -7, -schritt, istSuper, istSuper && greiftAn);
        zeichneOberkoerper(g, figur, istSuper);
        zeichneKopf(g, figur, istSuper);
        zeichneArm(g, figur, 6, schritt, istSuper, istSuper && greiftAn);
        if (!istSuper) {
            zeichneWaffe(g, waffe, greiftAn);
        }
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
        zeichneBein(g, figur, -3 - schritt * 5, HOSE[figur].darker());
        zeichneBein(g, figur, 3 + schritt * 5, HOSE[figur]);
        if (figur == 0) {
            // Die weite Hose ist oben breit und unten eng
            Grafik.zeichneFlaeche(g, HOSE[0], -7, -21, 7, -21, 9, -10, 3, -8, 0, -11, -3, -8, -9, -10);
        } else if (figur == 2) {
            // Das lange Gewand verdeckt die Beine fast ganz
            double weite = Math.abs(schritt) * 3;
            Grafik.zeichneFlaeche(g, HOSE[2], -7, -22, 7, -22, 8 + weite, -2.5, -8 - weite, -2.5);
            Grafik.zeichneFlaeche(g, SCHATTEN, -7, -22, -3, -22, -4, -2.5, -8 - weite, -2.5);
        }
    }

    private static void zeichneBein(GraphicsContext g, int figur, double fuss, Color farbe) {
        double breit = figur == 0 ? 3.6 : 2.8;
        double oben = fuss * 0.4;
        Grafik.zeichneFlaeche(g, farbe, oben - 4, -20, oben + 4, -20, fuss + breit, -3, fuss - breit, -3);
        // Schuh mit Spitze nach vorne
        Grafik.zeichneFlaeche(g, Color.web(figur == 1 ? "#1d1a1c" : "#4a2d1d"),
                fuss - 3, -4, fuss + 2, -4, fuss + 6.5, -1, fuss + 6.5, 0, fuss - 3, 0);
    }

    /** Ein Arm mit Ellbogen. Bei der Energiewelle zeigen beide Arme nach vorne. */
    private static void zeichneArm(GraphicsContext g, int figur, double schulter, double schritt,
            boolean istSuper, boolean nachVorne) {
        double x = istSuper ? schulter * 1.5 : schulter;
        double[] armX = {x, x + (schulter < 0 ? -2 : 1.5) + schritt * 2, x + 1.5 + schritt * 5};
        double[] armY = {-32, -25, -19};
        if (nachVorne) {
            armX = new double[] {x, x / 2 + 9, 19};
            armY = new double[] {-32, -29, -29};
        }
        g.setLineCap(StrokeLineCap.ROUND);
        g.setLineJoin(StrokeLineJoin.ROUND);
        // Zuerst eine dunkle Kante, darüber der Ärmel oder die Muskeln
        Color farbe = istSuper ? HAUT : AERMEL[figur];
        g.setStroke(farbe.darker());
        g.setLineWidth(istSuper ? 8 : 5.6);
        g.strokePolyline(armX, armY, 3);
        g.setStroke(farbe);
        g.setLineWidth(istSuper ? 6.4 : 4.4);
        g.strokePolyline(armX, armY, 3);
        g.setLineCap(StrokeLineCap.BUTT);
        if (figur == 1 && !istSuper) {
            g.setFill(BORTE);
            g.fillOval(armX[2] - 2.6, armY[2] - 2.6, 5, 4);
        }
        g.setFill(HAUT);
        g.fillOval(armX[2] - 2.3, armY[2] - 1, 4.8, 5);
        if (nachVorne) {
            g.setFill(Color.web("#7fd4ff", 0.7));
            g.fillOval(15, -36, 14, 14);
            g.setFill(Color.WHITE);
            g.fillOval(19, -32, 6, 6);
        }
    }

    private static void zeichneOberkoerper(GraphicsContext g, int figur, boolean istSuper) {
        double breit = istSuper ? 11.5 : 8;
        g.setFill(HAUT_SCHATTEN);
        g.fillRect(-2.5, -37, 6, 5);
        if (figur == 0) {
            zeichneKurdischeTracht(g, breit);
        } else if (figur == 1) {
            zeichneBlauenMantel(g, breit);
        } else {
            zeichneWeissesGewand(g, breit);
        }
        // Schatten am Rücken, damit der Körper rund wirkt
        Grafik.zeichneFlaeche(g, SCHATTEN, -breit, -34, -breit + 4, -35, -3, -17, -7, -17);
        if (istSuper) {
            // Brust- und Bauchmuskeln
            Grafik.zeichneFlaeche(g, HAUT, -5, -35, 8, -35, 6, -20, -2, -20);
            g.setStroke(HAUT_SCHATTEN);
            g.setLineWidth(1);
            g.strokeArc(-5, -34, 6.5, 6, 180, 180, ArcType.OPEN);
            g.strokeArc(1.5, -34, 6.5, 6, 180, 180, ArcType.OPEN);
            g.strokeLine(1.8, -29, 2, -20);
            g.strokeLine(-2.5, -25.5, 6, -25.5);
            g.strokeLine(-2, -22.5, 5.5, -22.5);
        }
    }

    /** Olivgrüne Jacke mit Brusttaschen und gemustertem Stoffgürtel. */
    private static void zeichneKurdischeTracht(GraphicsContext g, double breit) {
        Grafik.zeichneFlaeche(g, Color.web("#737a52"), -breit, -34, -3, -36, 4, -36, breit, -34, 7, -17, -7, -17);
        Grafik.zeichneFlaeche(g, Color.web("#575e3d"), -1, -36, 4, -36, 3, -20, 1, -20);
        g.setStroke(Color.web("#474d30"));
        g.setLineWidth(0.8);
        g.strokeRect(-5.5, -30.5, 4, 4);
        g.strokeRect(4, -30.5, 3, 4);
        g.strokeLine(-5.5, -29.3, -1.5, -29.3);
        g.strokeLine(4, -29.3, 7, -29.3);
        zeichneMuster(g, -7.5, -21.5, 15, 5, Color.web("#a3222c"), Color.web("#f0c04a"));
    }

    /** Blauer Mantel mit goldener Borte, gestreiftes Hemd, Gurt und Dolch. */
    private static void zeichneBlauenMantel(GraphicsContext g, double breit) {
        Color blau = Color.web("#3f7f9e");
        Grafik.zeichneFlaeche(g, Color.web("#efe4d2"), -4, -35, 6, -35, 6, -17, -4, -17);
        g.setStroke(Color.web("#b04a48"));
        g.setLineWidth(0.8);
        for (double x = -2.5; x < 6; x += 2.2) {
            g.strokeLine(x, -34, x, -18);
        }
        Grafik.zeichneFlaeche(g, Color.web("#6d1f28"), -1, -36, 4, -36, 1.8, -29);

        // Die beiden Seiten vom Mantel reichen bis über die Knie
        Grafik.zeichneFlaeche(g, blau, -breit, -34, -2, -36, -3, -18, -4, -5, -11, -5, -8, -18);
        Grafik.zeichneFlaeche(g, blau, breit, -34, 4.5, -36, 5, -18, 5, -5, 10.5, -5, 8, -18);
        g.setStroke(BORTE);
        g.setLineWidth(1.2);
        g.strokePolyline(new double[] {-2, -3, -4, -11}, new double[] {-36, -18, -5.5, -5.5}, 4);
        g.strokePolyline(new double[] {4.5, 5, 5, 10.5}, new double[] {-36, -18, -5.5, -5.5}, 4);

        // Gurt über der Brust, Gürtel und Dolch
        g.setLineWidth(1);
        g.strokeLine(-2, -34, 5, -22);
        g.setFill(Color.web("#3c2a22"));
        g.fillRect(-5, -21, 11, 2.6);
        g.setFill(STAHL);
        g.fillOval(-1, -21, 2.4, 2.4);
        g.fillOval(2.5, -21, 2.4, 2.4);
        Grafik.zeichneFlaeche(g, Color.web("#9c2230"), -4, -19, -2, -21, 7, -14, 6, -13);
        Grafik.zeichneFlaeche(g, BORTE, -6, -21, -4.5, -22.5, -2, -20, -3.5, -19);
    }

    /** Langes weißes Gewand mit Knopfleiste und Quaste. */
    private static void zeichneWeissesGewand(GraphicsContext g, double breit) {
        Grafik.zeichneFlaeche(g, Color.web("#fafafa"), -breit, -34, -3, -36, 4, -36, breit, -34, 7, -17, -7, -17);
        g.setStroke(Color.web("#b9bfca"));
        g.setLineWidth(0.9);
        g.strokeLine(2.5, -35, 2.5, -22);
        g.strokeLine(-2, -20, -3, -5);
        g.strokeLine(4, -20, 5, -5);
        g.setFill(Color.web("#b9bfca"));
        g.fillOval(1.6, -23, 2, 4);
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
            Grafik.zeichneFlaeche(g, Color.web("#dfe3ea"), -7, -49, 0, -49, -1, -34, -4, -27, -11, -26, -9, -38);
        }
        // Gesicht mit Nase und Ohr
        g.setFill(HAUT);
        g.fillRoundRect(-5.5, -50, 12.5, 15.5, 10, 11);
        Grafik.zeichneFlaeche(g, HAUT, 6, -45, 9.3, -41.2, 6, -40.3);
        g.setFill(HAUT_SCHATTEN);
        g.fillOval(-4.5, -44.5, 3, 4.5);

        zeichneBart(g, figur);

        // Auge und Augenbraue
        g.setFill(Color.WHITE);
        g.fillOval(2.2, -45.2, 3.8, 2.7);
        g.setFill(istSuper ? Color.web("#12b5a6") : DUNKEL);
        g.fillOval(3.8, -45.2, 2, 2.7);
        g.setStroke(istSuper ? Color.web("#e0a400") : HAARE[figur]);
        g.setLineWidth(1.2);
        g.strokeLine(1.6, -46.6, 6.2, istSuper ? -45.6 : -46.9);

        if (istSuper) {
            zeichneStachelhaare(g);
        } else if (figur == 0) {
            zeichneTurban(g);
        } else if (figur == 1) {
            zeichneFellmuetze(g);
        } else {
            zeichneKopftuch(g);
        }
    }

    private static void zeichneBart(GraphicsContext g, int figur) {
        Color farbe = HAARE[figur];
        if (figur != 1) {
            Grafik.zeichneFlaeche(g, farbe, -3, -42, 0, -39.5, 3.5, -40.2, 7, -39.8, 7, -36, 4, -33.2, 0, -34, -3, -37);
        }
        // Schnurrbart, bei der zweiten Figur mit Spitzen nach unten
        double spitze = figur == 1 ? -36.5 : -38.8;
        Grafik.zeichneFlaeche(g, farbe, 5, -40.6, 8, -39.6, 7.6, spitze, 5, -39, 1.8, spitze, 2, -39.5);
        g.setStroke(Color.web("#8a4b3a"));
        g.setLineWidth(0.9);
        g.strokeLine(3.6, -37.8, 6.4, -37.8);
    }

    private static void zeichneTurban(GraphicsContext g) {
        g.setFill(Color.web("#2a2326"));
        g.fillOval(-7.5, -56, 16, 11);
        // Gewickelte Stoffbahnen mit Muster
        zeichneMuster(g, -8, -50.5, 17, 4, Color.web("#8c2230"), Color.web("#f3e3c0"));
        zeichneMuster(g, -7, -54, 15, 3.4, Color.web("#3a4a66"), Color.web("#e2a54a"));
        Grafik.zeichneFlaeche(g, Color.web("#8c2230"), -7.5, -49, -4.5, -47, -6, -38, -9.5, -36);
        g.setStroke(Color.web("#f3e3c0"));
        g.setLineWidth(0.7);
        g.strokeLine(-9.3, -37.5, -6, -39.3);
    }

    private static void zeichneFellmuetze(GraphicsContext g) {
        // Braune Haare schauen hinten und an der Seite heraus
        Grafik.zeichneFlaeche(g, HAARE[1], -6, -50, 0, -50, -1.5, -46, -3, -45, -4, -38, -7.5, -39);
        Color fell = Color.web("#33251f");
        Grafik.zeichneFlaeche(g, fell, -7, -48, -7.5, -56, -4, -61, 3, -62, 7, -58, 7.8, -48.5);
        g.setStroke(Color.web("#5c463a"));
        g.setLineWidth(0.8);
        for (int i = 0; i < 9; i++) {
            double x = -5.5 + i % 3 * 4.5;
            double y = -58 + i / 3 * 3.5;
            g.strokeLine(x, y, x + 1.5, y + 2);
        }
    }

    private static void zeichneKopftuch(GraphicsContext g) {
        Grafik.zeichneFlaeche(g, Color.WHITE, -7, -47, -6, -53, -1, -55.5, 4, -54.5, 7.5, -48.5,
                2, -47.5, -1.5, -45, -2.5, -36, -6, -31, -9, -33);
        g.setStroke(Color.web("#c9ced8"));
        g.setLineWidth(0.7);
        g.strokeLine(-4, -46, -5.5, -34);
        g.strokeLine(-6, -46, -7.5, -36);
        g.setStroke(Color.web("#17171b"));
        g.setLineWidth(1.7);
        g.strokeLine(-6.8, -50, 7, -50);
        g.strokeLine(-6.2, -52.3, 6, -52.3);
    }

    private static void zeichneStachelhaare(GraphicsContext g) {
        Grafik.zeichneFlaeche(g, GOLD, -5, -41, -10, -45, -7, -46, -13, -54, -7, -52, -8, -63, -2, -55, 1, -67,
                4, -55, 9, -62, 8, -53, 12, -54, 7.5, -47, 4, -50, 2, -46.5, 0, -50, -2, -45, -3, -46);
        g.setStroke(Color.web("#e0a400"));
        g.setLineWidth(0.8);
        g.strokeLine(-6, -59, -4, -50);
        g.strokeLine(1, -62, 1, -51);
        g.strokeLine(7, -58, 5, -51);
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

    /** Eine blaue Energiewelle, 60 x 20 Pixel. */
    public static void zeichneEnergiewelle(GraphicsContext g, double x, double y, boolean nachRechts) {
        g.save();
        g.translate(nachRechts ? x : x + 60, y);
        g.scale(nachRechts ? 1 : -1, 1);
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
