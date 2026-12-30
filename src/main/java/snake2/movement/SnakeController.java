package snake2.movement;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class SnakeController {
    private final Snake snake;

    public SnakeController(Snake snake) {
        this.snake = snake;
    }

    public void handleKey(KeyEvent event) {
        KeyCode code = event.getCode();

        switch (code) {
            case UP:
            case W:
                snake.setDirection(Direction.UP);
                break;

            case DOWN:
            case S:
                snake.setDirection(Direction.DOWN);
                break;

            case LEFT:
            case A:
                snake.setDirection(Direction.LEFT);
                break;

            case RIGHT:
            case D:
                snake.setDirection(Direction.RIGHT);
                break;
            default:
                break;
        }
    }
}
