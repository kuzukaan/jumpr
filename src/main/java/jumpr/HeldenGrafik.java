package jumpr;

import java.util.Locale;
import java.util.Random;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * Zeichnet die fünf Spielfiguren in einem Feld von 200 x 250: Die Füße stehen bei x = 100 und y = 235.
 * Reihenfolge: Haare hinten, Arme, Beine, Kleidung, Kopf und zuletzt Hut oder Frisur.
 */
class HeldenGrafik {

    private static final int KURDE = 0;
    private static final int ARMENIER = 1;
    private static final int ARABER = 2;
    private static final int BLOND = FigurenGrafik.BLOND;
    private static final int FRAU = FigurenGrafik.FRAU;

    private static final Color BRAUN = Color.web("#e8a878");
    private static final Color[] HAUT = {BRAUN, BRAUN, BRAUN, Color.web("#ffd0aa"), Color.web("#e2a273")};
    private static final Color[] HAARE = {Color.web("#33231f"), Color.web("#7a4a24"), Color.web("#2a1e1c"),
            Color.web("#ffcb3d"), Color.web("#7d4826")};
    private static final Color[] AERMEL = {Color.web("#8a9a58"), Color.web("#2f95d0"), Color.web("#f4f6fc"),
            Color.WHITE, Color.web("#ee3a58")};
    private static final Color[] HOSE = {Color.web("#6f7d45"), Color.web("#5a8ba5"), Color.web("#f4f6fc"),
            HAUT[3], Color.web("#7e4a2c")};
    private static final Color[] SCHUHE = {Color.web("#6b3d22"), Color.web("#2b2630"), Color.web("#8a5530"),
            Color.web("#6b4224"), Color.web("#74452a")};
    private static final Color[] AUGEN = {Color.web("#8a5230"), Color.web("#8a5230"), Color.web("#8a5230"),
            Color.web("#3a9bf0"), Color.web("#b5672a")};
    private static final Color SUPER_HAAR = Color.web("#ffd83d");
    private static final Color SUPER_KLEID = Color.web("#fff1c2");
    private static final String GOLD = "#ffcb3d";

    private static final String KOPF = "M60 76Q58 116 88 124Q118 130 138 114Q152 100 149 72Q146 36 104 36Q62 36 60 76Z";
    private static final String RUMPF = "M70 148Q72 128 102 128Q134 128 136 148Q144 176 136 194Q102 206 68 194Q62 174 70 148Z";

    /** "haelt" heißt, die Figur hat eine Waffe und lässt die vordere Hand ruhig. */
    static void zeichne(GraphicsContext g, int figur, Pose pose, boolean istSuper, boolean haelt) {
        boolean schiesst = istSuper && pose.greiftAn();
        zeichneHinten(g, figur, pose, istSuper);
        zeichneArme(g, figur, pose, istSuper, haelt, schiesst);
        zeichneBeine(g, figur, pose);
        switch (figur) {
            case KURDE -> zeichneKurdischeTracht(g, istSuper);
            case ARMENIER -> zeichneBlauenMantel(g, istSuper);
            case ARABER -> zeichneWeissesGewand(g, istSuper);
            case BLOND -> zeichneLederhose(g, istSuper);
            default -> zeichneKleid(g, istSuper);
        }
        zeichneKopfMitHut(g, figur, pose, istSuper);
        if (schiesst) {
            // Zwischen den Händen leuchtet die Energie
            Pinsel.fleck(g, Color.web("#7fd4ff", 0.6), 184, 142, 26, 26);
            Pinsel.fleck(g, Color.WHITE, 184, 142, 12, 12);
        }
    }

    static void zeichneKopfMitHut(GraphicsContext g, int figur, Pose pose, boolean istSuper) {
        zeichneKopf(g, figur, istSuper);
        if (istSuper) {
            zeichneStachelhaare(g);
        } else {
            switch (figur) {
                case KURDE -> zeichneTurban(g, pose);
                case ARMENIER -> zeichneFellmuetze(g);
                case ARABER -> zeichneKopftuch(g);
                case BLOND -> zeichneBlondeHaare(g);
                default -> zeichneFrisur(g);
            }
        }
        if (figur == FRAU) {
            zeichneOhrring(g);
        }
    }

    /** Die vordere Hand am Griff der Waffe. */
    static void zeichneHandAmGriff(GraphicsContext g, int figur) {
        zeichneHand(g, figur, 163, 175, true);
    }

    // ---------- Arme und Beine ----------

    private static void zeichneArme(GraphicsContext g, int figur, Pose pose, boolean istSuper, boolean haelt,
            boolean schiesst) {
        double schwung = pose.schritt() * 16;
        if (schiesst) {
            zeichneArm(g, figur, 74, 110, 170, 168, 152, istSuper);
            zeichneArm(g, figur, 130, 150, 138, 170, 134, istSuper);
            return;
        }
        if (pose.springt()) {
            zeichneArm(g, figur, 74, 50, 156, 34, 144, istSuper);
        } else {
            zeichneArm(g, figur, 74, 50, 152, 41 + schwung, 176 - Math.abs(schwung) / 3, istSuper);
        }
        if (pose.springt() && !haelt) {
            zeichneArm(g, figur, 130, 156, 138, 162, 104, istSuper);
        } else {
            double weg = haelt ? 0 : schwung;
            zeichneArm(g, figur, 130, 156, 150, 163 - weg, 175 - Math.abs(weg) / 3, istSuper);
        }
    }

    /** Ein Arm von der Schulter über den Ellbogen (biegeX, biegeY) bis zur Hand. */
    private static void zeichneArm(GraphicsContext g, int figur, double schulter, double biegeX, double biegeY,
            double handX, double handY, boolean istSuper) {
        boolean muskeln = istSuper && figur != FRAU;
        boolean kurz = figur >= BLOND;
        String weg = weg("M%.1f 146Q%.1f %.1f %.1f %.1f", schulter, biegeX, biegeY, handX, handY);
        double dicke = muskeln ? 19 : figur == FRAU ? 9 : kurz ? 13 : 15;
        Pinsel.schlauch(g, muskeln || kurz ? HAUT[figur] : AERMEL[figur], dicke, weg);
        if (kurz && !muskeln) {
            // Der kurze Ärmel geht nur bis zur Hälfte
            Color stoff = istSuper ? SUPER_KLEID : AERMEL[figur];
            Pinsel.schlauch(g, stoff, figur == FRAU ? 14 : 18, weg("M%.1f 146L%.1f %.1f", schulter,
                    (schulter + biegeX) / 2, (146 + biegeY) / 2));
        }
        zeichneHand(g, figur, handX, handY, handX > schulter);
        if (figur == ARMENIER && !muskeln) {
            // Goldener Reif quer über dem Handgelenk
            double laenge = Math.hypot(biegeX - handX, biegeY - handY);
            double richtungX = (biegeX - handX) / laenge;
            double richtungY = (biegeY - handY) / laenge;
            double reifX = handX + richtungX * 9;
            double reifY = handY + richtungY * 9;
            String reif = weg("M%.1f %.1fL%.1f %.1f", reifX - richtungY * 8, reifY + richtungX * 8,
                    reifX + richtungY * 8, reifY - richtungX * 8);
            Pinsel.linie(g, "#7a520c", 8, reif);
            Pinsel.linie(g, GOLD, 5.5, reif);
        }
    }

    private static void zeichneHand(GraphicsContext g, int figur, double x, double y, boolean rechts) {
        Color haut = HAUT[figur];
        double groesse = figur == FRAU ? 0.9 : 1;
        g.save();
        g.translate(x, y + 3);
        g.scale(groesse, groesse);
        Pinsel.oval(g, haut, 7, 5.5, 4.4, 5.4);
        Pinsel.oval(g, haut, 2, 7.6, 4.4, 5.4);
        Pinsel.oval(g, haut, -4, 6.6, 4.4, 5.4);
        Pinsel.oval(g, haut, 0, 0, 10.4, 9.2);
        // Der Daumen zeigt immer zum Körper
        Pinsel.oval(g, haut, rechts ? -8 : 8, -4, 4.6, 5.2);
        Pinsel.glanz(g, -2, -4, 4, 2, 0.45);
        g.restore();
    }

    private static void zeichneBeine(GraphicsContext g, int figur, Pose pose) {
        if (pose.springt()) {
            zeichneBein(g, figur, 86, 52, 206, 38);
            zeichneBein(g, figur, 116, 132, 212, -8);
            return;
        }
        double weite = pose.schritt() * 22;
        zeichneBein(g, figur, 86, 82 - weite, 222 - Math.max(0, weite) * 0.4, Math.max(0, weite) * 1.4);
        zeichneBein(g, figur, 116, 116 + weite, 222 - Math.max(0, -weite) * 0.4, Math.max(0, -weite) * 1.4);
    }

    /** Ein Bein von der Hüfte bis zum Schuh. Der hintere Schuh ist gekippt. */
    private static void zeichneBein(GraphicsContext g, int figur, double huefte, double fussX, double fussY,
            double winkel) {
        double dicke = figur == KURDE ? 20 : figur == FRAU ? 12 : 15;
        Pinsel.schlauch(g, HOSE[figur], dicke, weg("M%.1f 186L%.1f %.1f", huefte, fussX, fussY - 9));
        if (figur == BLOND) {
            // Trachtensocken mit grünem Rand
            double mitteX = (huefte + fussX * 2) / 3;
            double mitteY = (186 + (fussY - 9) * 2) / 3;
            Pinsel.schlauch(g, Color.web("#f6f1e2"), 16, weg("M%.1f %.1fL%.1f %.1f", mitteX, mitteY, fussX, fussY - 9));
            Pinsel.linie(g, "#4fa04f", 4, weg("M%.1f %.1fh16", mitteX - 8, mitteY - 5));
        }
        g.save();
        g.translate(fussX, fussY);
        g.rotate(winkel);
        Color farbe = SCHUHE[figur];
        Pinsel.flaeche(g, farbe, "M-15 9Q-18 -10 -3 -11Q7 -10 13 -5Q25 -3 24 9Z");
        Pinsel.flaeche(g, farbe.darker(), "M-16 7H25Q25 13 20 13H-12Q-17 13 -16 7Z");
        Pinsel.linie(g, Pinsel.dunkel(farbe), 1.5, "M-3 -10Q2 -3 -2 6");
        Pinsel.glanz(g, 12, -1, 6, 2.6, 0.45);
        g.restore();
    }

    // ---------- Kleidung ----------

    /** Olivgrüne Jacke mit Taschen und gemustertem Stoffgürtel. */
    private static void zeichneKurdischeTracht(GraphicsContext g, boolean istSuper) {
        String jacke = "#8a9a58";
        Pinsel.flaeche(g, jacke, RUMPF);
        if (istSuper) {
            zeichneMuskeln(g, KURDE);
        } else {
            Pinsel.flaeche(g, "#f3e6c8", "M90 129L103 150L118 129Z");
            Pinsel.linie(g, "#454d38", 2, "M103 150V178");
            for (int x = 77; x <= 113; x += 36) {
                Pinsel.flaeche(g, "#9dad68", weg("M%d 148h17v15q-9 4 -17 0Z", x));
                Pinsel.linie(g, "#454d38", 1.3, weg("M%d 153h17", x));
                Pinsel.fleck(g, Color.web("#ffd84f"), x + 8.5, 156, 1.9, 1.9);
            }
            Pinsel.falten(g, jacke, "M74 166Q78 170 77 174", "M131 164Q128 170 130 175");
        }
        Pinsel.flaeche(g, "#d32f42", "M65 174Q102 188 139 174L139 192Q102 206 66 192Z");
        Pinsel.rauten(g, "#ffd84f", 76, 185.5, 89, 188.3, 102, 189.5, 115, 188.5, 128, 186);
        Pinsel.linie(g, "#ffd84f", 1.3, "M66 177Q102 190 138 177M66 190Q102 203 138 190");
        // Das Ende vom Gürtel hängt herunter und hat Fransen
        Pinsel.flaeche(g, "#d32f42", "M72 190L87 194L82 211L67 207Z");
        Pinsel.linie(g, "#ffd84f", 1.6, "M69 203L83 207M69 208l-1.5 6M73 209l-1.5 6M77 210l-1.5 6M81 211l-1.5 6");
    }

    /** Blauer Mantel mit goldener Borte, gestreiftes Hemd, Dolch und dicke Goldkette. */
    private static void zeichneBlauenMantel(GraphicsContext g, boolean istSuper) {
        String blau = "#2f95d0";
        Pinsel.flaeche(g, "#fbf0dc", "M80 130H124V196H80Z");
        Pinsel.linie(g, "#d2525a", 2.6, "M90 134V190M98 134V190M107 134V190M115 134V190");
        Pinsel.flaeche(g, blau, "M84 129Q70 130 69 148Q64 172 54 206Q70 214 86 208L90 170Z");
        Pinsel.flaeche(g, blau, "M121 129Q136 130 136 148Q142 172 152 204Q136 214 118 208L115 170Z");
        Pinsel.linie(g, GOLD, 4, "M85 130L90 170L86 207Q70 213 55 206M120 130L115 170L118 207Q136 213 151 204");
        Pinsel.falten(g, blau, "M76 184Q72 196 68 203", "M130 184Q134 196 138 203", "M75 152Q78 160 75 168");
        if (istSuper) {
            zeichneMuskeln(g, ARMENIER);
        }
        // Gürtel und Dolch
        Pinsel.flaeche(g, "#54382c", "M68 174Q102 184 138 174L139 185Q102 196 67 185Z");
        Pinsel.oval(g, Color.web("#e6ebf3"), 102, 184, 6, 5);
        Pinsel.flaeche(g, "#c22c40", "M76 176L112 200L107 208L71 185Z");
        Pinsel.flaeche(g, GOLD, "M66 170L82 180L76 190L60 180Z");
        // Die Kette bekommt eine dunkle Kante und helle Glieder
        String kette = "M82 130Q84 152 102 157Q121 152 124 130";
        Pinsel.linie(g, "#7a520c", 9, kette);
        Pinsel.linie(g, "#ffd84a", 5.5, kette);
        g.setLineDashes(1, 5);
        Pinsel.linie(g, "#fff6c8", 2.4, kette);
        g.setLineDashes();
        Pinsel.oval(g, Color.web("#ffd23a"), 102, 163, 9.5, 9.5);
        Pinsel.linie(g, "#9a6408", 2.2, "M102 158V168M97 163H107");
    }

    /** Langes weißes Gewand mit Knöpfen, Quaste und goldenem Saum. */
    private static void zeichneWeissesGewand(GraphicsContext g, boolean istSuper) {
        Pinsel.flaeche(g, "#f4f6fc", "M70 146Q74 128 102 128Q132 128 136 146L150 208Q102 224 54 208Z");
        Pinsel.falten(g, "#aab4cc", "M80 178Q76 196 72 211", "M92 188Q90 202 88 214", "M116 188Q118 202 121 214",
                "M126 178Q132 196 136 209");
        Pinsel.linie(g, "#d8b45a", 1.8, "M56 205Q102 220 148 205");
        if (istSuper) {
            zeichneMuskeln(g, ARABER);
            Pinsel.flaeche(g, "#d8b45a", "M66 174Q102 186 138 174L139 184Q102 196 65 184Z");
            return;
        }
        Pinsel.linie(g, "#aab4c8", 2.2, "M103 134V178");
        for (int y = 146; y <= 170; y += 12) {
            Pinsel.oval(g, Color.web("#cdd5e4"), 103, y, 2.5, 2.5);
        }
        Pinsel.linie(g, "#c4ccdc", 1.8, "M108 134Q114 144 111 154");
        Pinsel.flaeche(g, "#d8b45a", "M108 153H114L113 163H109Z");
    }

    /** Kariertes Hemd und Lederhose mit bestickten Hosenträgern. */
    private static void zeichneLederhose(GraphicsContext g, boolean istSuper) {
        String leder = "#a5682f";
        String faden = "#ffe08a";
        Pinsel.flaeche(g, "#ffffff", RUMPF);
        if (istSuper) {
            zeichneMuskeln(g, BLOND);
        } else {
            Pinsel.linie(g, "#ea7680", 2, "M78 133V172M90 131V172M103 131V172M117 131V172M128 133V172"
                    + "M72 140H134M72 150H134M72 160H134");
        }
        Pinsel.flaeche(g, leder, "M66 164Q102 176 139 164L142 198Q124 206 106 201L102 192L98 201Q80 206 63 198Z");
        Pinsel.flaeche(g, leder, "M80 129L90 128L92 170H82Z");
        Pinsel.flaeche(g, leder, "M126 129L116 128L114 170H124Z");
        Pinsel.flaeche(g, leder, "M86 144H120V156H86Z");
        Pinsel.linie(g, faden, 2.4, "M95 152L99 147L103 152L107 147L111 152M90 174V188H115V174"
                + "M68 194Q82 200 96 196M108 196Q124 200 137 194");
        Pinsel.falten(g, leder, "M72 176Q70 186 69 192", "M134 176Q136 186 136 192");
        Pinsel.oval(g, Color.web("#fff3cf"), 87, 170, 3.5, 3.5);
        Pinsel.oval(g, Color.web("#fff3cf"), 119, 170, 3.5, 3.5);
    }

    /** Ein Kleid mit schmaler Taille und Falten. Mit Superkraft wird es hell und bekommt ein goldenes Tuch. */
    private static void zeichneKleid(GraphicsContext g, boolean istSuper) {
        if (istSuper) {
            Pinsel.flaeche(g, GOLD, "M84 160Q54 164 24 152Q34 168 22 180Q54 186 86 168Z");
        }
        Color stoff = istSuper ? SUPER_KLEID : AERMEL[FRAU];
        Pinsel.flaeche(g, stoff, "M82 131Q90 129 94 129L103 139L113 129Q118 129 124 131Q130 146 121 163Q138 176 150 194"
                + "Q142 203 132 199Q124 208 114 203Q103 211 92 203Q82 208 74 199Q64 203 55 194Q68 176 85 163Q76 146 82 131Z");
        Pinsel.falten(g, istSuper ? "#e0b94a" : "#ee3a58", "M88 172Q82 186 75 197", "M97 174Q95 190 92 201",
                "M110 174Q111 190 114 201", "M118 172Q126 186 132 197");
        Pinsel.linie(g, GOLD, 2.6, "M56 193Q64 201 74 197Q82 206 92 201Q103 209 114 201Q124 206 132 197Q142 201 149 193");
        Pinsel.flaeche(g, istSuper ? "#e0a400" : "#7a1830", "M83 156Q102 163 122 156L123 167Q102 174 82 167Z");
        Pinsel.oval(g, Color.web("#ffd23a"), 102, 165, 5.5, 5.5);
        // Hals und Kette mit Stein
        Pinsel.fuelle(g, HAUT[FRAU], "M94 126H113V129L103 139L94 129Z");
        Pinsel.linie(g, GOLD, 2.2, "M91 129L103 145L115 129");
        Pinsel.flaeche(g, "#3fd0da", "M103 143L107 149L103 155L99 149Z");
    }

    /** Mit Superkraft sind Brust und Bauch frei. */
    private static void zeichneMuskeln(GraphicsContext g, int figur) {
        Pinsel.flaeche(g, HAUT[figur], "M60 146Q64 126 102 126Q142 126 146 146Q146 164 134 180H72Q60 164 60 146Z");
        Pinsel.linie(g, Color.web("#8a4a30", 0.7), 2, "M76 146Q80 160 101 156M105 156Q126 160 130 146M103 134V178"
                + "M86 166H120M88 174H118");
        Pinsel.glanz(g, 86, 143, 8, 4, 0.35);
        Pinsel.glanz(g, 116, 143, 8, 4, 0.35);
    }

    // ---------- Kopf ----------

    private static void zeichneKopf(GraphicsContext g, int figur, boolean istSuper) {
        Color haut = HAUT[figur];
        boolean frau = figur == FRAU;
        if (figur != KURDE && figur != ARABER) {
            Pinsel.flaeche(g, haut.interpolate(Color.web("#7a3040"), 0.2), "M92 108H116V130Q104 141 92 130Z");
        }
        Pinsel.oval(g, haut, 61, 88, 10, 12);
        Pinsel.fleck(g, haut.interpolate(Color.web("#7a2a10"), 0.4), 60, 89, 5, 7);
        Pinsel.flaeche(g, haut, frau
                ? "M62 74Q60 104 84 119Q104 131 126 117Q149 101 147 72Q144 36 104 36Q64 36 62 74Z" : KOPF);
        // Rote Wangen
        Pinsel.fleck(g, Color.web("#ff5f5a", 0.22), 86, 98, 9, 5.5);
        Pinsel.fleck(g, Color.web("#ff5f5a", 0.22), 141, 96, 6, 5);
        if (figur == KURDE || figur == ARABER) {
            zeichneBart(g, HAARE[figur]);
        }
        Color iris = istSuper ? Color.web("#12c5b0") : AUGEN[figur];
        zeichneAuge(g, 101, 77, 10, 14.5, iris, frau);
        zeichneAuge(g, 128, 75, 8.8, 14, iris, frau);
        zeichneBrauen(g, istSuper ? Color.web("#e0a400") : figur == BLOND ? Color.web("#d89a1e") : HAARE[figur], frau);
        if (figur == ARMENIER) {
            zeichneSchnurrbart(g);
        } else if (figur == BLOND) {
            zeichneMund(g, "M95 110Q114 118 135 108Q131 127 112 126Q98 124 95 110Z",
                    "M99 112Q114 118 131 111L130 114Q114 121 100 116Z");
        } else if (frau) {
            Pinsel.flaeche(g, "#e0405c", "M106 108Q112 103.5 117 106Q122 103 129 106.5Q126 114 117 115Q109 114.5 106 108Z");
            Pinsel.linie(g, "#8a1a34", 1.3, "M107 108Q117 110.5 128 107");
        }
        // Die Nase kommt über den Bart
        Color nase = haut.interpolate(Color.web("#ff8a6a"), 0.16);
        if (frau) {
            Pinsel.oval(g, nase, 120, 95, 6, 5.2);
            Pinsel.glanz(g, 118.5, 93, 2.2, 1.5, 0.8);
        } else {
            Pinsel.oval(g, nase, 122, 97, 15, 12);
            Pinsel.glanz(g, 117, 91, 5.5, 3.3, 0.75);
        }
    }

    private static void zeichneAuge(GraphicsContext g, double x, double y, double breit, double hoch, Color iris,
            boolean frau) {
        double b = frau ? breit + 1.5 : breit;
        g.setFill(Color.WHITE);
        g.fillOval(x - b, y - hoch, b * 2, hoch * 2);
        g.setStroke(Color.web("#4a2430"));
        g.setLineWidth(1.5);
        g.strokeOval(x - b, y - hoch, b * 2, hoch * 2);
        // Iris, unten heller, dann Pupille und zwei Lichtpunkte
        Pinsel.fleck(g, iris.interpolate(Color.BLACK, 0.55), x + 2.6, y + 1.5, b * 0.7, hoch * 0.76);
        Pinsel.fleck(g, iris, x + 2.6, y + 3.5, b * 0.58, hoch * 0.58);
        Pinsel.fleck(g, Color.web("#10060e"), x + 2.9, y + 1.5, b * 0.38, hoch * 0.44);
        Pinsel.fleck(g, Color.WHITE, x + 5, y - 4, 2.9, 3.9);
        Pinsel.fleck(g, Color.WHITE, x - 0.5, y + 7, 1.7, 1.7);
        // Das Lid, bei der Frau dicker und mit Wimpern
        Pinsel.linie(g, "#2c1510", frau ? 3.6 : 2.2, weg("M%.1f %.1fQ%.1f %.1f %.1f %.1f", x - b, y - 6, x, y - hoch - 6,
                x + b, y - 6));
        if (frau) {
            double seite = x < 110 ? -1 : 1;
            Pinsel.linie(g, "#2c1510", 2.2, weg("M%.1f %.1fl%.1f -4M%.1f %.1fl%.1f -5", x + seite * b, y - 6, seite * 6,
                    x + seite * (b - 2), y - 10, seite * 5));
        }
    }

    private static void zeichneBrauen(GraphicsContext g, Color farbe, boolean frau) {
        if (frau) {
            Pinsel.linie(g, farbe, 2.6, "M89 54Q98 46 109 51M122 51Q130 45 138 50");
        } else {
            Pinsel.flaeche(g, farbe, "M86 60Q95 48 111 55L110 60Q98 55 89 63Z");
            Pinsel.flaeche(g, farbe, "M121 55Q132 47 142 56L140 60Q131 53 122 60Z");
        }
    }

    private static void zeichneBart(GraphicsContext g, Color haar) {
        Pinsel.flaeche(g, haar, "M61 86Q68 99 82 98Q98 88 122 104Q138 100 150 83Q155 108 143 122Q136 131 128 132"
                + "Q120 138 111 135Q100 138 92 131Q82 130 76 120Q62 110 61 86Z");
        Pinsel.straehnen(g, haar, "M70 104Q76 116 84 122", "M78 106Q82 116 90 123", "M88 126Q96 131 104 132",
                "M100 127Q108 131 116 131", "M120 128Q130 126 136 118", "M142 100Q141 112 136 120");
        zeichneMund(g, "M97 114Q112 120 131 112Q127 127 112 127Q101 126 97 114Z",
                "M100 115.5Q113 119.5 128 114L126.5 117.5Q112 122 102 118.5Z");
        Pinsel.flaeche(g, haar, "M122 104Q112 95 100 101Q93 105 86 104Q92 115 106 114Q116 112 122 108Q132 114 142 111"
                + "Q149 107 151 99Q144 103 139 100Q130 96 122 104Z");
        Pinsel.straehnen(g, haar, "M94 107Q104 108 112 102", "M96 110Q108 110 116 104", "M130 102Q138 107 146 104");
    }

    /** Ein lachender Mund mit Zähnen und Zunge. */
    private static void zeichneMund(GraphicsContext g, String mund, String zaehne) {
        Pinsel.flaeche(g, "#8e2030", mund);
        Pinsel.fleck(g, Color.web("#f07a7a"), 113, 123.5, 6.5, 2.5);
        Pinsel.fuelle(g, Color.WHITE, zaehne);
    }

    private static void zeichneSchnurrbart(GraphicsContext g) {
        Color haar = HAARE[ARMENIER];
        Pinsel.linie(g, "#8e3a2c", 3, "M106 117Q118 123 130 115");
        Pinsel.flaeche(g, haar, "M122 104Q110 93 97 101Q88 108 78 105Q82 119 99 118Q114 116 122 109Q132 117 145 113"
                + "Q155 107 156 98Q149 103 142 100Q131 95 122 104Z");
        Pinsel.straehnen(g, haar, "M86 110Q100 113 112 103", "M90 114Q106 115 117 106", "M130 103Q140 109 150 104",
                "M128 107Q138 112 147 108");
    }

    // ---------- Hüte und Haare ----------

    /** Alles, was hinter dem Körper hängt. Beim Springen weht es nach hinten. */
    private static void zeichneHinten(GraphicsContext g, int figur, Pose pose, boolean istSuper) {
        boolean weht = pose.springt() || Math.abs(pose.schritt()) > 0.01;
        if (figur == FRAU) {
            Color haar = istSuper ? SUPER_HAAR : HAARE[FRAU];
            if (weht || istSuper) {
                Pinsel.flaeche(g, haar, "M66 40Q38 44 22 66Q4 74 4 92Q-8 104 0 122Q14 132 26 124Q42 132 54 118Q74 116 80 104"
                        + "H132Q134 124 146 136Q158 138 160 126Q168 108 160 90Q166 58 142 40Z");
                Pinsel.straehnen(g, haar, "M52 62Q26 72 14 92Q6 102 8 116", "M54 72Q32 82 24 100Q16 110 18 122",
                        "M60 84Q42 92 38 106Q32 114 30 122", "M62 96Q52 104 46 114");
            } else {
                Pinsel.flaeche(g, haar, "M66 40Q36 62 42 96Q30 112 38 132Q30 150 44 168Q40 178 50 184Q66 182 72 164"
                        + "Q82 150 80 128L84 108H130L132 128Q132 148 142 160Q146 172 160 172Q168 164 162 154Q174 138 164 122"
                        + "Q172 104 162 90Q166 58 142 40Z");
                Pinsel.straehnen(g, haar, "M54 78Q46 98 52 114Q44 132 54 150", "M60 84Q54 104 60 120Q52 140 60 160",
                        "M48 104Q42 118 48 132", "M156 86Q162 104 154 120Q164 138 154 156",
                        "M148 110Q144 128 152 142Q150 152 154 162");
            }
        } else if (figur == ARMENIER && !istSuper) {
            Pinsel.flaeche(g, HAARE[ARMENIER], "M62 56Q46 84 56 112Q66 112 70 100L72 70Z");
        } else if (figur == ARABER && !istSuper) {
            Pinsel.flaeche(g, "#e6eaf4", weht ? "M60 60Q30 76 14 112Q40 126 72 122L78 86Z"
                    : "M60 60Q42 98 50 146Q68 156 84 136L78 90Z");
        }
    }

    /** Ein Hut wirft einen Schatten auf die Stirn, aber nur auf den Kopf. */
    private static void zeichneHutschatten(GraphicsContext g, String weg) {
        g.save();
        g.beginPath();
        g.appendSVGPath(KOPF);
        g.clip();
        Pinsel.fuelle(g, Color.web("#3a1030", 0.18), weg);
        g.restore();
    }

    /** Gewickelte Stoffbahnen mit Rauten, ein Ende weht zur Seite. */
    private static void zeichneTurban(GraphicsContext g, Pose pose) {
        Pinsel.flaeche(g, "#b3283a", pose.springt() ? "M60 60Q34 58 16 44L12 62Q36 80 66 76Z"
                : "M60 60Q44 76 30 104L46 112Q62 90 70 74Z");
        zeichneHutschatten(g, "M56 46H154V68Q104 46 54 76Z");
        Pinsel.flaeche(g, "#3a2c34", "M58 44Q62 6 104 6Q148 6 150 46Z");
        Pinsel.flaeche(g, "#d32f42", "M56 46Q104 22 152 46Q158 54 153 64Q104 40 56 68Q50 56 56 46Z");
        Pinsel.flaeche(g, "#3f6cb0", "M58 28Q104 4 149 28Q155 38 151 47Q104 24 57 49Q52 38 58 28Z");
        Pinsel.rauten(g, "#fff0d0", 68, 54, 85, 48, 104, 45.5, 123, 47, 141, 52);
        Pinsel.rauten(g, "#ffb347", 69, 35, 86, 28.5, 104, 26, 122, 28, 139, 34);
        Pinsel.linie(g, "#ffd84f", 1.5, "M57 51Q104 26 151 50M57 65Q104 38 153 61");
        Pinsel.linie(g, "#a8c8ff", 1.2, "M59 31Q104 7 148 31M59 46Q104 22 150 44");
        Pinsel.glanz(g, 82, 15, 14, 4, 0.3);
    }

    private static void zeichneFellmuetze(GraphicsContext g) {
        zeichneHutschatten(g, "M54 46H156V59Q104 38 52 63Z");
        Pinsel.flaeche(g, "#5a4034", "M54 56Q46 52 52 44Q43 38 49 30Q41 22 49 14Q43 4 53 0Q53 -10 64 -7Q70 -16 78 -10"
                + "Q85 -18 92 -12Q99 -20 106 -13Q113 -20 120 -12Q128 -18 134 -9Q143 -14 147 -5Q157 -6 157 2Q167 8 160 16"
                + "Q168 24 159 32Q166 40 157 46Q162 54 154 55Q146 42 140 46Q132 36 124 41Q114 32 104 38Q94 32 86 41"
                + "Q76 37 70 47Q60 46 54 56Z");
        // Viele kurze Striche sehen wie Fell aus. Mit fester Zahl 5 sind sie immer an derselben Stelle.
        Random zufall = new Random(5);
        Color[] fell = {Color.web("#7d5c4a"), Color.web("#a07c64"), Color.web("#38261f"), Color.web("#38261f")};
        g.setLineWidth(1.7);
        for (int i = 0; i < 80; i++) {
            double x = 57 + zufall.nextDouble() * 92;
            double y = -6 + zufall.nextDouble() * 40;
            g.setStroke(fell[i % fell.length]);
            g.strokeLine(x, y, x + (x - 104) * 0.05, y + 6);
        }
        Pinsel.glanz(g, 84, 2, 20, 5, 0.12);
    }

    private static void zeichneKopftuch(GraphicsContext g) {
        String tuch = "M52 72Q44 4 104 4Q164 4 156 72Q160 96 154 124Q144 108 146 74Q104 44 70 72Q66 100 52 120Q44 98 52 72Z";
        zeichneHutschatten(g, "M56 45H157V85L147 83Q105 53 71 81L65 115H56Z");
        Pinsel.flaeche(g, "#fbfcff", tuch);
        Pinsel.falten(g, "#aab4cc", "M62 72Q60 92 54 106", "M70 14Q62 24 60 36", "M150 78Q153 96 151 110",
                "M58 66Q56 80 53 90");
        // Die schwarze Kordel geht zweimal um den Kopf
        Pinsel.linie(g, "#1b151c", 8, "M53 46Q104 20 155 46M52 58Q104 32 156 58");
        Pinsel.linie(g, "#6d6470", 1.8, "M66 38Q100 24 134 34");
    }

    private static void zeichneBlondeHaare(GraphicsContext g) {
        Color haar = HAARE[BLOND];
        zeichneHutschatten(g, "M56 35H157V65Q147 51 133 51Q119 59 105 53Q91 65 77 63Q75 77 65 89H56Z");
        Pinsel.flaeche(g, haar, "M59 86Q50 74 52 62Q42 50 52 42Q48 26 62 22Q66 6 84 11Q94 -4 110 3Q124 -8 136 6Q152 6 152 24"
                + "Q164 38 154 64Q148 50 138 45Q132 55 120 47Q112 57 100 47Q92 61 77 57Q75 73 67 85Z");
        Pinsel.straehnen(g, haar, "M62 66Q56 46 68 30", "M68 62Q62 46 74 32", "M74 28Q86 16 102 21",
                "M78 34Q90 22 106 27", "M84 50Q92 36 108 36", "M90 53Q98 42 112 42", "M106 34Q122 18 142 28",
                "M112 40Q128 26 148 38", "M120 45Q132 36 150 50", "M108 18Q122 6 138 16");
        Pinsel.glanz(g, 112, 14, 16, 4, 0.6);
    }

    private static void zeichneFrisur(GraphicsContext g) {
        Color haar = HAARE[FRAU];
        zeichneHutschatten(g, "M56 45H157V97L150 93Q147 67 127 51Q105 75 77 71Q71 83 71 115H56Z");
        Pinsel.flaeche(g, haar, "M59 106Q40 58 68 26Q104 -4 142 22Q166 46 153 92Q149 64 127 42Q116 60 96 63Q108 56 112 46"
                + "Q98 62 77 63Q69 78 70 108Q66 114 59 106Z");
        Pinsel.straehnen(g, haar, "M64 96Q52 60 74 34", "M68 84Q62 56 82 34", "M74 62Q92 58 108 42",
                "M82 56Q100 48 116 34", "M88 40Q104 26 126 34", "M96 24Q118 18 136 34", "M132 42Q148 56 150 76",
                "M128 30Q146 40 152 62", "M78 34Q90 20 108 18");
        Pinsel.glanz(g, 96, 22, 24, 5, 0.3);
    }

    private static void zeichneOhrring(GraphicsContext g) {
        g.setStroke(Color.web("#7a520c"));
        g.setLineWidth(5);
        g.strokeOval(55.5, 108.5, 15, 15);
        g.setStroke(Color.web("#ffd84a"));
        g.setLineWidth(3);
        g.strokeOval(55.5, 108.5, 15, 15);
    }

    /** Mit Superkraft stehen bei allen goldene Haare nach oben. */
    private static void zeichneStachelhaare(GraphicsContext g) {
        Pinsel.flaeche(g, SUPER_HAAR, "M62 92L44 74L56 68L26 40L52 42L42 2L72 24L82 -26L104 14L126 -20L132 20L164 0L154 38"
                + "L176 40L154 64L138 54L128 66L114 52L102 68L90 54L82 74L72 62L70 90Z");
        Pinsel.linie(g, "#e0a400", 2.5, "M58 22L74 44M86 -4L92 34M123 -2L116 34M152 18L134 42M44 50L62 58");
        Pinsel.linie(g, "#fff6c0", 2.5, "M78 10L84 34M104 24L104 42M132 28L126 40");
    }

    /** Setzt Zahlen in einen Weg ein, immer mit Punkt statt Komma. */
    private static String weg(String form, Object... zahlen) {
        return String.format(Locale.ROOT, form, zahlen);
    }
}
