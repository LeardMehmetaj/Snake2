package snake2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import snake2.gameboard.GameBoard;
import snake2.gameboard.GameLoop;
import snake2.gameboard.TestSnake;

// window setup, puts board snake and loop together
public class SnakeApp extends Application {
    // ui space above the board
    public static final int BarHeight = 200;
    // ui space right of the board
    public static final int BarWidth = 500;

    private static final Color UI_BACKGROUND = Color.rgb(16, 18, 16);

    @Override
    public void start(Stage stage) {
        GameBoard board = new GameBoard();
        TestSnake snake = new TestSnake();
        board.setSnake(snake);

        // empty ui panels for later
        Pane topBar = new Pane();
        topBar.setPrefHeight(BarHeight);
        Pane sidePanel = new Pane();
        sidePanel.setPrefWidth(BarWidth);

        BorderPane root = new BorderPane();
        root.setBackground(Background.fill(UI_BACKGROUND));
        root.setTop(topBar);
        root.setCenter(board.getCanvas());
        root.setRight(sidePanel);

        Scene scene = new Scene(root,
                board.getCanvas().getWidth() + BarWidth,
                board.getCanvas().getHeight() + BarHeight);

        GameLoop loop = new GameLoop(board, snake);

        stage.setTitle("Snake 2");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        board.render();
        loop.start();
    }
}
