package game.state;

import game.engine.GameEngine;
import poker.hand.HandEvaluator;
import poker.hand.StandardHandEvaluator;
import game.state.base.GameState;
import poker.card.Card;
import poker.hand.HandType;

import java.util.Set;

public class EvaluateHandState implements GameState {
    @Override
    public void handle(GameEngine game) {
        HandEvaluator evaluator = new StandardHandEvaluator();

        Set<Card> hand1 = game.playerManager().getPlayer1().hand();
        Set<Card> hand2 = game.playerManager().getPlayer1().hand();

        HandType player1HandType = evaluator.evaluate(hand1);
        HandType player2HandType = evaluator.evaluate(hand2);

        System.out.print("\n");
        System.out.println(player1HandType);
        System.out.println(player2HandType);

        game.setState(new EndState());
    }
}
