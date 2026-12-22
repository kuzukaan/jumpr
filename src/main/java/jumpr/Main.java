package jumpr;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;
import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/** Startet das Programm und wechselt zwischen den Screens. */
public class Main extends Application {

    public static final int BREITE = 960;
    public static final int HOEHE = 540;

    private final Speicher speicher = new Speicher();
    private final Ton ton = new Ton(speicher.einstellungen);
    private final StackPane rahmen = new StackPane();
    private final Set<KeyCode> gehalten = new HashSet<>();
    private Stage fenster;
    private Scene scene;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage fenster) {
        this.fenster = fenster;
        speicher.lade();

        rahmen.setStyle("-fx-background-color: black;");
        scene = new Scene(rahmen, BREITE, HOEHE);
        scene.getStylesheets().add(Main.class.getResource("/stil.css").toString());

        ignoriereGehalteneTasten();

        fenster.setTitle("Jumpr");
        fenster.setScene(scene);
        // Esc ist bei uns die Pause und soll das Vollbild nicht beenden
        fenster.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
        fenster.setFullScreenExitHint("");
        wendeEinstellungenAn();
        zeigeStartbildschirm();
        fenster.show();
    }

    /** Hält man Enter oder Esc länger, soll das trotzdem nur einmal zählen. */
    private void ignoriereGehalteneTasten() {
        scene.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            boolean einmal = e.getCode() == KeyCode.ENTER || e.getCode() == KeyCode.ESCAPE;
            if (einmal && !gehalten.add(e.getCode())) {
                e.consume();
            }
        });
        scene.addEventFilter(KeyEvent.KEY_RELEASED, e -> gehalten.remove(e.getCode()));
    }

    /** Zeigt einen Screen und vergrößert ihn passend zum Fenster. */
    public void zeige(StackPane screen, Consumer<KeyCode> taste) {
        screen.setMinSize(BREITE, HOEHE);
        screen.setMaxSize(BREITE, HOEHE);
        Group gruppe = new Group(screen);
        gruppe.scaleXProperty().bind(Bindings.min(
                scene.widthProperty().divide(BREITE), scene.heightProperty().divide(HOEHE)));
        gruppe.scaleYProperty().bind(gruppe.scaleXProperty());
        rahmen.getChildren().setAll(gruppe);
        scene.setOnKeyPressed(e -> taste.accept(e.getCode()));
        scene.setOnKeyReleased(null);
    }

    public void beiTasteLosgelassen(Consumer<KeyCode> taste) {
        scene.setOnKeyReleased(e -> taste.accept(e.getCode()));
    }

    public void wendeEinstellungenAn() {
        Texte.setzeSprache(speicher.einstellungen.sprache);
        fenster.setFullScreen(speicher.einstellungen.vollbild);
    }

    public void zeigeStartbildschirm() {
        ton.spieleMusik("musik_menue");
        new Startbildschirm(this).zeige();
    }

    public void zeigeNeuesSpiel() {
        new NeuesSpielScreen(this).zeige();
    }

    public void zeigeWeltkarte() {
        ton.spieleMusik("musik_karte");
        new Weltkarte(this).zeige();
    }

    public void starteLevel(int nr) {
        ton.spieleMusik(nr == Level.NAMEN.length - 1 ? "musik_boss" : "musik_level");
        new LevelScreen(this, nr).zeige();
    }

    public void zeigeErgebnis(int nr, Spiel spiel) {
        new ErgebnisScreen(this, nr, spiel).zeige();
    }

    public void zeigeGameOver(int nr) {
        new GameOverScreen(this, nr).zeige();
    }

    /** "zurueck" sagt, welcher Screen danach wieder kommt. */
    public void zeigeHighscores(Runnable zurueck) {
        new HighscoreScreen(this, zurueck).zeige();
    }

    public void zeigeOptionen(Runnable zurueck) {
        new OptionenScreen(this, zurueck).zeige();
    }

    public void beenden() {
        speicher.speichere();
        fenster.close();
    }

    public Speicher getSpeicher() {
        return speicher;
    }

    /** Der Spielstand, der gerade gespielt wird. */
    public Spielstand getStand() {
        return speicher.staende[speicher.slot];
    }

    public Ton getTon() {
        return ton;
    }
}
