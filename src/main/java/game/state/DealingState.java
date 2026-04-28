package game.state;

import game.engine.Dealer;
import game.engine.GameEngine;
import game.player.Player;
import game.state.base.GameState;

public class DealingState implements GameState {
    @Override
    public void enter(GameEngine game) {

        game.playerManager().initPlayers();
        Player player1 = game.playerManager().getPlayer1();
        Player player2 = game.playerManager().getPlayer2();

        Dealer.deal(game.deck(), player1, player2, 5);

        game.view().printPlayerHand(player1);
        game.view().printPlayerHand(player2);

        game.setState(new EndState());
    }
}
