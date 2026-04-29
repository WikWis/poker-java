package game.state;

import game.state.base.GameState;
import game.context.GameContext;
import poker.card.Card;
import poker.hand.HandEvaluator;
import poker.hand.HandType;
import poker.hand.StandardHandEvaluator;

import java.util.Set;

public class EvaluateHandState implements GameState {
    @Override
    public void handle(GameContext context) {
        HandEvaluator evaluator = new StandardHandEvaluator();

        Set<Card> hand1 = context.playerManager().getPlayer1().hand();
        Set<Card> hand2 = context.playerManager().getPlayer1().hand();

        HandType player1HandType = evaluator.evaluate(hand1);
        HandType player2HandType = evaluator.evaluate(hand2);

        System.out.print("\n");
        System.out.println(player1HandType);
        System.out.println(player2HandType);

        context.setState(new EndState());
    }
}
