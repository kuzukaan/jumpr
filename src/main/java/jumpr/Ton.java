package jumpr;

import java.util.HashMap;
import java.util.Map;
import javafx.scene.media.AudioClip;

/** Spielt Musik und Soundeffekte ab. */
public class Ton {

    private final Einstellungen einstellungen;
    private final Map<String, AudioClip> clips = new HashMap<>();
    private String musikName = "";
    private AudioClip musik;

    public Ton(Einstellungen einstellungen) {
        this.einstellungen = einstellungen;
    }

    public void spiele(String name) {
        AudioClip clip = lade(name);
        if (clip != null) {
            clip.play(einstellungen.effekte / 100.0);
        }
    }

    /** Startet die Musik in Endlosschleife. Läuft sie schon, passiert nichts. */
    public void spieleMusik(String name) {
        if (name.equals(musikName)) {
            return;
        }
        musikName = name;
        starteMusik();
    }

    /** Startet die Musik neu, zum Beispiel mit einer neuen Lautstärke. */
    public void starteMusik() {
        if (musik != null) {
            musik.stop();
        }
        musik = lade(musikName);
        if (musik != null && einstellungen.musik > 0) {
            musik.setCycleCount(AudioClip.INDEFINITE);
            musik.play(einstellungen.musik / 100.0);
        }
    }

    /** Lädt jede Datei nur einmal. Ohne Soundkarte läuft das Spiel stumm weiter. */
    private AudioClip lade(String name) {
        if (!clips.containsKey(name)) {
            AudioClip clip = null;
            try {
                clip = new AudioClip(Ton.class.getResource("/sounds/" + name + ".wav").toString());
            } catch (RuntimeException | LinkageError e) {
                System.err.println("Kein Ton: " + e.getMessage());
            }
            clips.put(name, clip);
        }
        return clips.get(name);
    }
}
