package snake2.gameboard;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

// moves snake and redraws board every tick
public class GameLoop {
    // ms between moves, smaller = faster
    public static final int speed = 120;

    private final GameBoard board;
    private final TestSnake snake;
    private final Timeline timeline;

    public GameLoop(GameBoard board, TestSnake snake) {
        this.board = board;
        this.snake = snake;

        // calls tick() every speed, forever
        KeyFrame frame = new KeyFrame(Duration.millis(speed), event -> tick());
        timeline = new Timeline(frame);
        timeline.setCycleCount(Timeline.INDEFINITE);
    }

    public void start() {
        timeline.play();
    }

    public void stop() {
        timeline.stop();
    }

    // one game step
    private void tick() {
        snake.step();
        board.render();
    }
}
