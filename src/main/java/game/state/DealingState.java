package game.state;

import game.context.Dealer;
import game.player.Player;
import game.state.base.GameState;
import game.context.GameContext;

public class DealingState implements GameState {
    @Override
    public void handle(GameContext context) {

        Player player1 = context.playerManager().getPlayer1();
        Player player2 = context.playerManager().getPlayer2();

        Dealer.deal(context.deck(), player1, player2, 5);

        context.view().printPlayerHand(player1);
        context.view().printPlayerHand(player2);

        context.setState(new ExchangeCardState());
    }
}
