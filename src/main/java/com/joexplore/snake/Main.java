package com.joexplore.snake;

import com.joexplore.snake.controller.GameController;
import com.joexplore.snake.model.Difficulty;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class Main extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;
        stage.setTitle("Snake");
        stage.setResizable(false);
        showMenu();
        stage.show();
    }

    // ----------------------------------------------------------------- scenes

    public static void showMenu() throws IOException {
        Parent root = loadFxml("menu");
        applyScene(root);
    }

    public static void showGame(Difficulty difficulty) throws IOException {
        FXMLLoader loader = fxmlLoader("game");
        Parent root = loader.load();
        applyScene(root);

        GameController controller = loader.getController();
        controller.startGame(difficulty);
    }

    // ---------------------------------------------------------------- helpers

    private static FXMLLoader fxmlLoader(String name) {
        return new FXMLLoader(
                Main.class.getResource("/com/joexplore/snake/fxml/" + name + ".fxml"));
    }

    private static Parent loadFxml(String name) throws IOException {
        return fxmlLoader(name).load();
    }

    private static void applyScene(Parent root) {
        Scene scene = new Scene(root);
        scene.getStylesheets().add(
                Objects.requireNonNull(
                        Main.class.getResource("/com/joexplore/snake/css/style.css"))
                       .toExternalForm());
        primaryStage.setScene(scene);
    }

    // ------------------------------------------------------------------ entry

    public static void main(String[] args) {
        launch(args);
    }
}

