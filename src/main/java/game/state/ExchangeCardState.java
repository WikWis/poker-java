package game.state;

import game.engine.GameEngine;
import game.player.Player;
import game.state.base.GameState;
import game.view.GameView;
import poker.card.Card;
import poker.deck.base.Deck;

import java.util.List;

public class ExchangeCardState implements GameState {
    @Override
    public void handle(GameEngine game) {

        Player player1 = game.playerManager().getPlayer1();
        Player player2 = game.playerManager().getPlayer2();

        exchangeCards(player1, game.view(), game.deck());
        exchangeCards(player2, game.view(), game.deck());

        game.setState(new EvaluateHandState());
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

        view.printPlayerHand(player);
    }

}
