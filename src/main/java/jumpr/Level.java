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
    public static final String[] NAMEN = {
            "1-1", "1-2", "1-3", "1-4",
            "2-1", "2-2", "2-3", "2-4",
            "3-1", "3-2", "3-3", "3-4"};

    public static final int LEVEL_PRO_WELT = 4;

    /** Seitenlänge eines Blocks in Pixel. */
    public static final int BLOCK = 45;

    private final char[][] felder;
    private final List<Muenze> muenzen = new ArrayList<>();
    private final List<Gegner> gegner = new ArrayList<>();
    private final List<Plattform> plattformen = new ArrayList<>();
    private final List<Stacheln> stacheln = new ArrayList<>();
    private final List<Trampolin> trampoline = new ArrayList<>();
    private final List<Kiste> kisten = new ArrayList<>();
    private final String name;
    private final Landschaft landschaft;
    private Zieltor zieltor;
    private double startX;
    private double startY;

    public Level(String name) {
        List<String> zeilen = lade("/level/" + name + ".txt");
        felder = new char[zeilen.size()][];
        this.name = name;
        landschaft = Landschaft.fuer(name);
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
            case 'G' -> gegner.add(new Golem(x, unten));
            case 'K' -> gegner.add(new Zyklop(x, unten));
            case 'A' -> gegner.add(new Flugauge(x, y));
            case 'D' -> gegner.add(new Hoellenhund(x, unten));
            case 'N' -> gegner.add(new Sohn(x, unten));
            case 'X' -> gegner.add(new Boss(x, unten));
            case 'M' -> gegner.add(new Parasit(x, unten));
            case 'E' -> gegner.add(new Spinne(x, unten));
            case 'C' -> gegner.add(new Schlange(x, y));
            case 'Q' -> gegner.add(new SchwarzerEngel(x, y));
            case 'V' -> gegner.add(new Walkuere(x, unten));
            case 'R' -> gegner.add(new Riesenwurm(x, unten));
            case 'L' -> gegner.add(new Wolfsmann(x, unten));
            case 'U' -> gegner.add(new Weltenboss(x, unten));
            case 'J' -> gegner.add(new Ritter(x, unten));
            case 'Y' -> gegner.add(new Drache(x));
            case '6' -> gegner.add(new Satan(x, unten));
            case 'P' -> plattformen.add(new Plattform(x, y, 4 * BLOCK, 0, landschaft));
            case 'H' -> plattformen.add(new Plattform(x, y, 0, 4 * BLOCK, landschaft));
            case 'F' -> plattformen.add(new Fallplattform(x, y, landschaft));
            case '^' -> stacheln.add(new Stacheln(x, unten, landschaft));
            case 'T' -> trampoline.add(new Trampolin(x, unten, landschaft));
            case '1' -> kisten.add(new Kiste(x, Waffe.BAZOOKA));
            case '2' -> kisten.add(new Kiste(x, Waffe.SCHWERTER));
            case '3' -> kisten.add(new Kiste(x, Waffe.GOETTERSCHWERT));
            case '4' -> kisten.add(new Kiste(x, Waffe.REVOLVER));
            case '5' -> kisten.add(new Kiste(x, Waffe.SAMURAISCHWERT));
            case 'Z' -> zieltor = new Zieltor(x, unten - 120);
            case 'S' -> {
                startX = x;
                startY = unten;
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
        return zeichen == '#' || zeichen == 'B' || zeichen == 'b' || zeichen == 'W';
    }

    /** Leert einen Bonusblock. Gibt true zurück, wenn dort noch einer voll war. */
    public boolean leereBonusblock(int spalte, int zeile) {
        if (!istBlock(spalte, zeile) || felder[zeile][spalte] != 'B') {
            return false;
        }
        felder[zeile][spalte] = 'b';
        return true;
    }

    /** Zerstört einen Ziegel. Gibt true zurück, wenn dort einer war. */
    public boolean zerstoereZiegel(int spalte, int zeile) {
        if (!istBlock(spalte, zeile) || felder[zeile][spalte] != 'W') {
            return false;
        }
        felder[zeile][spalte] = '.';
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
                    Grafik.zeichneBlock(g, spalte * BLOCK, zeile * BLOCK, mitGras, landschaft);
                } else if (zeichen == 'B' || zeichen == 'b') {
                    Grafik.zeichneBonusblock(g, spalte * BLOCK, zeile * BLOCK, zeichen == 'B');
                } else if (zeichen == 'W') {
                    Grafik.zeichneZiegel(g, spalte * BLOCK, zeile * BLOCK, landschaft);
                }
            }
        }
    }

    public Spieler erstelleSpieler(int figur) {
        return new Spieler(startX, startY - Spieler.KLEIN, figur);
    }

    public void setzeAnStart(Spieler spieler) {
        spieler.setzeAuf(startX, startY);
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

    /** Der Boss, oder null wenn es keinen gibt oder er besiegt ist. */
    public Boss getBoss() {
        for (Gegner g : gegner) {
            if (g instanceof Boss boss) {
                return boss;
            }
        }
        return null;
    }

    public List<Plattform> getPlattformen() {
        return plattformen;
    }

    public List<Stacheln> getStacheln() {
        return stacheln;
    }

    public List<Trampolin> getTrampoline() {
        return trampoline;
    }

    /** Die Kisten, die im Kampf gegen den Boss herunterfallen. */
    public List<Kiste> getKisten() {
        return kisten;
    }

    /** Am Ende jeder Welt geht es in einer Arena weiter, zum Beispiel nach 1-4 in 1-arena. Sonst null. */
    public String getArena() {
        return name.endsWith("-4") ? name.charAt(0) + "-arena" : null;
    }

    /** Gundi ist in 2-3 von Anfang an dabei. In 2-2 zähmt man ihn erst nach dem Riesenwurm. */
    public boolean istMitGundi() {
        return name.equals("2-3");
    }

    public String getName() {
        return name;
    }

    public Landschaft getLandschaft() {
        return landschaft;
    }

    /** In 1-4 und in den Arenen gibt es kein Tor, dort ist es null. */
    public Zieltor getZieltor() {
        return zieltor;
    }
}
