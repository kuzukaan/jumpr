package jumpr;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;

/** Zeichnet die Landschaften von Welt 1. Hinten bewegt sich alles langsamer als vorne. */
public class Hintergrund {

    /** Hier beginnt in den Leveln der Boden. */
    private static final double BODEN = 450;

    /** Die Wiese als Hintergrund für alle Menüs. */
    public static Canvas erstelleFuerMenue() {
        return erstelle(Landschaft.WIESE);
    }

    /** Unter dem Boden ist es dunkel, so sieht man die Abgründe gut. */
    public static void zeichneAbgrund(GraphicsContext g, Landschaft land) {
        Color dunkel = land.erdeDunkel.interpolate(Color.BLACK, 0.7);
        for (int i = 0; i < 9; i++) {
            g.setFill(dunkel.deriveColor(0, 1, 1, 0.5 + i * 0.05));
            g.fillRect(0, 454 + i * 10, Main.BREITE, 10);
        }
    }

    /** Ein stehendes Bild von einer Landschaft. */
    public static Canvas erstelle(Landschaft land) {
        Canvas canvas = new Canvas(Main.BREITE, Main.HOEHE);
        GraphicsContext g = canvas.getGraphicsContext2D();
        zeichne(g, land, 0, 0);
        for (int x = 0; x < Main.BREITE; x += Level.BLOCK) {
            Grafik.zeichneBlock(g, x, Main.HOEHE - Level.BLOCK, true, land);
        }
        return canvas;
    }

    /** Die Zeit bewegt Schnee, Funken und Feuer. */
    public static void zeichne(GraphicsContext g, Landschaft land, double kameraX, double zeit) {
        g.setFill(new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, land.himmelOben), new Stop(1, land.himmelUnten)));
        g.fillRect(0, 0, Main.BREITE, Main.HOEHE);
        if (land.welt == 2) {
            HintergrundWueste.zeichne(g, land, kameraX, zeit);
            return;
        }
        if (land.welt == 3) {
            HintergrundBaum.zeichne(g, land, kameraX, zeit);
            return;
        }
        if (land == Landschaft.ARENA) {
            zeichneArena(g, land, kameraX, zeit);
            return;
        }

        // Die Sonne mit zwei Ringen aus Licht
        g.setFill(land.sonne.deriveColor(0, 1, 1, 0.18));
        g.fillOval(715, 15, 170, 170);
        g.fillOval(738, 38, 124, 124);
        g.setFill(land.sonne);
        g.fillOval(760, 60, 80, 80);
        if (land == Landschaft.WIESE) {
            HintergrundWiese.zeichneFerne(g, kameraX, zeit);
        }
        g.setFill(land.wolken);
        for (int i = 0; i < 14; i++) {
            zeichneWolke(g, 80 + i * 330 - kameraX * 0.15, 60 + i % 3 * 45);
        }
        for (int i = 0; i < 14; i++) {
            zeichneBerg(g, land, -120 + i * 340 - kameraX * 0.3, 210, land.hinten);
        }
        for (int i = 0; land == Landschaft.WIESE && i < 5; i++) {
            HintergrundWiese.zeichneWindmuehle(g, 890 + i * 1020 - kameraX * 0.3, 268, zeit);
        }
        for (int i = 0; i < 18; i++) {
            double x = -260 + i * 380 - kameraX * 0.5;
            zeichneBerg(g, land, x, 140, land.vorne);
            zeichnePflanze(g, land, x + 330);
        }
        if (land == Landschaft.WIESE) {
            HintergrundWiese.zeichneVorne(g, kameraX, BODEN + 5);
        } else if (land == Landschaft.SCHNEE) {
            zeichneFlocken(g, Color.WHITE, 1, zeit);
        } else if (land == Landschaft.HOELLE) {
            zeichneFlocken(g, Color.web("#ff8a3d"), -1, zeit);
        }
    }

    private static void zeichneWolke(GraphicsContext g, double x, double y) {
        g.fillOval(x, y + 14, 60, 30);
        g.fillOval(x + 25, y, 55, 44);
        g.fillOval(x + 60, y + 12, 60, 32);
    }

    /** Runde Hügel, Pyramiden, Schneeberge oder Vulkane. */
    private static void zeichneBerg(GraphicsContext g, Landschaft land, double x, double hoehe, Color farbe) {
        double oben = Main.HOEHE - 90 - hoehe;
        double mitte = x + 230;
        if (land == Landschaft.WIESE) {
            g.setFill(farbe);
            g.fillOval(x, oben, 460, hoehe * 2 + 90);
            return;
        }
        double unten = Main.HOEHE;
        Grafik.zeichneFlaeche(g, farbe, x, unten, mitte, oben, x + 460, unten);
        switch (land) {
            case WUESTE -> Grafik.zeichneFlaeche(g, Color.web("#8a5a2a", 0.22),
                    mitte, oben, x + 460, unten, mitte + 40, unten);
            case SCHNEE -> Grafik.zeichneFlaeche(g, Color.WHITE, mitte, oben, mitte + 48, oben + 64,
                    mitte + 20, oben + 50, mitte, oben + 72, mitte - 22, oben + 48, mitte - 48, oben + 64);
            default -> {
                // Glühender Krater mit Lava
                Grafik.zeichneFlaeche(g, Color.web("#ff6a2a"), mitte - 14, oben + 16, mitte, oben + 4,
                        mitte + 14, oben + 16, mitte + 8, oben + 60, mitte + 2, oben + 26, mitte - 6, oben + 90);
            }
        }
    }

    /** Baum, Kaktus, Tanne oder verbrannter Baum. */
    private static void zeichnePflanze(GraphicsContext g, Landschaft land, double x) {
        double y = BODEN + 5;
        switch (land) {
            case WIESE -> {
                g.setFill(Color.web("#7a5233"));
                g.fillRect(x - 5, y - 50, 10, 50);
                g.setFill(Color.web("#4f9560"));
                g.fillOval(x - 34, y - 105, 68, 66);
                g.setFill(Color.web("#63ab70"));
                g.fillOval(x - 26, y - 104, 40, 38);
            }
            case WUESTE -> {
                g.setFill(Color.web("#5f8f4e"));
                g.fillRoundRect(x - 8, y - 84, 16, 84, 14, 14);
                g.fillRoundRect(x - 30, y - 62, 11, 30, 10, 10);
                g.fillRoundRect(x - 30, y - 42, 26, 10, 8, 8);
                g.fillRoundRect(x + 19, y - 72, 11, 32, 10, 10);
                g.fillRoundRect(x + 4, y - 50, 26, 10, 8, 8);
            }
            case SCHNEE -> {
                for (int i = 0; i < 3; i++) {
                    double breit = 34 - i * 8;
                    double unten = y - 12 - i * 26;
                    Grafik.zeichneFlaeche(g, Color.web("#2f5a5e"), x - breit, unten, x, unten - 44, x + breit, unten);
                    Grafik.zeichneFlaeche(g, Color.WHITE, x - 12, unten - 28, x, unten - 44, x + 12, unten - 28);
                }
            }
            default -> {
                g.setStroke(Color.web("#170c1c"));
                g.setLineWidth(8);
                g.strokeLine(x, y, x, y - 80);
                g.setLineWidth(4);
                g.strokeLine(x, y - 45, x - 26, y - 78);
                g.strokeLine(x, y - 60, x + 24, y - 96);
            }
        }
    }

    /** Schneeflocken fallen (Richtung 1), Funken steigen auf (Richtung -1). */
    private static void zeichneFlocken(GraphicsContext g, Color farbe, int richtung, double zeit) {
        g.setFill(farbe);
        for (int i = 0; i < 60; i++) {
            double x = (i * 137 + Math.sin(zeit + i) * 20) % Main.BREITE;
            double y = i * 71 + richtung * zeit * (30 + i % 5 * 12);
            double groesse = 2 + i % 3;
            g.fillOval(x, (y % 540 + 540) % 540, groesse, groesse);
        }
    }

    /** Die Arena: Dämonen auf der Tribüne, Fackeln und Feuer unter dem Gitter. */
    private static void zeichneArena(GraphicsContext g, Landschaft land, double kameraX, double zeit) {
        double versatz = -kameraX * 0.5;
        for (int reihe = 0; reihe < 3; reihe++) {
            double y = 110 + reihe * 80;
            for (int i = 0; i < 24; i++) {
                double huepfen = Math.abs(Math.sin(zeit * 4 + i * 1.7 + reihe)) * 9;
                zeichneZuschauer(g, versatz + i * 62 + reihe % 2 * 30, y - huepfen, i + reihe);
            }
            // Die Mauer vor der Reihe
            g.setFill(reihe % 2 == 0 ? land.vorne : land.hinten);
            g.fillRect(0, y + 34, Main.BREITE, 48);
            g.setFill(Color.web("#5a2a1c"));
            g.fillRect(0, y + 34, Main.BREITE, 5);
        }
        g.setFill(land.hinten);
        g.fillRect(0, 352, Main.BREITE, 200);
        for (int i = 0; i < 9; i++) {
            zeichneFackel(g, versatz + 60 + i * 180, 370, zeit + i);
        }
        zeichneFeuer(g, kameraX, zeit);
    }

    private static void zeichneZuschauer(GraphicsContext g, double x, double y, int nr) {
        Color[] farben = {Color.web("#6b1f1a"), Color.web("#4a2350"), Color.web("#5b3a16"), Color.web("#2f3f3a")};
        Color farbe = farben[nr % farben.length];
        Color horn = Color.web("#b79c74");
        Grafik.zeichneFlaeche(g, horn, x + 5, y + 8, x - 1, y - 9, x + 13, y + 3);
        Grafik.zeichneFlaeche(g, horn, x + 27, y + 8, x + 33, y - 9, x + 19, y + 3);
        g.setFill(farbe);
        g.fillOval(x + 3, y, 26, 25);
        g.fillRoundRect(x - 4, y + 20, 40, 30, 16, 16);
        if (nr % 3 == 0) {
            // Manche jubeln mit erhobenen Armen
            g.fillRoundRect(x - 9, y - 4, 8, 34, 8, 8);
            g.fillRoundRect(x + 33, y - 4, 8, 34, 8, 8);
        }
        g.setFill(Color.web("#ffd23d"));
        g.fillOval(x + 9, y + 9, 5, 4);
        g.fillOval(x + 18, y + 9, 5, 4);
        g.setFill(Color.web("#1c0806"));
        g.fillOval(x + 11, y + 16, 10, 5);
    }

    private static void zeichneFackel(GraphicsContext g, double x, double y, double zeit) {
        double flackern = Math.sin(zeit * 11) * 4;
        g.setFill(Color.web("#ff9a3d", 0.14));
        g.fillOval(x - 42, y - 62, 84, 84);
        g.setFill(Color.web("#6e5a4c"));
        g.fillRect(x - 4, y, 8, 34);
        Grafik.zeichneFlaeche(g, Color.web("#ff7a1f"), x - 10, y, x + flackern / 2, y - 36 - flackern, x + 10, y);
        Grafik.zeichneFlaeche(g, Color.web("#ffd84d"), x - 5, y, x, y - 20 - flackern, x + 5, y);
    }

    /** Das Feuer brodelt nur, es tut nicht weh. */
    private static void zeichneFeuer(GraphicsContext g, double kameraX, double zeit) {
        g.setFill(new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#ff5a1f", 0)), new Stop(1, Color.web("#ff7a1f", 0.65))));
        g.fillRect(0, 350, Main.BREITE, 100);
        for (int i = 0; i < 60; i++) {
            double x = i * 34 - kameraX;
            double hoehe = 22 + 20 * Math.sin(zeit * 5 + i * 2.1) + 12 * Math.sin(zeit * 8 + i);
            Grafik.zeichneFlaeche(g, Color.web("#ff6a1a", 0.75), x - 22, BODEN, x, BODEN - 18 - hoehe, x + 22, BODEN);
            Grafik.zeichneFlaeche(g, Color.web("#ffd23d", 0.8), x - 10, BODEN, x + 3, BODEN - 8 - hoehe / 2, x + 12, BODEN);
        }
        // Glühende Blasen steigen auf
        g.setFill(Color.web("#ffb347", 0.8));
        for (int i = 0; i < 30; i++) {
            double hoch = (zeit * (40 + i % 4 * 15) + i * 53) % 210;
            double groesse = 9 - hoch / 30;
            g.fillOval(i * 67 - kameraX + Math.sin(zeit * 2 + i) * 8, BODEN - hoch, groesse, groesse);
        }
    }
}
