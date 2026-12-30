package snake2.movement;

import snake2.gameboard.GameBoard;

public class Snake {
    private static final int StartLength = 3;

    // body positions, index 0 is the head
    private int[] x = new int[GameBoard.col * GameBoard.rows];
    private int[] y = new int[GameBoard.col * GameBoard.rows];
    private int length = StartLength;

    // direction, dx 1 dy 0 = right -> replaced by Type "Direction"
    private Direction direction = Direction.RIGHT;
    private Direction nextDirection = Direction.RIGHT;

    public Snake() {
        // start in the middle, body to the left
        int startX = GameBoard.col / 2;
        int startY = GameBoard.rows / 2;
        for (int i = 0; i < length; i++) {
            x[i] = startX - i;
            y[i] = startY;
        }
    }

    public int getLength() {
        return length;
    }

    public int getX(int index) {
        return x[index];
    }

    public int getY(int index) {
        return y[index];
    }

    // move one square, move each part further stop at the wall
    public void step() {
        direction = nextDirection;
        int newX = x[0] + direction.getDx();
        int newY = y[0] + direction.getDy();

        if (newX < 0 || newX >= GameBoard.col || newY < 0 || newY >= GameBoard.rows) {
            return;
        }

        for (int i = length - 1; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }

        x[0] = newX;
        y[0] = newY;
    }

    // ignores opposite Direction
    public void setDirection(Direction newDirection) {
        if (newDirection.isOpposite(direction)) {
            return;
        }
        nextDirection = newDirection;
    }

     
    //makes the Snake 1 cell longer => called when food is eaten
    public void grow() {
        length++;
        x[length - 1] = x[length - 2];
        y[length - 1] = y[length - 2];
    }
}
