package jumpr;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Lädt ein Level aus einer Textdatei. '#' ist ein Block, 'S' der Start. */
public class Level {

    /** Seitenlänge eines Blocks in Pixel. */
    public static final int BLOCK = 45;

    private final List<String> zeilen;

    public Level(String name) {
        String datei = "/level/" + name + ".txt";
        try (InputStream in = Level.class.getResourceAsStream(datei)) {
            if (in == null) {
                throw new IllegalArgumentException("Level nicht gefunden: " + datei);
            }
            zeilen = new String(in.readAllBytes(), StandardCharsets.UTF_8).lines().toList();
        } catch (IOException e) {
            throw new RuntimeException("Level nicht lesbar: " + datei, e);
        }
    }

    /** Links und rechts vom Level ist eine Wand, oben und unten ist es offen. */
    public boolean istBlock(int spalte, int zeile) {
        if (spalte < 0 || spalte >= spalten()) {
            return true;
        }
        if (zeile < 0 || zeile >= zeilen.size()) {
            return false;
        }
        return zeichen(spalte, zeile) == '#';
    }

    public Spieler erstelleSpieler() {
        for (int zeile = 0; zeile < zeilen.size(); zeile++) {
            int spalte = zeilen.get(zeile).indexOf('S');
            if (spalte >= 0) {
                return new Spieler(spalte * BLOCK, zeile * BLOCK);
            }
        }
        throw new IllegalStateException("Im Level fehlt der Start 'S'");
    }

    public void zeichne(GraphicsContext g) {
        for (int zeile = 0; zeile < zeilen.size(); zeile++) {
            for (int spalte = 0; spalte < spalten(); spalte++) {
                if (istBlock(spalte, zeile)) {
                    g.setFill(Color.SADDLEBROWN);
                    g.fillRect(spalte * BLOCK, zeile * BLOCK, BLOCK, BLOCK);
                    g.setStroke(Color.BLACK);
                    g.strokeRect(spalte * BLOCK, zeile * BLOCK, BLOCK, BLOCK);
                }
            }
        }
    }

    public int breite() {
        return spalten() * BLOCK;
    }

    public int hoehe() {
        return zeilen.size() * BLOCK;
    }

    private int spalten() {
        return zeilen.get(0).length();
    }

    private char zeichen(int spalte, int zeile) {
        return zeilen.get(zeile).charAt(spalte);
    }
}
