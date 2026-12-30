package snake2.food;

import snake2.movement.Snake;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import snake2.gameboard.GameBoard;
public class Food {
    private int x = 5;
    private int y = 5;

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean eatIfReached(Snake snake) {
        if (snake.getX(0) == x && snake.getY(0) == y) {
            snake.grow();
            respawn(snake);
            return true;
        }

        return false;
    }
private void respawn(Snake snake) {
    boolean[][] occupied = new boolean[GameBoard.rows][GameBoard.col];

    for (int i = 0; i < snake.getLength(); i++) {
        occupied[snake.getY(i)][snake.getX(i)] = true;
    }

    List<int[]> freeCells = new ArrayList<>();
    for (int row = 0; row < GameBoard.rows; row++) {
        for (int col = 0; col < GameBoard.col; col++) {
            if (!occupied[row][col]) {
                freeCells.add(new int[] {col, row});
            }
        }
    }

    if (freeCells.isEmpty()) {
        x = -1;
        y = -1;
        return;
    }

    int randomIndex = ThreadLocalRandom.current().nextInt(freeCells.size());
    int[] cell = freeCells.get(randomIndex);
    x = cell[0];
    y = cell[1];
}
}
