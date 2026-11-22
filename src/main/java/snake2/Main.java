package snake2;

import javafx.application.Application;

// starts the game, separate class so the jar runs without extra javafx flags
public final class Main {
    private Main() {}

    public static void main(String[] args) {
        Application.launch(SnakeApp.class, args);
    }
}
