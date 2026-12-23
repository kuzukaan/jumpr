package jumpr;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Der Hintergrund von Welt 2: Dünen, Pyramiden, Obelisken und in der Arena die Alien-Pharaonen. */
public class HintergrundWueste {

    public static void zeichne(GraphicsContext g, Landschaft land, double kameraX, double zeit) {
        boolean nacht = land == Landschaft.STERNENWUESTE || land == Landschaft.PYRAMIDE;
        if (nacht) {
            zeichneSterne(g, zeit);
        }
        zeichneSonne(g, land, nacht);
        for (int i = 0; i < 12; i++) {
            zeichnePyramide(g, 60 + i * 430 - kameraX * 0.12, 300, 110 + i % 3 * 45, land.hinten);
        }
        zeichneDuenen(g, land.hinten.interpolate(land.vorne, 0.5), 330, 26, kameraX * 0.25, 260);
        if (land == Landschaft.PYRAMIDE) {
            zeichneArena(g, land, kameraX, zeit);
        } else {
            for (int i = 0; i < 12; i++) {
                double x = 200 + i * 560 - kameraX * 0.4;
                zeichneObelisk(g, x, 440, land.vorne);
                zeichneStatue(g, x + 270, 440, land.vorne);
            }
        }
        zeichneDuenen(g, land.vorne, 400, 22, kameraX * 0.55, 330);
        if (land != Landschaft.PYRAMIDE) {
            for (int i = 0; i < 16; i++) {
                zeichneKaktus(g, 120 + i * 410 - kameraX * 0.7, 452, i, nacht);
            }
        }
        if (land == Landschaft.SANDSTURM) {
            zeichneSandsturm(g, zeit);
        }
    }

    private static void zeichneSterne(GraphicsContext g, double zeit) {
        for (int i = 0; i < 90; i++) {
            double funkeln = 0.45 + 0.45 * Math.sin(zeit * 2 + i * 1.7);
            g.setFill(Color.web("#ffffff", funkeln));
            double groesse = 1 + i % 3;
            g.fillOval(i * 173 % Main.BREITE, i * 97 % 290, groesse, groesse);
        }
    }

    private static void zeichneSonne(GraphicsContext g, Landschaft land, boolean nacht) {
        g.setFill(land.sonne.deriveColor(0, 1, 1, 0.18));
        g.fillOval(700, 40, 170, 170);
        g.fillOval(725, 65, 120, 120);
        g.setFill(land.sonne);
        g.fillOval(745, 85, 80, 80);
        if (nacht) {
            // Krater auf dem Mond
            g.setFill(land.sonne.darker());
            g.fillOval(764, 102, 14, 12);
            g.fillOval(792, 122, 18, 15);
            g.fillOval(770, 136, 9, 8);
        }
    }

    /** Eine Pyramide mit heller und dunkler Seite und Steinreihen. */
    private static void zeichnePyramide(GraphicsContext g, double mitte, double unten, double hoehe, Color farbe) {
        double halb = hoehe * 1.05;
        Grafik.zeichneFlaeche(g, farbe, mitte - halb, unten + 60, mitte, unten - hoehe, mitte + halb, unten + 60);
        Grafik.zeichneFlaeche(g, farbe.darker(), mitte, unten - hoehe, mitte + halb, unten + 60, mitte + halb * 0.25, unten + 60);
        g.setStroke(farbe.darker());
        g.setLineWidth(1);
        for (int i = 1; i < 8; i++) {
            double teil = i / 8.0;
            double y = unten - hoehe + (hoehe + 60) * teil;
            g.strokeLine(mitte - halb * teil, y, mitte + halb * 0.25 * teil, y);
        }
        Grafik.zeichneFlaeche(g, Color.web("#ffe08a"), mitte, unten - hoehe, mitte - halb * 0.13, unten - hoehe + 18,
                mitte + halb * 0.13, unten - hoehe + 18);
    }

    private static void zeichneDuenen(GraphicsContext g, Color farbe, double oben, double hoehe, double versatz, double laenge) {
        double start = -(versatz % laenge) - laenge;
        for (double x = start; x < Main.BREITE; x += laenge) {
            g.setFill(farbe);
            g.beginPath();
            g.moveTo(x, oben + hoehe);
            g.bezierCurveTo(x + laenge * 0.35, oben - hoehe * 1.6, x + laenge * 0.6, oben - hoehe, x + laenge, oben + hoehe);
            g.lineTo(x + laenge, Main.HOEHE);
            g.lineTo(x, Main.HOEHE);
            g.closePath();
            g.fill();
            // Die Schattenseite der Düne
            g.setFill(farbe.deriveColor(0, 1, 0.86, 1));
            g.beginPath();
            g.moveTo(x + laenge * 0.48, oben - hoehe * 0.42);
            g.bezierCurveTo(x + laenge * 0.6, oben - hoehe * 0.6, x + laenge * 0.8, oben, x + laenge, oben + hoehe);
            g.bezierCurveTo(x + laenge * 0.75, oben + hoehe * 1.4, x + laenge * 0.6, oben + hoehe, x + laenge * 0.48, oben - hoehe * 0.42);
            g.fill();
        }
    }

    private static void zeichneObelisk(GraphicsContext g, double x, double unten, Color farbe) {
        Color stein = farbe.interpolate(Color.web("#fff0c8"), 0.25);
        Grafik.zeichneFlaeche(g, stein, x - 14, unten, x - 9, unten - 150, x + 9, unten - 150, x + 14, unten);
        Grafik.zeichneFlaeche(g, farbe.darker(), x + 3, unten, x + 3, unten - 150, x + 9, unten - 150, x + 14, unten);
        Grafik.zeichneFlaeche(g, Color.web("#f2c14e"), x - 9, unten - 150, x, unten - 170, x + 9, unten - 150);
        for (int i = 0; i < 5; i++) {
            g.setStroke(farbe.darker());
            g.setLineWidth(1.6);
            g.strokeOval(x - 7, unten - 138 + i * 24, 7, 5);
            g.strokeLine(x - 7, unten - 127 + i * 24, x, unten - 127 + i * 24);
        }
    }

    /** Der Kopf einer alten Statue, halb im Sand. */
    private static void zeichneStatue(GraphicsContext g, double x, double unten, Color farbe) {
        Color stein = farbe.interpolate(Color.web("#fff0c8"), 0.2);
        Grafik.zeichneFlaeche(g, farbe.darker(), x - 46, unten, x - 30, unten - 72, x, unten - 88, x + 30, unten - 72, x + 46, unten);
        Grafik.zeichneFlaeche(g, stein, x - 20, unten, x - 23, unten - 60, x, unten - 70, x + 23, unten - 60, x + 20, unten);
        g.setFill(farbe.darker());
        g.fillOval(x - 15, unten - 46, 11, 6);
        g.fillOval(x + 4, unten - 46, 11, 6);
        g.fillRoundRect(x - 9, unten - 19, 18, 4, 3, 3);
        Grafik.zeichneFlaeche(g, farbe, x - 4, unten - 26, x, unten - 44, x + 5, unten - 26);
    }

    private static void zeichneKaktus(GraphicsContext g, double x, double y, int nr, boolean nacht) {
        Color farbe = Color.web(nacht ? "#2c4a4a" : "#4f8f55");
        double h = 58 + nr % 3 * 14;
        Grafik.zeichneLinie(g, farbe, 15, x, y, x, y - h);
        Grafik.zeichneLinie(g, farbe, 9, x, y - h * 0.4, x - 21, y - h * 0.45, x - 21, y - h * 0.75);
        Grafik.zeichneLinie(g, farbe, 9, x, y - h * 0.55, x + 20, y - h * 0.6, x + 20, y - h * 0.9);
        Grafik.zeichneLinie(g, farbe.brighter(), 2, x - 3, y, x - 3, y - h);
        Grafik.zeichneLinie(g, farbe.brighter(), 2, x + 3, y, x + 3, y - h);
        g.setFill(Color.web("#ff6fa0"));
        g.fillOval(x - 5, y - h - 11, 10, 8);
    }

    private static void zeichneSandsturm(GraphicsContext g, double zeit) {
        g.setFill(Color.web("#e8bf7c", 0.22));
        g.fillRect(0, 0, Main.BREITE, Main.HOEHE);
        for (int i = 0; i < 46; i++) {
            double x = Main.BREITE + 120 - (zeit * (320 + i % 5 * 70) + i * 131) % (Main.BREITE + 240);
            double y = i * 61 % 450 + Math.sin(zeit * 3 + i) * 8;
            Grafik.zeichneLinie(g, Color.web("#fff0c8", 0.45), 2, x, y, x + 45 + i % 4 * 16, y + 3);
        }
    }

    /** Neben der Arena steht eine Stufenpyramide, auf den Stufen sitzt das Publikum. Oben schwebt ein UFO. */
    private static void zeichneArena(GraphicsContext g, Landschaft land, double kameraX, double zeit) {
        double mitte = 560 - kameraX * 0.3;
        for (int stufe = 0; stufe < 5; stufe++) {
            double unten = 440 - stufe * 62;
            double halb = 520 - stufe * 96;
            g.setFill(stufe % 2 == 0 ? land.vorne : land.hinten);
            g.fillRect(mitte - halb, unten - 62, halb * 2, 62);
            g.setFill(Color.web("#ffe0a0", 0.5));
            g.fillRect(mitte - halb, unten - 62, halb * 2, 5);
            g.setStroke(Color.web("#6e4a24", 0.6));
            g.setLineWidth(1.5);
            for (double x = mitte - halb + stufe % 2 * 25; x < mitte + halb; x += 50) {
                g.strokeLine(x, unten - 57, x, unten);
            }
        }
        // Das Publikum sitzt vor der nächsten Stufe
        for (int stufe = 0; stufe < 4; stufe++) {
            double unten = 440 - stufe * 62;
            double halb = 520 - stufe * 96;
            int plaetze = 13 - stufe * 2;
            for (int i = 0; i < plaetze; i++) {
                double platz = mitte - halb + 52 + i * (halb * 2 - 130) / (plaetze - 1);
                if (Math.abs(platz + 17 - mitte) > 50) {
                    WuestenGrafik.zeichneAlienPharao(g, platz, unten - 108, i + stufe * 3, zeit);
                }
            }
        }
        // Treppe und Tor in der Mitte
        for (int i = 0; i < 31; i++) {
            g.setFill(Color.web(i % 2 == 0 ? "#e8bd78" : "#a87a40"));
            g.fillRect(mitte - 36, 440 - (i + 1) * 8, 72, 8);
        }
        Grafik.zeichneFlaeche(g, Color.web("#0f0a24"), mitte - 26, 192, mitte - 20, 144, mitte + 20, 144, mitte + 26, 192);
        g.setFill(Color.web("#7dffd6", 0.5 + 0.3 * Math.sin(zeit * 3)));
        g.fillOval(mitte - 13, 152, 26, 26);
        zeichneUfo(g, 200 + Math.sin(zeit * 0.7) * 60 - kameraX * 0.08, 96 + Math.sin(zeit * 2) * 6, zeit);
    }

    private static void zeichneUfo(GraphicsContext g, double x, double y, double zeit) {
        Grafik.zeichneFlaeche(g, Color.web("#7dffd6", 0.16), x - 26, y + 10, x + 26, y + 10, x + 80, y + 190, x - 80, y + 190);
        g.setFill(Color.web("#bff4ff", 0.8));
        g.fillOval(x - 24, y - 24, 48, 40);
        g.setFill(Color.web("#c9a24a"));
        g.fillOval(x - 62, y - 8, 124, 28);
        g.setFill(Color.web("#8a6420"));
        g.fillOval(x - 50, y + 4, 100, 16);
        for (int i = 0; i < 5; i++) {
            g.setFill(Color.web((int) (zeit * 4 + i) % 2 == 0 ? "#7dffd6" : "#ff5a7a"));
            g.fillOval(x - 46 + i * 21, y + 3, 7, 7);
        }
    }
}
