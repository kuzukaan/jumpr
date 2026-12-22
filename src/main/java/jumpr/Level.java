package jumpr;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.canvas.GraphicsContext;

/** Lädt ein Level aus einer Textdatei. Jedes Zeichen ist ein Feld (siehe README). */
public class Level {

    /** Alle Level der Welt in der richtigen Reihenfolge. */
    public static final String[] NAMEN = {"1-1", "1-2", "1-3", "1-4"};

    /** Seitenlänge eines Blocks in Pixel. */
    public static final int BLOCK = 45;

    private final char[][] felder;
    private final List<Muenze> muenzen = new ArrayList<>();
    private final List<Gegner> gegner = new ArrayList<>();
    private final List<Plattform> plattformen = new ArrayList<>();
    private Zieltor zieltor;
    private double startX;
    private double startY;

    public Level(String name) {
        List<String> zeilen = lade("/level/" + name + ".txt");
        felder = new char[zeilen.size()][];
        for (int zeile = 0; zeile < felder.length; zeile++) {
            felder[zeile] = zeilen.get(zeile).toCharArray();
            for (int spalte = 0; spalte < felder[zeile].length; spalte++) {
                erstelleObjekt(felder[zeile][spalte], spalte * BLOCK, zeile * BLOCK);
            }
        }
    }

    private List<String> lade(String datei) {
        try (InputStream in = Level.class.getResourceAsStream(datei)) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8).lines().toList();
        } catch (IOException e) {
            throw new RuntimeException("Level nicht lesbar: " + datei, e);
        }
    }

    /** x und y sind die linke obere Ecke des Feldes, "unten" ist der Boden. */
    private void erstelleObjekt(char zeichen, double x, double y) {
        double unten = y + BLOCK;
        switch (zeichen) {
            case 'o' -> muenzen.add(new Muenze(x + 10, y + 10));
            case 'G' -> gegner.add(new Gegner(x + 5, unten - 28));
            case 'X' -> gegner.add(new Boss(x, unten - 70));
            case 'P' -> plattformen.add(new Plattform(x, y));
            case 'Z' -> zieltor = new Zieltor(x, unten - 120);
            case 'S' -> {
                startX = x;
                startY = unten - 40;
            }
            default -> { }
        }
    }

    /** Links und rechts vom Level ist eine Wand, oben und unten ist es offen. */
    public boolean istBlock(int spalte, int zeile) {
        if (spalte < 0 || spalte >= felder[0].length) {
            return true;
        }
        if (zeile < 0 || zeile >= felder.length) {
            return false;
        }
        char zeichen = felder[zeile][spalte];
        return zeichen == '#' || zeichen == 'B' || zeichen == 'b';
    }

    /** Leert einen Bonusblock. Gibt true zurück, wenn dort noch einer voll war. */
    public boolean leereBonusblock(int spalte, int zeile) {
        if (!istBlock(spalte, zeile) || felder[zeile][spalte] != 'B') {
            return false;
        }
        felder[zeile][spalte] = 'b';
        return true;
    }

    /** Zeichnet nur die Blöcke, die gerade im Bild sind. */
    public void zeichne(GraphicsContext g, double kameraX) {
        int von = (int) (kameraX / BLOCK);
        int bis = Math.min(felder[0].length - 1, von + Main.BREITE / BLOCK + 1);
        for (int zeile = 0; zeile < felder.length; zeile++) {
            for (int spalte = von; spalte <= bis; spalte++) {
                char zeichen = felder[zeile][spalte];
                if (zeichen == '#') {
                    boolean mitGras = !istBlock(spalte, zeile - 1);
                    Grafik.zeichneBlock(g, spalte * BLOCK, zeile * BLOCK, mitGras);
                } else if (zeichen == 'B' || zeichen == 'b') {
                    Grafik.zeichneBonusblock(g, spalte * BLOCK, zeile * BLOCK, zeichen == 'B');
                }
            }
        }
    }

    public Spieler erstelleSpieler(int figur) {
        return new Spieler(startX, startY, figur);
    }

    public int breite() {
        return felder[0].length * BLOCK;
    }

    public int hoehe() {
        return felder.length * BLOCK;
    }

    public List<Muenze> getMuenzen() {
        return muenzen;
    }

    public List<Gegner> getGegner() {
        return gegner;
    }

    public List<Plattform> getPlattformen() {
        return plattformen;
    }

    public Zieltor getZieltor() {
        return zieltor;
    }
}
