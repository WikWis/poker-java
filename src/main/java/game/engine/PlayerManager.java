package game.engine;

import game.player.Player;
import game.view.GameView;

public class PlayerManager {

    private final GameView view;
    private Player player1;
    private Player player2;

    public PlayerManager(GameView view) {
        this.view = view;
    }

    public void initPlayers() {
        player1 = view.getPlayer();
        player2 = view.getPlayer();
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }

}
