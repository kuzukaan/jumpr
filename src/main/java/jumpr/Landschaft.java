package jumpr;

import javafx.scene.paint.Color;

/** Die Farben jeder Umgebung. Jedes Level spielt in einer anderen. */
public enum Landschaft {

    // Himmel oben und unten, Sonne, Wolken, hinten, vorne, Erde, dunkle Erde, Gras, helles Gras
    WIESE(1, "#5aa9e6", "#fdeccb", "#fff6d6", "#ffffff", "#a9d6b8", "#74bb8c",
            "#a8683f", "#8f5433", "#4f9d4a", "#83cf62"),
    WUESTE(1, "#ef8f45", "#ffe6b0", "#fff3cf", "#ffdcae", "#e3b06a", "#cf9350",
            "#cf9a55", "#b27f3e", "#e3b866", "#f7da92"),
    SCHNEE(1, "#22386a", "#b4d8f0", "#f1f6ff", "#dfe9f7", "#8fb0d3", "#5f86b3",
            "#6f86a3", "#57708e", "#c6dcef", "#ffffff"),
    HOELLE(1, "#1a1030", "#8c2f39", "#e2574c", "#3a2348", "#40233f", "#2a1730",
            "#4a3a4f", "#392b3f", "#7a2f3a", "#b5483f"),
    ARENA(1, "#170705", "#7d210d", "#000000", "#000000", "#2b1310", "#3b1a14",
            "#2e2422", "#ff7a1f", "#4d3d39", "#7a625b"),

    // Welt 2: die Sandwüste von Mittag bis Mitternacht
    SAND(2, "#3f9fd0", "#ffe9b8", "#fff6d0", "#fff1d6", "#e9bd78", "#d99f52",
            "#d8a45c", "#b8823f", "#f0c983", "#ffe7ae"),
    ABENDWUESTE(2, "#5b2f6b", "#ffab62", "#ffd97a", "#d9788a", "#b5677a", "#8f4a4a",
            "#c08348", "#9a6231", "#e3a862", "#ffd08c"),
    SANDSTURM(2, "#a8682f", "#ecc584", "#ffe9b0", "#d9a765", "#c58d4b", "#a87236",
            "#b98345", "#94632f", "#d9a55e", "#f2cc88"),
    STERNENWUESTE(2, "#0d1640", "#c4705a", "#f4f1de", "#3a3566", "#4a3a66", "#33284d",
            "#8a6a5a", "#6b4f47", "#b08a68", "#dcb88a"),
    PYRAMIDE(2, "#160f3a", "#e0793f", "#7dffd6", "#3a2a5a", "#c98f4a", "#a87236",
            "#a5763f", "#7d562c", "#d8a552", "#ffd98a"),

    // Welt 3: der Weltenbaum verfault von Level zu Level
    WELTENBAUM(3, "#2b6f86", "#ffc36b", "#ffe7a3", "#d9b98f", "#6f8a58", "#3f6b3f",
            "#5f4630", "#473322", "#4d8a3c", "#86c254"),
    WELKER_BAUM(3, "#3a4256", "#d98a4a", "#e0a45c", "#8a7568", "#6a6a48", "#4a4a30",
            "#54402f", "#3d2d21", "#7d7a35", "#a89a48"),
    FAULER_BAUM(3, "#1d1b2e", "#8a4a3f", "#a8503f", "#4a3a48", "#3d3038", "#2b2229",
            "#40303a", "#2c2029", "#5a4a40", "#7a6350"),
    TOTER_BAUM(3, "#07060d", "#4a1018", "#7d1420", "#1f1320", "#1f141c", "#150d14",
            "#2a1f29", "#1a121a", "#3d2630", "#612b36"),
    AUGE(3, "#1a0508", "#c23a1c", "#ffd23d", "#5a1a1a", "#3a0f12", "#24080c",
            "#33191d", "#1f0d11", "#6b1d1d", "#b3341f");

    /** Jede Welt hat eigene Blöcke und Fallen. */
    public final int welt;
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

    Landschaft(int welt, String... farben) {
        this.welt = welt;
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
            case "1-arena" -> ARENA;
            case "2-1" -> SAND;
            case "2-2" -> ABENDWUESTE;
            case "2-3" -> SANDSTURM;
            case "2-4" -> STERNENWUESTE;
            case "2-arena" -> PYRAMIDE;
            case "3-1" -> WELTENBAUM;
            case "3-2" -> WELKER_BAUM;
            case "3-3" -> FAULER_BAUM;
            case "3-4" -> TOTER_BAUM;
            case "3-arena" -> AUGE;
            default -> WIESE;
        };
    }
}
