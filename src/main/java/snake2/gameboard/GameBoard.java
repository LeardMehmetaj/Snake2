package snake2.gameboard;
import snake2.food.Food;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

// 32x32 playing field setup
public class GameBoard {
    public static final int col = 32;
    public static final int rows = 32;
    // 640 pixels in all
    public static final int CellSize = 20;

    // colors
    private static final Color background = Color.rgb(24, 28, 24);
    private static final Color GridColor = Color.rgb(40, 46, 40);
    private static final Color head = Color.rgb(140, 220, 90);
    private static final Color body = Color.rgb(80, 170, 60);

    private final Canvas canvas = new Canvas(col * CellSize, rows * CellSize);
    private TestSnake snake;
   private Food food = new Food();
    public Canvas getCanvas() {
        return canvas;
    }

    public void setSnake(TestSnake snake) {
        this.snake = snake;
    }

    // draws background, gridlines and snake
    public void render() {
        GraphicsContext g = canvas.getGraphicsContext2D();
        g.setFill(background);
        g.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        g.setStroke(GridColor);
        g.setLineWidth(1);
        for (int i = 0; i <= col; i++) {
            double x = i * CellSize + 0.5;
            g.strokeLine(x, 0, x, canvas.getHeight());
        }
        for (int i = 0; i <= rows; i++) {
            double y = i * CellSize + 0.5;
            g.strokeLine(0, y, canvas.getWidth(), y);
        }
        g.setFill(Color.RED);
         fillSquare(g, food.getX(), food.getY());
        if (snake != null) {
            for (int i = 0; i < snake.getLength(); i++) {
                // head is lighter
                if (i == 0) {
                    g.setFill(head);
                } else {
                    g.setFill(body);
                }
                fillSquare(g, snake.getX(i), snake.getY(i));
            }
        }
    }

    // fills one square, x y are grid positions not pixels
    private void fillSquare(GraphicsContext g, int x, int y) {
        g.fillRect(x * CellSize + 1, y * CellSize + 1, CellSize - 1, CellSize - 1);
    }
}
