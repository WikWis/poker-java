package app;

import game.engine.GameEngine;
import game.view.GameView;

public class Main {
    static void main() {
        GameEngine engine = new GameEngine(new GameView());
        engine.run();
    }
}
