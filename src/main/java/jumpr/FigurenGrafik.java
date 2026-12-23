package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;

/** Zeichnet die Spielfiguren und ihre Waffen. Alle schauen nach rechts, für links wird gespiegelt. */
public class FigurenGrafik {

    /** 0 = Kurde, 1 = Armenier, 2 = Araber, 3 = blonder Mann in Tracht, 4 = Frau. */
    public static final int FIGUREN = 5;
    static final int BLOND = 3;
    static final int FRAU = 4;

    private static final Color[] HAUT = {Color.web("#d9a272"), Color.web("#d9a272"), Color.web("#d9a272"),
            Color.web("#f3c8a4"), Color.web("#cf935f")};
    private static final Color[] HAUT_SCHATTEN = {Color.web("#b57d52"), Color.web("#b57d52"),
            Color.web("#b57d52"), Color.web("#d6a27c"), Color.web("#a86f42")};
    private static final Color DUNKEL = Color.web("#241c22");
    private static final Color GOLD = Color.web("#ffd83d");
    private static final Color KLEID_SUPER = Color.web("#fff1c2");
    private static final Color BORTE = Color.web("#d8a93a");
    private static final Color STAHL = Color.web("#d5dce6");
    private static final Color SCHATTEN = Color.web("#1a1026", 0.2);
    private static final Color[] HAARE = {Color.web("#231a16"), Color.web("#6b4023"), Color.web("#1d1614"),
            Color.web("#e3bd62"), Color.web("#7b4a2b")};
    private static final Color[] AERMEL = {Color.web("#666d48"), Color.web("#3f7f9e"), Color.web("#f1f2f5"),
            Color.web("#fbfaf5"), Color.web("#d8344c")};
    private static final Color[] HOSE = {Color.web("#565d3c"), Color.web("#5f8796"), Color.web("#fafafa"),
            Color.web("#7a4a26"), Color.web("#cf935f")};

    /** Eine Figur, die nur dasteht, zum Beispiel im Menü. */
    public static void zeichneStehend(GraphicsContext g, double mitte, double unten, double groesse, int figur) {
        zeichneSpieler(g, mitte, unten, groesse, true, 0, figur, 0, Waffe.KEINE, false);
    }

    /** Eine Karte in der Auswahl für ein neues Spiel. */
    public static void zeichneAuswahl(GraphicsContext g, double x, double y, int figur, boolean gewaehlt) {
        g.setFill(gewaehlt ? Color.web("#ffe9a3") : Color.web("#e6e3ee"));
        g.fillRoundRect(x, y, 70, 106, 14, 14);
        zeichneStehend(g, x + 35, y + 101, 1.6, figur);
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
        // Während der Energiewelle sind die Hände leer
        if (!istSuper || !greiftAn) {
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
        if (figur == BLOND) {
            // Knie und Trachtensocken
            Grafik.zeichneFlaeche(g, HAUT[BLOND], fuss * 0.7 - 3, -12, fuss * 0.7 + 3, -12, fuss + 2.8, -9, fuss - 2.8, -9);
            Grafik.zeichneFlaeche(g, Color.web("#e6e2d3"), fuss - 3, -9, fuss + 3, -9, fuss + 2.6, -3, fuss - 2.6, -3);
        } else if (figur == FRAU) {
            Grafik.zeichneFlaeche(g, Color.web("#5a3522"), fuss - 2.9, -8, fuss + 2.9, -8, fuss + 2.6, -3, fuss - 2.6, -3);
        }
        // Schuh mit Spitze nach vorne
        Grafik.zeichneFlaeche(g, Color.web(figur == 1 ? "#1d1a1c" : "#4a2d1d"),
                fuss - 3, -4, fuss + 2, -4, fuss + 6.5, -1, fuss + 6.5, 0, fuss - 3, 0);
    }

    /** Ein Arm mit Ellbogen. Bei der Energiewelle zeigen beide Arme nach vorne. */
    private static void zeichneArm(GraphicsContext g, int figur, double schulter, double schritt,
            boolean istSuper, boolean nachVorne) {
        boolean muskeln = istSuper && figur != FRAU;
        double x = muskeln ? schulter * 1.5 : figur == FRAU ? schulter * 0.85 : schulter;
        double[] armX = {x, x + (schulter < 0 ? -2 : 1.5) + schritt * 2, x + 1.5 + schritt * 5};
        double[] armY = {-32, -25, -19};
        if (nachVorne) {
            armX = new double[] {x, x / 2 + 9, 19};
            armY = new double[] {-32, -29, -29};
        }
        g.setLineCap(StrokeLineCap.ROUND);
        g.setLineJoin(StrokeLineJoin.ROUND);
        // Zuerst eine dunkle Kante, darüber der Ärmel oder die Muskeln
        boolean kurzeAermel = figur >= BLOND;
        Color farbe = istSuper || kurzeAermel ? HAUT[figur] : AERMEL[figur];
        g.setStroke(farbe.darker());
        g.setLineWidth(muskeln ? 8 : figur == FRAU ? 4.2 : 5.6);
        g.strokePolyline(armX, armY, 3);
        g.setStroke(farbe);
        g.setLineWidth(muskeln ? 6.4 : figur == FRAU ? 3.4 : 4.4);
        g.strokePolyline(armX, armY, 3);
        g.setLineCap(StrokeLineCap.BUTT);
        if (kurzeAermel && !muskeln) {
            g.setStroke(figur == FRAU && istSuper ? KLEID_SUPER : AERMEL[figur]);
            g.setLineWidth(figur == FRAU ? 4.6 : 6.4);
            g.strokeLine(armX[0], armY[0] - 1.5, (armX[0] + armX[1]) / 2, (armY[0] + armY[1]) / 2);
        }
        if (figur == 1 && !istSuper) {
            g.setFill(BORTE);
            g.fillOval(armX[2] - 2.6, armY[2] - 2.6, 5, 4);
        }
        g.setFill(HAUT[figur]);
        g.fillOval(armX[2] - 2.3, armY[2] - 1, 4.8, 5);
        if (nachVorne) {
            g.setFill(Color.web("#7fd4ff", 0.7));
            g.fillOval(15, -36, 14, 14);
            g.setFill(Color.WHITE);
            g.fillOval(19, -32, 6, 6);
        }
    }

    private static void zeichneOberkoerper(GraphicsContext g, int figur, boolean istSuper) {
        double breit = istSuper && figur != FRAU ? 11.5 : 8;
        g.setFill(HAUT_SCHATTEN[figur]);
        g.fillRect(-2.5, -37, 6, 5);
        if (figur == 0) {
            zeichneKurdischeTracht(g, breit);
        } else if (figur == 1) {
            zeichneBlauenMantel(g, breit);
        } else if (figur == 2) {
            zeichneWeissesGewand(g, breit);
        } else if (figur == BLOND) {
            zeichneTracht(g, breit);
        } else {
            zeichneKleid(g, istSuper);
        }
        // Schatten am Rücken, damit der Körper rund wirkt
        Grafik.zeichneFlaeche(g, SCHATTEN, -breit, -34, -breit + 4, -35, -3, -17, -7, -17);
        if (istSuper && figur != FRAU) {
            // Brust- und Bauchmuskeln
            Grafik.zeichneFlaeche(g, HAUT[figur], -5, -35, 8, -35, 6, -20, -2, -20);
            g.setStroke(HAUT_SCHATTEN[figur]);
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
        g.setStroke(Color.web("#3c2a22"));
        g.setLineWidth(1);
        g.strokeLine(-2, -34, 5, -22);
        g.setFill(Color.web("#3c2a22"));
        g.fillRect(-5, -21, 11, 2.6);
        g.setFill(STAHL);
        g.fillOval(-1, -21, 2.4, 2.4);
        g.fillOval(2.5, -21, 2.4, 2.4);
        // Dicke Goldkette mit Anhänger, dunkel umrandet
        double[] ketteX = {-5, -3.5, 0.5, 4.5, 6};
        double[] ketteY = {-35, -30.5, -27.5, -30.5, -35};
        g.setStroke(Color.web("#6b4a10"));
        g.setLineWidth(2.6);
        g.strokePolyline(ketteX, ketteY, 5);
        g.setStroke(GOLD);
        g.setLineWidth(1.6);
        g.strokePolyline(ketteX, ketteY, 5);
        g.setFill(Color.web("#6b4a10"));
        g.fillOval(-1.9, -28.4, 5, 5);
        g.setFill(GOLD);
        g.fillOval(-1.3, -27.8, 3.8, 3.8);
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

    /** Weißes Hemd, Lederhose mit bestickten Hosenträgern. */
    private static void zeichneTracht(GraphicsContext g, double breit) {
        Color leder = HOSE[BLOND];
        Grafik.zeichneFlaeche(g, AERMEL[BLOND], -breit, -34, -3, -36, 4, -36, breit, -34, 6.5, -19, -6.5, -19);
        // Karos auf dem Hemd
        g.setStroke(Color.web("#c94b55", 0.55));
        g.setLineWidth(0.7);
        for (int i = 0; i < 5; i++) {
            g.strokeLine(-5.5 + i * 3, -34, -5 + i * 2.8, -20);
            g.strokeLine(-7, -32.5 + i * 3, 7, -32.5 + i * 3);
        }
        Grafik.zeichneFlaeche(g, leder, -7, -22, 7, -22, 7.5, -11, 1, -11, 0, -15, -1, -11, -7.5, -11);
        g.setStroke(leder);
        g.setLineWidth(2.4);
        g.strokeLine(-3.5, -35, -4, -21);
        g.strokeLine(5, -35, 4.5, -21);
        g.setLineWidth(3.4);
        g.strokeLine(-4, -28.5, 5, -28.5);
        // Stickerei und Hirschhornknöpfe
        g.setStroke(Color.web("#e6cf8f"));
        g.setLineWidth(0.8);
        g.strokeLine(-2.5, -28.5, 3.5, -28.5);
        g.strokePolyline(new double[] {-3, -3, 3.5, 3.5}, new double[] {-21.5, -17, -17, -21.5}, 4);
        g.strokeLine(-7.3, -12, -1.5, -12);
        g.strokeLine(1.5, -12, 7.3, -12);
        g.setFill(Color.web("#f0e4c4"));
        g.fillOval(-5, -23, 2, 2);
        g.fillOval(3.6, -23, 2, 2);
    }

    /** Ein Kleid mit schmaler Taille. Mit Superkraft wird es hell mit goldenem Tuch. */
    private static void zeichneKleid(GraphicsContext g, boolean istSuper) {
        Color stoff = istSuper ? KLEID_SUPER : AERMEL[FRAU];
        Color band = istSuper ? GOLD : Color.web("#8f1f33");
        Grafik.zeichneFlaeche(g, stoff, -6, -34, -2.5, -35, 0.5, -32, 3.5, -35, 6, -34, 6, -29, 3.8, -24, -3.8, -24, -5, -29);
        // Der Rock wird nach unten weiter und hat Falten
        Grafik.zeichneFlaeche(g, stoff, -3.8, -24, 3.8, -24, 9.5, -10, 6, -8.8, 2.5, -10, -1, -8.8, -5, -10, -9, -9);
        g.setStroke(band);
        g.setLineWidth(0.8);
        g.strokeLine(-1.5, -22, -4, -11);
        g.strokeLine(1.5, -22, 4, -11);
        g.setLineWidth(2);
        g.strokeLine(-4, -24, 4, -24);
        if (istSuper) {
            // Das Tuch weht nach hinten
            Grafik.zeichneFlaeche(g, GOLD, -3.5, -25, -12, -21, -18, -23, -14, -17, -4, -22);
        }
        // Kette mit Anhänger
        g.setStroke(BORTE);
        g.setLineWidth(0.7);
        g.strokePolyline(new double[] {-1.8, 0.5, 2.8}, new double[] {-35.5, -32.3, -35.5}, 3);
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
        if (figur == FRAU) {
            zeichneLangeHaare(g, istSuper);
        }
        // Gesicht mit Nase und Ohr
        g.setFill(HAUT[figur]);
        g.fillRoundRect(-5.5, -50, 12.5, 15.5, 10, 11);
        Grafik.zeichneFlaeche(g, HAUT[figur], 6, -44, figur == FRAU ? 8.2 : 9.3, -41.2, 6, -40.3);
        g.setFill(HAUT_SCHATTEN[figur]);
        g.fillOval(-4.5, -44.5, 3, 4.5);

        if (figur < BLOND) {
            zeichneBart(g, figur);
        } else {
            g.setStroke(Color.web(figur == FRAU ? "#c22a3f" : "#b5654f"));
            g.setLineWidth(figur == FRAU ? 1.7 : 1);
            g.strokeLine(3.6, -37.6, 6.8, -37.8);
        }

        // Auge und Augenbraue
        g.setFill(Color.WHITE);
        g.fillOval(2.2, -45.2, 3.8, 2.7);
        g.setFill(istSuper ? Color.web("#12b5a6") : figur == FRAU ? Color.web("#6b3f22") : DUNKEL);
        g.fillOval(3.8, -45.2, 2, 2.7);
        g.setStroke(istSuper ? Color.web("#e0a400") : HAARE[figur]);
        g.setLineWidth(figur == FRAU ? 0.7 : 1.2);
        double braue = figur == FRAU ? -47.6 : -46.6;
        g.strokeLine(1.6, braue, 6.2, istSuper ? braue + 1 : braue - 0.3);

        if (figur == FRAU) {
            zeichneFrisur(g, istSuper);
        } else if (istSuper) {
            zeichneStachelhaare(g);
        } else if (figur == 0) {
            zeichneTurban(g);
        } else if (figur == 1) {
            zeichneFellmuetze(g);
        } else if (figur == 2) {
            zeichneKopftuch(g);
        } else {
            Grafik.zeichneFlaeche(g, HAARE[BLOND], -5.5, -40, -7, -46, -6, -51, -2, -54, 4, -54.5, 8, -52,
                    7.5, -48, 3, -49, -1, -47.5, -2, -44, -4, -44);
            g.setStroke(Color.web("#c49a3f"));
            g.setLineWidth(0.8);
            g.strokeLine(-3, -52, 0, -48.5);
            g.strokeLine(1, -53, 4, -49.5);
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

    /** Die langen Haare hinter dem Kopf. Mit Superkraft wehen sie golden nach hinten. */
    private static void zeichneLangeHaare(GraphicsContext g, boolean istSuper) {
        if (istSuper) {
            Grafik.zeichneFlaeche(g, GOLD, 1, -53, -6, -54, -13, -58, -11, -52, -20, -52, -14, -47, -23, -43, -14, -41,
                    -21, -34, -12, -35, -15, -27, -8, -30, -5, -25, -2, -36, 1, -44);
            Grafik.zeichneFlaeche(g, Color.web("#fff0a0"), -3, -50, -13, -48, -6, -45, -14, -39, -5, -40);
            return;
        }
        Color haar = HAARE[FRAU];
        g.setFill(haar);
        g.fillOval(-9, -53, 14, 16);
        g.fillOval(-10.5, -45, 9, 11);
        g.fillOval(-9.5, -38, 8, 10);
        g.fillOval(-10.5, -32, 8, 9);
        g.setStroke(Color.web("#a56a40"));
        g.setLineWidth(0.8);
        g.strokePolyline(new double[] {-6, -7.5, -5.5, -7.5}, new double[] {-46, -39, -33, -26}, 4);
    }

    /** Pony, Ohrring und Wimpern der Frau. */
    private static void zeichneFrisur(GraphicsContext g, boolean istSuper) {
        g.setFill(istSuper ? GOLD : HAARE[FRAU]);
        g.fillArc(-7, -54, 15, 14, 20, 180, ArcType.CHORD);
        Grafik.zeichneFlaeche(g, istSuper ? GOLD : HAARE[FRAU], -7, -48, 3, -52, 1, -47.5, -1.8, -45, -2.6, -39, -4.5, -36, -7, -39);
        Grafik.zeichneFlaeche(g, istSuper ? GOLD : HAARE[FRAU], 2, -52, 7.5, -50, 8, -45.5, 5.5, -48);
        if (istSuper) {
            // Ein paar Strähnen stehen nach oben
            Grafik.zeichneFlaeche(g, GOLD, -5, -51, -7, -60, -2, -54, 0, -62, 2, -53.5, 6, -58, 6, -50);
        }
        g.setStroke(BORTE);
        g.setLineWidth(0.9);
        g.strokeOval(-3.6, -39.5, 2.4, 3);
        g.setStroke(DUNKEL);
        g.setLineWidth(0.7);
        g.strokeLine(2.2, -45.2, 6, -45.4);
        g.strokeLine(5.8, -45.4, 7, -46.2);
        g.setFill(Color.web("#e06a5a", 0.35));
        g.fillOval(1.5, -41.5, 3.6, 2.4);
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

    /** Beim Reiten wird die Waffe erst nach dem Wolf gezeichnet, sonst verdeckt er sie. */
    public static void zeichneWaffeVorne(GraphicsContext g, double mitte, double unten, double groesse,
            boolean nachRechts, Waffe waffe, boolean greiftAn) {
        g.save();
        g.translate(mitte, unten);
        g.scale(nachRechts ? groesse : -groesse, groesse);
        zeichneWaffe(g, waffe, greiftAn);
        g.restore();
    }

    private static void zeichneWaffe(GraphicsContext g, Waffe waffe, boolean greiftAn) {
        if (waffe == Waffe.BAZOOKA) {
            zeichneBazooka(g, -14, -31);
        } else if (waffe == Waffe.SCHWERTER) {
            zeichneSchwert(g, 11, -17, greiftAn ? 85 : 25);
            zeichneSchwert(g, 7, -15, greiftAn ? 55 : -5);
        } else if (waffe == Waffe.GOETTERSCHWERT) {
            zeichneGoetterschwert(g, 11, -17, greiftAn ? 88 : 22);
        } else if (waffe == Waffe.REVOLVER) {
            zeichneRevolver(g, 10, -20, greiftAn);
        } else if (waffe == Waffe.SAMURAISCHWERT) {
            zeichneSamuraischwert(g, 11, -18, greiftAn ? 80 : 18);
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
