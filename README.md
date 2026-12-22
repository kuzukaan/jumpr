# Jumpr

Ein 2D-Jump'n'Run in Java mit JavaFX.
Team TrojanHorses: Emanuel, Shervin, Daud und Kaan

## Starten

Voraussetzung ist ein JDK 21 oder neuer. Maven muss man nicht installieren.

**Visual Studio Code**

1. Die Erweiterung „Extension Pack for Java“ (Microsoft) installieren.
2. Den Projektordner öffnen und warten, bis das Projekt fertig geladen ist.
3. `src/main/java/jumpr/Main.java` öffnen und über `main` auf „Run“ klicken.

**Terminal**

- Windows: `.\mvnw.cmd javafx:run`
- Mac und Linux: `./mvnw javafx:run`

## Steuerung

| Aktion | Taste |
|---|---|
| Laufen | ← → oder A D |
| Springen | Leertaste oder W |
| Rennen | Shift |
| Zurück zum Menü | Esc |

## Klassen

| Klasse | Aufgabe |
|---|---|
| `Main` | Startet das Programm und wechselt die Screens |
| `Startbildschirm` | S1: Logo und Hauptmenü |
| `LevelScreen` | S4: Spielschleife, Kamera, Zeichnen |
| `Level` | Lädt das Level aus der Textdatei |
| `Spieler` | Bewegung, Schwerkraft, Kollision |
| `Steuerung` | Merkt sich die gedrückten Tasten |

## Level bauen

Die Level liegen als Textdateien in `src/main/resources/level`.
Jedes Zeichen ist ein Feld, alle 12 Zeilen müssen gleich lang sein.

| Zeichen | Bedeutung |
|---|---|
| `#` | Block |
| `S` | Start der Spielfigur |
| `.` | Luft |
