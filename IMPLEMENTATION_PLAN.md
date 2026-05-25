# Implementierungsplan: Snake in Java (Modern UI)

---

## Technologie-Stack
- **Java 26** (bereits konfiguriert)
- **JavaFX** (moderne UI, CSS-Styling)
- **Maven** (Build-System, bereits vorhanden)

---

## Phase 1: Projekt-Setup & Abhängigkeiten

### Schritt 1.1 – `pom.xml` erweitern
- JavaFX-Abhängigkeiten hinzufügen (`javafx-controls`, `javafx-fxml`)
- `javafx-maven-plugin` für das Starten konfigurieren
- `maven-compiler-plugin` auf Java 26 setzen

### Schritt 1.2 – Projektstruktur anlegen
Folgende Packages unter `src/main/java/com/joexplore/snake/` erstellen:
```
com.joexplore.snake/
├── Main.java                  ← JavaFX-Einstiegspunkt
├── model/
│   ├── Direction.java         ← Enum: UP, DOWN, LEFT, RIGHT
│   ├── Difficulty.java        ← Enum: EASY, MEDIUM, HARD
│   ├── GameState.java         ← Enum: MENU, RUNNING, PAUSED, GAME_OVER
│   ├── Point.java             ← Record: x, y
│   ├── Snake.java             ← Snake-Datenmodell (Deque<Point>)
│   └── GameModel.java         ← Zentrale Spiellogik
├── controller/
│   ├── MenuController.java    ← Steuerung des Hauptmenüs
│   ├── GameController.java    ← Spielablauf-Steuerung (AnimationTimer)
│   └── PauseController.java   ← Pause-Overlay-Steuerung
├── view/
│   ├── GameRenderer.java      ← Canvas-Rendering (Snake, Food, Grid)
│   └── ScoreBoard.java        ← HUD: Punkte, Level, Highscore
└── util/
    ├── SoundManager.java      ← (Optional) Sound-Effekte
    └── HighscoreManager.java  ← Lesen/Schreiben der Highscores (JSON-Datei)
```

### Schritt 1.3 – FXML-Dateien anlegen
Unter `src/main/resources/com/joexplore/snake/fxml/`:
- `menu.fxml`
- `game.fxml`
- `pause.fxml`
- `gameover.fxml`

### Schritt 1.4 – CSS anlegen
Unter `src/main/resources/com/joexplore/snake/css/`:
- `style.css` – Dunkles, modernes Theme (Dark Mode, Neon-Akzente)

---

## Phase 2: Datenmodell (`model/`)

### Schritt 2.1 – `Direction.java`
- Enum mit den 4 Richtungen
- Methode `isOpposite(Direction other)` um U-Turns zu verhindern

### Schritt 2.2 – `Difficulty.java`
- Enum: `EASY`, `MEDIUM`, `HARD`
- Jede Schwierigkeit speichert: `initialSpeed` (ms), Wandkollision (ja/nein), Geschwindigkeitssteigerung pro Punkt

### Schritt 2.3 – `Point.java`
- Java Record mit `int x, int y`
- Hilfsmethode `translate(Direction d)`

### Schritt 2.4 – `Snake.java`
- `ArrayDeque<Point>` als Körper
- Methoden: `move()`, `grow()`, `contains(Point)`, `getHead()`

### Schritt 2.5 – `GameModel.java`
- Hält Snake, Futterposition, Score, Difficulty, GameState
- Methoden: `tick()` (ein Spielschritt), `changeDirection()`, `spawnFood()`, `checkCollision()`, `reset()`
- Gibt Events zurück (FOOD_EATEN, COLLISION, TICK)

---

## Phase 3: Game-Rendering (`view/`)

### Schritt 3.1 – `GameRenderer.java`
- Zeichnet auf einem JavaFX `Canvas`
- Methode `render(GameModel model)`:
  - Hintergrund-Grid (subtile Linien)
  - Snake mit abgerundeten Segmenten, Farbverlauf Kopf→Schwanz
  - Futter mit Glow-Effekt
  - Pause-Overlay (halbtransparent)

### Schritt 3.2 – `ScoreBoard.java`
- JavaFX-Labels für: aktueller Score, Highscore, aktuelle Geschwindigkeit, Schwierigkeit
- Wird bei jedem Tick aktualisiert

---

## Phase 4: Controller (`controller/`)

### Schritt 4.1 – `GameController.java`
- Verwendet `AnimationTimer` für den Game-Loop
- Berechnet Delta-Zeit, ruft `GameModel.tick()` im richtigen Intervall auf
- Keyboard-Handler:
  - `WASD` / Pfeiltasten → Richtung ändern
  - `P` / `ESC` → Pause togglen
- Ruft `GameRenderer.render()` nach jedem Tick auf
- Reagiert auf Game Events (GAME_OVER → Szene wechseln)

### Schritt 4.2 – `MenuController.java`
- Bindet `menu.fxml`
- Difficulty-Auswahl (z. B. `ToggleGroup` mit 3 Buttons)
- "Spielen"-Button → wechselt zur Game-Szene
- "Highscores"-Button → zeigt Highscore-Liste
- "Beenden"-Button

### Schritt 4.3 – `PauseController.java`
- Overlay über dem Spielfeld
- Buttons: "Weiter", "Neustart", "Zum Menü"

---

## Phase 5: Utility (`util/`)

### Schritt 5.1 – `HighscoreManager.java`
- Liest/schreibt Highscores pro Schwierigkeit in eine `highscores.json`-Datei im Home-Verzeichnis
- Top-5-Einträge mit Name und Score
- Kein externes JSON-Framework → einfaches manuelles Parsen oder `javax.json`

### Schritt 5.2 – `SoundManager.java` (Optional)
- Einfache Sound-Effekte über JavaFX `AudioClip`
- Sounds: Essen aufheben, Kollision, Menü-Klick

---

## Phase 6: Haupt-Einstiegspunkt

### Schritt 6.1 – `Main.java`
- Extends `javafx.application.Application`
- `start(Stage stage)`: Lädt `menu.fxml`, setzt Fenstergröße (z. B. 900×700), Titel, Icon
- Stage in Klasse speichern für Scene-Wechsel

---

## Phase 7: Styling & Polish

### Schritt 7.1 – `style.css`
- Dark Mode: Hintergrund `#0d0d0d`, Akzentfarbe Neon-Grün `#39ff14`
- Buttons mit Hover-Animationen (`-fx-transition`)
- Schriftart: Google Fonts oder System-Monospace

### Schritt 7.2 – Animationen
- Snake-Bewegung smooth (Interpolation)
- Futter-Pulsieren (JavaFX `ScaleTransition`)
- Game-Over-Einblendung mit `FadeTransition`

---

## Reihenfolge für den AI-Agenten (Schritt-für-Schritt)

```
1.  pom.xml aktualisieren (JavaFX + Plugin hinzufügen)
2.  Direction.java erstellen
3.  Difficulty.java erstellen
4.  Point.java erstellen
5.  Snake.java erstellen
6.  GameModel.java erstellen
7.  style.css erstellen
8.  menu.fxml + MenuController.java erstellen
9.  game.fxml erstellen
10. GameRenderer.java erstellen
11. ScoreBoard.java erstellen
12. gameover.fxml + GameOverController erstellen
13. pause.fxml + PauseController.java erstellen
14. GameController.java erstellen
15. HighscoreManager.java erstellen
16. Main.java erstellen
17. SoundManager.java erstellen (optional)
18. Alle Fehler mit `mvn compile` prüfen und beheben
19. Anwendung mit `mvn javafx:run` starten und testen
```

---

## Hinweis für den AI-Agenten

Jeden Schritt einzeln ausführen. Nach jedem Schritt `get_errors` auf die bearbeiteten Dateien ausführen und Fehler sofort beheben, bevor mit dem nächsten Schritt fortgefahren wird. Am Ende `mvn javafx:run` ausführen und sicherstellen, dass das Spiel startet.

