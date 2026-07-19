package com.herb.memorygame;

import com.herb.memorygame.controller.GameController;
import com.herb.memorygame.model.GameModel;
import com.herb.memorygame.view.GameView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        Canvas canvas = new Canvas(600, 600);
        GameModel model = new GameModel();
        double cellSize = Math.min(canvas.getWidth() / model.getCols(), canvas.getHeight() / model.getRows());
        model.setCellSize(cellSize);

        GameView view = new GameView(canvas);

        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, 600, 600);

        GameController controller = new GameController(model, view, scene);

        primaryStage.setTitle("Memory Card Game");
        primaryStage.setScene(scene);
        primaryStage.show();

        controller.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
