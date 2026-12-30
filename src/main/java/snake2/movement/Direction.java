package snake2.movement;

public enum Direction {
    UP(0, -1),
    DOWN(0, 1),
    LEFT(-1, 0),
    RIGHT(1, 0);

    private final int dx;
    private final int dy;

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    // returns fields - like former Getter in TestSnake
    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    // isOpposite() opposite direction? -> dx, dy cancel each other, Richtung 0?
    public boolean isOpposite(Direction other) {
        return dx + other.dx == 0 && dy + other.dy == 0;
    }
}
