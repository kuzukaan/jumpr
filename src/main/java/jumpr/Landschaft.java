package jumpr;

import javafx.scene.paint.Color;

/** Die Farben jeder Umgebung. Jedes Level spielt in einer anderen. */
public enum Landschaft {

    // Himmel oben und unten, Sonne, Wolken, hinten, vorne, Erde, dunkle Erde, Gras, helles Gras
    WIESE("#5aa9e6", "#fdeccb", "#fff6d6", "#ffffff", "#a9d6b8", "#74bb8c",
            "#a8683f", "#8f5433", "#4f9d4a", "#83cf62"),
    WUESTE("#ef8f45", "#ffe6b0", "#fff3cf", "#ffdcae", "#e3b06a", "#cf9350",
            "#cf9a55", "#b27f3e", "#e3b866", "#f7da92"),
    SCHNEE("#22386a", "#b4d8f0", "#f1f6ff", "#dfe9f7", "#8fb0d3", "#5f86b3",
            "#6f86a3", "#57708e", "#c6dcef", "#ffffff"),
    HOELLE("#1a1030", "#8c2f39", "#e2574c", "#3a2348", "#40233f", "#2a1730",
            "#4a3a4f", "#392b3f", "#7a2f3a", "#b5483f"),
    ARENA("#170705", "#7d210d", "#000000", "#000000", "#2b1310", "#3b1a14",
            "#2e2422", "#ff7a1f", "#4d3d39", "#7a625b");

    public final Color himmelOben;
    public final Color himmelUnten;
    public final Color sonne;
    public final Color wolken;
    public final Color hinten;
    public final Color vorne;
    public final Color erde;
    public final Color erdeDunkel;
    public final Color gras;
    public final Color grasHell;

    Landschaft(String... farben) {
        himmelOben = Color.web(farben[0]);
        himmelUnten = Color.web(farben[1]);
        sonne = Color.web(farben[2]);
        wolken = Color.web(farben[3], 0.85);
        hinten = Color.web(farben[4]);
        vorne = Color.web(farben[5]);
        erde = Color.web(farben[6]);
        erdeDunkel = Color.web(farben[7]);
        gras = Color.web(farben[8]);
        grasHell = Color.web(farben[9]);
    }

    /** Welche Landschaft gehört zu welchem Level? */
    public static Landschaft fuer(String level) {
        return switch (level) {
            case "1-2" -> WUESTE;
            case "1-3" -> SCHNEE;
            case "1-4" -> HOELLE;
            case Level.ARENA -> ARENA;
            default -> WIESE;
        };
    }
}
