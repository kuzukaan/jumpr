package jumpr;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.stage.Stage;

/** Startet das Programm und wechselt zwischen den Screens. */
public class Main extends Application {

    public static final int BREITE = 960;
    public static final int HOEHE = 540;

    private Stage fenster;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage fenster) {
        this.fenster = fenster;
        fenster.setTitle("Jumpr");
        fenster.setResizable(false);
        zeigeStartbildschirm();
        fenster.show();
    }

    public void zeigeStartbildschirm() {
        fenster.setScene(new Startbildschirm(this).erstelleScene());
    }

    public void starteLevel(String name) {
        Scene scene = new LevelScreen(this, new Level(name)).erstelleScene();
        fenster.setScene(scene);
    }

    public void beenden() {
        // Ab Schritt 3 werden hier vorher die Spielstände gespeichert.
        Platform.exit();
    }
}
