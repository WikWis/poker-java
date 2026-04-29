package game.state;

import game.engine.GameEngine;
import game.player.Player;
import game.state.base.GameState;

public class InitPlayerState implements GameState {
    @Override
    public void handle(GameEngine game) {
        Player player1 = game.view().getPlayer();
        Player player2 = game.view().getPlayer();

        game.playerManager().initPlayers(player1, player2);

        game.setState(new ShuffleState());
    }
}
