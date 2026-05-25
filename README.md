# Snake (JavaFX)

Modernes Snake-Spiel in Java mit JavaFX UI.

## Features

- Hauptmenue mit Schwierigkeitsgrad (`EASY`, `MEDIUM`, `HARD`)
- Unterschiedliche Startgeschwindigkeiten und Beschleunigung
- Pause/Fortsetzen mit `P` oder `ESC`
- Game-Over-Overlay und Neustart
- Lokale Highscores (Top-5 je Schwierigkeit) in `~/.snake_highscores.json`
- Optionales Sound-System (`SoundManager`, ignoriert fehlende Sounddateien)

## Projektstruktur

- `src/main/java/com/joexplore/snake/Main.java` - Einstiegspunkt
- `src/main/java/com/joexplore/snake/model` - Spiellogik
- `src/main/java/com/joexplore/snake/controller` - JavaFX-Controller
- `src/main/java/com/joexplore/snake/view` - Renderer und HUD-Helfer
- `src/main/resources/com/joexplore/snake/fxml` - UI-Layouts
- `src/main/resources/com/joexplore/snake/css/style.css` - Theme

## Steuerung

- Bewegung: Pfeiltasten oder `W`, `A`, `S`, `D`
- Pause: `P` oder `ESC`

## Starten

Voraussetzungen:

- Java 26
- Maven (oder Maven Wrapper, falls vorhanden)

```bash
mvn clean test
mvn javafx:run
```

## Optional: Sounds

Lege folgende Dateien unter `src/main/resources/com/joexplore/snake/sounds/` ab:

- `eat.wav`
- `collision.wav`
- `click.wav`

Wenn die Dateien fehlen, laeuft das Spiel ohne Sound weiter.

