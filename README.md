# Jumpr

Ein 2D-Jump'n'Run in Java mit JavaFX.
Team TrojanHorses: Emanuel, Shervin, Daud und Kaan

## Starten

Voraussetzung ist Java 21 oder neuer.

- **IntelliJ:** Ordner öffnen, warten bis Maven fertig geladen hat, dann `Main` starten.
- **Terminal (mit installiertem Maven):** `mvn javafx:run`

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
