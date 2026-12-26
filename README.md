# Jumpr

Ein 2D-Jump'n'Run in Java mit JavaFX.
Team TrojanHorses: Emanuel, Shervin, Daud und Kaan

| Menü | Weltkarte | Level |
|---|---|---|
| ![Menü](bilder/menue.png) | ![Weltkarte](bilder/weltkarte.png) | ![Level](bilder/level.png) |

| Welt 2 | Welt 3 | Letzte Arena |
|---|---|---|
| ![Welt 2](bilder/welt2.png) | ![Welt 3](bilder/welt3.png) | ![Letzte Arena](bilder/arena3.png) |

## Funktionen

- Drei Welten mit je vier Leveln, jedes mit eigener Landschaft und Musik
- Neun verschiedene Monster und acht Bosse, jeder Zwischenboss mit eigener Musik
- Eine Geschichte mit Gesprächen: von Paimon und Inarius bis zum Ende in 3-4
- In Welt 2 reitet man auf dem Wolf Gundi, er spuckt Säure
- Energydrink macht groß, der Stern gibt 15 Sekunden Superkraft
- Stacheln, Trampoline, Ziegel, bewegte und morsche Plattformen, in jeder Welt anders gezeichnet
- In jeder Welt ein Endkampf in einer Arena, mit Bazooka oder Schwertern aus der Kiste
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

**Tests**

- Windows: `.\mvnw.cmd test`
- Mac und Linux: `./mvnw test`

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
- **Power-ups bleiben:** Größe und Waffe nimmt man ins nächste Level und in die nächste Welt mit.
- **Welten:** Am Anfang ist nur Level 1-1 offen. Jedes weitere Level öffnet sich, wenn man das Level davor geschafft hat, auch die nächste Welt.
- **Arena:** Bei der Hälfte vom Leben fallen zwei Kisten herunter. Wer noch keine Waffe hat, darf eine nehmen.
- **Dämonenrevolver:** Er fällt vom Himmel, wenn der Kampf gegen den Riesenwurm (2-2) oder den Wüstenritter (2-4) beginnt. Mit E schießt er glühende Kugeln.
- **Samurai-Schwert:** Es fällt vom Himmel, wenn der Kampf gegen Gundis Bruder (2-3) beginnt.
- **Götterschwert:** Im Kampf gegen Satan fällt es nach 4 Sekunden vom Himmel. Es ist sehr groß und ersetzt jede andere Waffe.
- **Gundi:** Nach dem Riesenwurm in 2-2 wird er gezähmt. Auf ihm läuft man schneller, Sprünge machen normalen Monstern doppelten Schaden. Nach 2-3 nimmt er Abschied.

| Level | Boss | Leben |
|---|---|---|
| 1-4 | Paimon, danach in der Arena der Schlächter | 6 und 20 |
| 2-2 | Riesenwurm, er kommt aus dem Sand | 8 |
| 2-3 | Gundis Bruder, ein Wolfsmann | 8 |
| 2-4 | Wüstenritter auf seinem zweiköpfigen Wurm, in der Arena bei der Pyramide | 18 |
| 3-2 | Schwarzer Ritter | 9 |
| 3-3 | Schwarzer Drache | 9 |
| 3-4 | Satan, in der Arena unter dem Auge | 24 |

| Angriff | Schaden |
|---|---|
| Draufspringen | 1 |
| Schwerter | 2 |
| Dämonenrevolver und Samurai-Schwert | 4 |
| Götterschwert | 5, bei den Zwischenbossen und beim Wüstenritter 4 |
| Energiewelle (mit Stern) und Säure (mit Gundi) | 2, bei Bossen 1 |
| Bazooka | besiegt Paimon und den Schlächter sofort, andere Bosse verlieren 4 |

## Steuerung

| Aktion | Taste |
|---|---|
| Laufen | ← → oder A D |
| Springen | Leertaste oder W |
| Rennen | Shift |
| Angreifen (mit Waffe, Superkraft oder Gundi) | E |
| Welt wechseln auf der Karte | ↑ ↓ |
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
| `Hintergrund`, `HintergrundWueste`, `HintergrundBaum` | Zeichnen die Landschaften von Welt 1, 2 und 3 |
| `HintergrundWiese` | Einzelheiten der Wiese: Berge, Windmühlen, Büsche und Blumen |
| `Landschaft` | Die Farben für jedes Level |
| `FallenGrafik` | Blöcke und Fallen von Welt 2 und 3 |
| `HeldenGrafik`, `Pose` | Die fünf Spielfiguren und ihre Haltung |
| `Pinsel` | Werkzeuge für runde Formen mit Licht und Schatten |
| `FigurenGrafik`, `EngelGrafik` | Aura, Waffen und Inarius |
| `MonsterGrafik`, `WuestenGrafik`, `FinsterGrafik` | Die Monster und Bosse von Welt 1, 2 und 3 |
| `EndeGrafik` | Die Bilder für das Ende |
| `Stil` | Farben und Schriften der Menüs |

**Spiel**

| Klasse | Aufgabe |
|---|---|
| `Spiel` | Die Regeln: Münzen, Blöcke, Ziel, Zeit, Punkte |
| `Kampf` | Angriffe, Gegner und Geschosse |
| `Waffenlager` | Wann im Bosskampf welche Waffe herunterfällt |
| `Level` | Lädt das Level aus der Textdatei |
| `Objekt` | Oberklasse: Position, Größe, Berührung |
| `Figur` | Objekt mit Schwerkraft und Kollision |
| `Spieler` | Die Spielfigur |
| `Gegner` | Oberklasse für alle Monster und Bosse, zum Beispiel `Golem`, `Zyklop`, `Parasit` und `Spinne` |
| `Flieger` | Oberklasse für fliegende Monster, zum Beispiel `Flugauge`, `Schlange` und `SchwarzerEngel` |
| `Boss` | Der Schlächter, gleichzeitig die Oberklasse für alle anderen Bosse |
| `Sohn`, `Riesenwurm`, `Wolfsmann`, `Weltenboss`, `Ritter`, `Drache`, `Satan` | Die anderen Bosse |
| `Szene` | Oberklasse für alle Gespräche und Übergänge (`SzenePaimon`, `SzeneGundi`, `SzeneEnde` …) |
| `Extra`, `Kiste` | Energydrink oder Stern, Kiste mit Waffe |
| `Waffe` | Die Waffen und ihr Schaden |
| `Geschoss` | Alles, was fliegt: Feuerball, Rakete, Energiewelle, Säure und so weiter |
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

**Tests** (in `src/test/java/jumpr`)

| Klasse | Prüft |
|---|---|
| `ObjektTest` | Kollision von zwei Rechtecken |
| `SpielerTest` | Laufen, Springen und Treffer |
| `SpielTest` | Punkte, Sterne, Zeit und Kampf |
| `LevelTest` | Alle Leveldateien, Blöcke und Arenen |
| `SpielstandTest` | Offene Level und Highscore |

## Level bauen

Die Level liegen als Textdateien in `src/main/resources/level`.
Jedes Zeichen ist ein Feld, alle 12 Zeilen müssen gleich lang sein.
Jedes Level braucht genau ein `S` und ein `Z`. Nur `1-4` und die Arenen haben kein `Z`.
Nach `1-4`, `2-4` und `3-4` geht es in `1-arena`, `2-arena` und `3-arena` weiter.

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
| `X` | Schlächter |
| `M` `E` `C` | Parasit, Dämonenspinne, fliegende Schlange |
| `R` `L` `U` | Riesenwurm, Wolfsmann, Wüstenritter |
| `Q` `V` | Schwarzer Engel, Walküre |
| `J` `Y` `6` | Schwarzer Ritter, Schwarzer Drache, Satan |
| `1` `2` | Kiste mit Bazooka, Kiste mit Schwertern |
| `3` `4` `5` | Götterschwert, Dämonenrevolver, Samurai-Schwert |
| `B` | Bonusblock |
| `W` | Ziegel |
| `^` | Stacheln |
| `T` | Trampolin |
| `P` | Bewegte Plattform (2 Felder breit, fährt 4 Felder nach rechts) |
| `H` | Aufzug (fährt 4 Felder nach oben) |
| `F` | Morsche Plattform, fällt nach dem Betreten |
| `.` | Luft |

## Gespräche ändern

Die Sätze stehen in `texte_de.properties` und `texte_en.properties`, zum Beispiel `szene.2-1.1=Wüstenritter|Halt, du Made!`.
Links steht, wer spricht. Mit `\n` beginnt eine neue Zeile. Die Nummern dürfen keine Lücke haben.

## Spielstände

Sie liegen in `.jumpr/jumpr.properties` im Benutzerordner. Löscht man die Datei, beginnt alles neu.

## Einsatz von KI

Konzept und Anforderungen stammen vom Team TrojanHorses.
Im Projekt wurden paar Ideen und Inspirationen von der KI Claude (Anthropic) übernommen.
