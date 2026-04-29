package game.state.standard;

import game.context.GameContext;
import game.player.Player;
import game.state.base.GameState;
import game.state.flow.SelectGameModeState;

public class InitPlayerState implements GameState {
    @Override
    public void handle(GameContext context) {
        Player player1 = context.view().getPlayer();
        Player player2 = context.view().getPlayer();

        context.playerManager().initPlayers(player1, player2);

        context.setState(new SelectGameModeState());
    }
}
