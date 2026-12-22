package jumpr;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

/** Holt alle Texte aus der Sprachdatei (texte_de oder texte_en). */
public class Texte {

    private static Properties texte = new Properties();

    public static void setzeSprache(String sprache) {
        Properties neu = new Properties();
        String datei = "/texte_" + sprache + ".properties";
        try (Reader reader = new InputStreamReader(
                Texte.class.getResourceAsStream(datei), StandardCharsets.UTF_8)) {
            neu.load(reader);
        } catch (IOException e) {
            throw new RuntimeException("Sprachdatei nicht lesbar: " + datei, e);
        }
        texte = neu;
    }

    public static String hole(String schluessel) {
        return texte.getProperty(schluessel, schluessel);
    }
}
