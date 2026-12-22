package jumpr;

/** Das Aussehen der Menüs: Farben, Schriftgrößen und Ränder an einer Stelle. */
public class Stil {

    private static final String DUNKEL = "#2b2440";
    private static final String ROT = "#e8405a";

    /** Gilt für das ganze Fenster. */
    public static final String FENSTER = "-fx-background-color: black; -fx-font-family: 'SansSerif';"
            + "-fx-accent: " + ROT + "; -fx-focus-color: " + ROT + ";";

    // Texte
    public static final String LOGO = schrift(90, "white") + "-fx-font-weight: bold;"
            + "-fx-effect: dropshadow(gaussian, " + DUNKEL + ", 6, 0.8, 0, 5);";
    public static final String TITEL = schrift(34, DUNKEL) + "-fx-font-weight: bold;";
    public static final String TITEL_HELL = schrift(34, "white") + "-fx-font-weight: bold;"
            + "-fx-effect: dropshadow(gaussian, " + DUNKEL + ", 4, 0.8, 0, 2);";
    public static final String UEBERSCHRIFT = schrift(18, DUNKEL) + "-fx-font-weight: bold;";
    public static final String NORMAL = schrift(17, DUNKEL);
    public static final String HINWEIS = schrift(14, DUNKEL);
    public static final String WARNUNG = schrift(14, "#c9304a") + "-fx-font-weight: bold;";
    public static final String STERNE = schrift(40, "#d9922b");
    public static final String MARKE = schrift(16, DUNKEL) + "-fx-font-weight: bold;"
            + kasten("white", 10) + "-fx-padding: 4px 12px;";
    public static final String TASTE = schrift(14, DUNKEL) + "-fx-font-weight: bold;"
            + kasten("#e6e3ee", 10) + "-fx-padding: 4px 12px;";

    /** Schriftgröße für Eingabefelder und Auswahlknöpfe. */
    public static final String EINGABE = "-fx-font-size: 17px;";

    // Flächen und Knöpfe
    public static final String KARTE = kasten("rgba(255, 255, 255, 0.94)", 20) + "-fx-padding: 20px 28px;";
    public static final String MENUEPUNKT = menuepunkt("white", DUNKEL);
    public static final String MENUEPUNKT_AUSGEWAEHLT = menuepunkt(ROT, "white");
    public static final String KNOPF = knopf(ROT);
    public static final String KNOPF_FOKUS = knopf(DUNKEL);

    private static String schrift(int groesse, String farbe) {
        return "-fx-font-size: " + groesse + "px; -fx-text-fill: " + farbe + ";";
    }

    private static String kasten(String farbe, int rundung) {
        return "-fx-background-color: " + farbe + "; -fx-background-radius: " + rundung + "px;";
    }

    private static String menuepunkt(String hintergrund, String text) {
        return schrift(19, text) + kasten(hintergrund, 12)
                + "-fx-border-color: " + DUNKEL + "; -fx-border-radius: 12px; -fx-border-width: 2px;"
                + "-fx-pref-width: 280px; -fx-alignment: center; -fx-padding: 7px; -fx-cursor: hand;";
    }

    private static String knopf(String hintergrund) {
        return schrift(16, "white") + "-fx-font-weight: bold;" + kasten(hintergrund, 12)
                + "-fx-padding: 8px 16px; -fx-cursor: hand;";
    }
}
