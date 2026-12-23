package jumpr;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Speichert Spielstände und Optionen in einer Textdatei im Benutzerordner. */
public class Speicher {

    public static final int SLOTS = 3;
    private static final Path DATEI = Path.of(System.getProperty("user.home"), ".jumpr", "jumpr.properties");

    public final Spielstand[] staende = new Spielstand[SLOTS];
    public final Einstellungen einstellungen = new Einstellungen();
    /** Der zuletzt gespielte Slot, -1 wenn es noch keinen gibt. */
    public int slot = -1;

    public void lade() {
        Properties daten = new Properties();
        if (Files.exists(DATEI)) {
            try (Reader reader = Files.newBufferedReader(DATEI)) {
                daten.load(reader);
            } catch (IOException e) {
                System.err.println("Laden fehlgeschlagen: " + e.getMessage());
            }
        }

        einstellungen.musik = zahl(daten, "musik", einstellungen.musik);
        einstellungen.effekte = zahl(daten, "effekte", einstellungen.effekte);
        einstellungen.vollbild = Boolean.parseBoolean(daten.getProperty("vollbild"));
        einstellungen.sprache = daten.getProperty("sprache", einstellungen.sprache);

        for (int i = 0; i < SLOTS; i++) {
            staende[i] = ladeStand(daten, "slot" + i + ".");
        }
        slot = zahl(daten, "slot", -1);
    }

    private Spielstand ladeStand(Properties daten, String slot) {
        String name = daten.getProperty(slot + "name");
        if (name == null) {
            return null;
        }
        Spielstand stand = new Spielstand(name, zahl(daten, slot + "figur", 0));
        stand.leben = zahl(daten, slot + "leben", Spielstand.START_LEBEN);
        stand.highscore = zahl(daten, slot + "highscore", 0);
        stand.gross = zahl(daten, slot + "gross", 0) == 1;
        // Alte Spielstände haben noch keine Waffe
        int waffe = zahl(daten, slot + "waffe", 0);
        stand.waffe = Waffe.values()[waffe < 0 || waffe >= Waffe.values().length ? 0 : waffe];
        for (int nr = 0; nr < Level.NAMEN.length; nr++) {
            stand.punkte[nr] = zahl(daten, slot + "punkte" + nr, 0);
            stand.muenzen[nr] = zahl(daten, slot + "muenzen" + nr, 0);
            stand.sterne[nr] = zahl(daten, slot + "sterne" + nr, 0);
            stand.bestzeit[nr] = zahl(daten, slot + "bestzeit" + nr, 0);
        }
        return stand;
    }

    public void speichere() {
        Properties daten = new Properties();
        daten.setProperty("musik", "" + einstellungen.musik);
        daten.setProperty("effekte", "" + einstellungen.effekte);
        daten.setProperty("vollbild", "" + einstellungen.vollbild);
        daten.setProperty("sprache", einstellungen.sprache);
        daten.setProperty("slot", "" + slot);
        for (int i = 0; i < SLOTS; i++) {
            if (staende[i] != null) {
                speichereStand(daten, "slot" + i + ".", staende[i]);
            }
        }

        try {
            Files.createDirectories(DATEI.getParent());
            try (Writer writer = Files.newBufferedWriter(DATEI)) {
                daten.store(writer, "Jumpr");
            }
        } catch (IOException e) {
            System.err.println("Speichern fehlgeschlagen: " + e.getMessage());
        }
    }

    private void speichereStand(Properties daten, String slot, Spielstand stand) {
        daten.setProperty(slot + "name", stand.name);
        daten.setProperty(slot + "figur", "" + stand.figur);
        daten.setProperty(slot + "leben", "" + stand.leben);
        daten.setProperty(slot + "highscore", "" + stand.highscore);
        daten.setProperty(slot + "gross", stand.gross ? "1" : "0");
        daten.setProperty(slot + "waffe", "" + stand.waffe.ordinal());
        for (int nr = 0; nr < Level.NAMEN.length; nr++) {
            daten.setProperty(slot + "punkte" + nr, "" + stand.punkte[nr]);
            daten.setProperty(slot + "muenzen" + nr, "" + stand.muenzen[nr]);
            daten.setProperty(slot + "sterne" + nr, "" + stand.sterne[nr]);
            daten.setProperty(slot + "bestzeit" + nr, "" + stand.bestzeit[nr]);
        }
    }

    /** Liest eine Zahl. Fehlt sie oder ist sie kaputt, gilt der Standardwert. */
    private int zahl(Properties daten, String schluessel, int standard) {
        try {
            return Integer.parseInt(daten.getProperty(schluessel, "" + standard));
        } catch (NumberFormatException e) {
            return standard;
        }
    }
}
