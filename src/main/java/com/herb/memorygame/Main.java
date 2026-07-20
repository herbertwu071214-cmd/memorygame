package com.herb.memorygame;

import com.herb.memorygame.controller.GameController;
import com.herb.memorygame.model.GameModel;
import com.herb.memorygame.view.GameView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {
    private GameModel model;
    private GameView view;
    private GameController controller;
    private Canvas canvas;

    @Override
    public void start(Stage primaryStage) {
        canvas = new Canvas(600, 600);
        model = new GameModel(GameModel.Difficulty.EASY);
        double cellSize = Math.min(canvas.getWidth() / model.getCols(), canvas.getHeight() / model.getRows());
        model.setCellSize(cellSize);

        view = new GameView(canvas);
        controller = new GameController(model, view, null);

        Button easyBtn = new Button("Easy (4x4)");
        Button mediumBtn = new Button("Medium (4x6)");
        Button hardBtn = new Button("Hard (6x6)");
        styleButton(easyBtn);
        styleButton(mediumBtn);
        styleButton(hardBtn);

        easyBtn.setOnAction(e -> {
            model.setDifficulty(GameModel.Difficulty.EASY);
            double newCellSize = Math.min(canvas.getWidth() / model.getCols(), canvas.getHeight() / model.getRows());
            model.setCellSize(newCellSize);
        });
        mediumBtn.setOnAction(e -> {
            model.setDifficulty(GameModel.Difficulty.MEDIUM);
            double newCellSize = Math.min(canvas.getWidth() / model.getCols(), canvas.getHeight() / model.getRows());
            model.setCellSize(newCellSize);
        });
        hardBtn.setOnAction(e -> {
            model.setDifficulty(GameModel.Difficulty.HARD);
            double newCellSize = Math.min(canvas.getWidth() / model.getCols(), canvas.getHeight() / model.getRows());
            model.setCellSize(newCellSize);
        });

        HBox buttonBox = new HBox(15, easyBtn, mediumBtn, hardBtn);
        buttonBox.setStyle("-fx-background-color: #141428; -fx-padding: 15; -fx-alignment: center;");

        VBox root = new VBox(buttonBox, canvas);
        root.setStyle("-fx-background-color: #141428;");
        Scene scene = new Scene(root, 600, 680);
        primaryStage.setTitle("Memory Card Game");
        primaryStage.setScene(scene);
        primaryStage.show();

        controller.setScene(scene);
        controller.start();
    }

    private void styleButton(Button btn) {
        String idleStyle = "-fx-background-color: rgba(60, 60, 120, 0.4); -fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: bold; -fx-background-radius: 8; -fx-border-color: rgba(100, 100, 200, 0.6); -fx-border-radius: 8; -fx-border-width: 1.5; -fx-padding: 8 15;";
        String hoverStyle = "-fx-background-color: rgba(80, 80, 160, 0.7); -fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: bold; -fx-background-radius: 8; -fx-border-color: rgba(150, 150, 255, 0.9); -fx-border-radius: 8; -fx-border-width: 1.5; -fx-padding: 8 15;";
        
        btn.setStyle(idleStyle);
        btn.setOnMouseEntered(e -> btn.setStyle(hoverStyle));
        btn.setOnMouseExited(e -> btn.setStyle(idleStyle));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
