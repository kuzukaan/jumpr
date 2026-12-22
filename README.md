# Jumpr

Ein 2D-Jump'n'Run in Java mit JavaFX.
Team TrojanHorses: Emanuel, Shervin, Daud und Kaan

| Menü | Weltkarte | Level |
|---|---|---|
| ![Menü](bilder/menue.png) | ![Weltkarte](bilder/weltkarte.png) | ![Level](bilder/level.png) |

## Funktionen

- Eine Welt mit vier Leveln, jedes mit eigener Landschaft und Musik
- Golems, Zyklopen, fliegende Augen und Höllenhunde
- Kurze Szenen mit Paimon, dem Sohn vom Schlächter, und dem Engel Inarius
- Energydrink macht groß, der Stern gibt 15 Sekunden Superkraft
- Stacheln, Trampoline, Ziegel, bewegte und morsche Plattformen
- Endkampf gegen den Schlächter in seiner Arena, mit Bazooka oder Schwertern aus der Kiste
- Fünf Spielfiguren, drei Spielstände und Highscores
- Sterne und Bestzeit für jedes Level
- Pausemenü, Musik, Soundeffekte und Vollbild
- Deutsch und Englisch

## Starten

Voraussetzung ist ein JDK 21 oder neuer. Maven muss man nicht installieren.

**Visual Studio Code**

1. Die Erweiterung „Extension Pack for Java“ (Microsoft) installieren.
2. Den Projektordner öffnen und warten, bis das Projekt fertig geladen ist.
3. `src/main/java/jumpr/Main.java` öffnen und über `main` auf „Run“ klicken.

**Terminal**

- Windows: `.\mvnw.cmd javafx:run`
- Mac und Linux: `./mvnw javafx:run`

**JAR-Datei bauen**

- Windows: `.\mvnw.cmd package -Pjar`
- Mac und Linux: `./mvnw package -Pjar`

Danach liegt das fertige Spiel in `target/jumpr.jar`. Es startet mit `java -jar target/jumpr.jar`
auf Windows, Linux und Macs ab M1. Auch dafür braucht man Java 21.

## Ziel des Spiels

Erreiche in jedem Level das Zieltor. Spring auf Gegner und sammle Münzen.
Drei Sterne gibt es für: Ziel erreicht, mindestens 150 Sekunden übrig, alle Münzen.

- **Bonusblock:** Wer klein ist, bekommt einen Energydrink und wird groß. Wer groß ist, bekommt einen Stern.
- **Groß:** hält einen Treffer aus und zerstört Ziegel mit dem Kopf.
- **Stern:** 15 Sekunden unverwundbar. Mit E schießt man blaue Energiewellen auf das nächste Monster, Gegner nehmen auch bei Berührung Schaden.
- **1-4:** Zuerst kommt Paimon, der Sohn vom Schlächter (6 Leben). Danach teleportiert der Schlächter die Figur mit Feuer in seine Arena.
- **Schlächter:** hat 20 Leben. Bei der Hälfte fallen zwei Kisten herunter, man darf eine nehmen. Nach dem Sieg erscheint Inarius mit ruhiger Musik und das Tor geht auf.

| Angriff | Schaden |
|---|---|
| Draufspringen | 1 |
| Schwerter | 2 |
| Energiewelle (mit Stern) | 2, beim Schlächter und seinem Sohn 1 |
| Bazooka | besiegt den Boss sofort |

## Steuerung

| Aktion | Taste |
|---|---|
| Laufen | ← → oder A D |
| Springen | Leertaste oder W |
| Rennen | Shift |
| Angreifen (mit Waffe oder Superkraft) | E |
| Pause | Esc |
| Menü | ↑ ↓ und Enter, oder Maus |

## Klassen

**Programm**

| Klasse | Aufgabe |
|---|---|
| `Main` | Startet das Programm und wechselt die Screens |
| `Start` | Startklasse für die JAR-Datei |
| `Steuerung` | Merkt sich die gedrückten Tasten |
| `Speicher` | Speichert Spielstände und Optionen in einer Datei |
| `Spielstand`, `Einstellungen` | Die Daten, die gespeichert werden |
| `Ton` | Musik und Soundeffekte |
| `Texte` | Texte auf Deutsch und Englisch |
| `Grafik` | Zeichnet Blöcke, Gegenstände und Anzeigen aus einfachen Formen |
| `Hintergrund`, `Landschaft` | Zeichnen Wiese, Wüste, Schnee, Hölle und Arena, `Landschaft` hat die Farben |
| `FigurenGrafik`, `MonsterGrafik` | Zeichnen die Spielfiguren und die Monster |
| `Stil` | Farben und Schriften der Menüs |

**Spiel**

| Klasse | Aufgabe |
|---|---|
| `Spiel` | Die Regeln: Münzen, Gegner, Ziel, Zeit, Punkte |
| `Level` | Lädt das Level aus der Textdatei |
| `Objekt` | Oberklasse: Position, Größe, Berührung |
| `Figur` | Objekt mit Schwerkraft und Kollision |
| `Spieler` | Die Spielfigur |
| `Gegner` | Oberklasse für `Golem`, `Zyklop`, `Flieger` und `Boss` |
| `Flieger` | Oberklasse für `Flugauge` und `Hoellenhund` |
| `Boss`, `Sohn` | Der Schlächter und sein Sohn Paimon (`Sohn` erbt von `Boss`) |
| `Szene` | Oberklasse für `SzenePaimon`, `SzeneFeuer` und `SzeneInarius` |
| `Extra`, `Kiste` | Energydrink oder Stern, Kiste mit Waffe |
| `Waffe` | Die Waffen und ihr Schaden |
| `Geschoss` | Feuerball, Schleim, Rakete oder Energiewelle |
| `Plattform`, `Fallplattform` | Bewegte und morsche Plattform |
| `Muenze`, `Stacheln`, `Trampolin`, `Zieltor` | Objekte, die sich nicht bewegen |

**Screens**

| Klasse | Screen |
|---|---|
| `Startbildschirm` | S1 |
| `NeuesSpielScreen` | S2 |
| `Weltkarte` | S3 |
| `LevelScreen` | S4 und S5 (Pause) |
| `ErgebnisScreen` | S6 |
| `GameOverScreen` | S7 |
| `HighscoreScreen` | S8 |
| `OptionenScreen` | S9 |
| `Menue`, `Bausteine` | Teile, die mehrere Screens verwenden |

## Level bauen

Die Level liegen als Textdateien in `src/main/resources/level`.
Jedes Zeichen ist ein Feld, alle 12 Zeilen müssen gleich lang sein.
Jedes Level braucht genau ein `S` und ein `Z`. Nur `1-4` hat kein `Z`, dort geht es in `arena.txt` weiter.

| Zeichen | Bedeutung |
|---|---|
| `#` | Block |
| `S` | Start der Spielfigur |
| `Z` | Zieltor |
| `o` | Münze |
| `G` | Golem (2 Treffer) |
| `K` | Zyklop mit Schwert |
| `A` | Fliegendes Auge, wirft Schleim |
| `D` | Höllenhund |
| `N` | Paimon, der Sohn vom Schlächter |
| `X` | Boss |
| `1` `2` | Kiste mit Bazooka, Kiste mit Schwertern |
| `B` | Bonusblock |
| `W` | Ziegel |
| `^` | Stacheln |
| `T` | Trampolin |
| `P` | Bewegte Plattform (2 Felder breit, fährt 4 Felder nach rechts) |
| `H` | Aufzug (fährt 4 Felder nach oben) |
| `F` | Morsche Plattform, fällt nach dem Betreten |
| `.` | Luft |

## Spielstände

Sie liegen in `.jumpr/jumpr.properties` im Benutzerordner. Löscht man die Datei, beginnt alles neu.

## Einsatz von KI

Konzept und Anforderungen stammen vom Team TrojanHorses.
Im Projekt wurden paar Ideen und Inspirationen von der KI Claude (Anthropic) übernommen.
