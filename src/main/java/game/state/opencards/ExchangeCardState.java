package game.state.opencards;

import game.player.Player;
import game.state.standard.EvaluateGameResultState;
import game.state.base.GameState;
import game.context.GameContext;
import game.context.GameView;
import poker.card.Card;
import poker.deck.Deck;

import java.util.List;

public class ExchangeCardState implements GameState {
    @Override
    public void handle(GameContext context) {

        Player player1 = context.playerManager().getPlayer1();
        Player player2 = context.playerManager().getPlayer2();

        exchangeCards(player1, context.view(), context.deck());
        exchangeCards(player2, context.view(), context.deck());

        context.setState(new EvaluateGameResultState());
    }

    private void exchangeCards(Player player, GameView view, Deck deck) {
        view.printExchangeMessage(player.name());

        int count = view.getNumberToExchange();

        if (count == 0)
            return;

        List<Integer> cardIds = view.getCardIdListToExchange(count);
        List<Card> newCards = deck.draw(count);

        for (int i = 0; i < count; i++) {
            player.exchangeCard(cardIds.get(i), newCards.get(i));
        }

        view.printHand(player.name(), player.hand());
    }

}
