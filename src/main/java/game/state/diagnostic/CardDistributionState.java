package game.state.diagnostic;

import game.context.GameContext;
import game.player.Player;
import game.state.base.GameState;
import game.state.standard.EndState;
import game.state.standard.EvaluateGameResultState;
import poker.card.Card;

import java.util.List;

public class CardDistributionState implements GameState {
    @Override
    public void handle(GameContext context) {

        Player player1 = context.playerManager().getPlayer1();
        Player player2 = context.playerManager().getPlayer2();
        List<Card> cards = context.deck().draw(context.deck().size());

        List<Integer> cardIndexesPlayer1 = context.view().getSelectedIdCardsByPlayer(player1.name());
        List<Integer> cardIndexesPlayer2 = context.view().getSelectedIdCardsByPlayer(player2.name());

        List<Card> player1Cards = cardIndexesPlayer1.stream().map(index -> cards.get(index - 1)).toList();
        List<Card> player2Cards = cardIndexesPlayer2.stream().map(index -> cards.get(index - 1)).toList();

        for (Card card : player1Cards) {
            player1.takeCard(card);
        }

        for (Card card : player2Cards) {
            player2.takeCard(card);
        }

        context.setState(new EvaluateGameResultState());
    }
}
