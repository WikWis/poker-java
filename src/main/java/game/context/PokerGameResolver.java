package game.context;

import game.player.Player;
import poker.card.Card;
import poker.hand.HandEvaluator;
import poker.hand.HandType;
import poker.hand.StandardHandEvaluator;

import java.util.List;
import java.util.Set;

public class PokerGameResolver {

    public GameResult resolve(Player player1, Player player2) {
        HandEvaluator evaluator = new StandardHandEvaluator();

        HandType player1HandType = evaluator.evaluate(player1.hand());
        HandType player2HandType = evaluator.evaluate(player2.hand());

        if (player1HandType.value > player2HandType.value) {
            return GameResult.PLAYER1_WIN;
        }

        if (player1HandType.value < player2HandType.value) {
            return GameResult.PLAYER2_WIN;
        }

        int result = compareHighCards(player1.hand(), player2.hand());

        if (result > 0) {
            return GameResult.PLAYER1_WIN;
        }

        if (result < 0) {
            return GameResult.PLAYER2_WIN;
        }

        return GameResult.DRAW;
    }

    private int compareHighCards(Set<Card> hand1, Set<Card> hand2) {
        List<Integer> ranks1 = hand1.stream()
                .map(card -> card.rank().value)
                .sorted((a, b) -> b - a)
                .toList();

        List<Integer> ranks2 = hand2.stream()
                .map(card -> card.rank().value)
                .sorted((a, b) -> b - a)
                .toList();

        for (int i = 0; i < ranks1.size(); i++) {
            if (!ranks1.get(i).equals(ranks2.get(i))) {
                return ranks1.get(i) - ranks2.get(i);
            }
        }

        return 0;
    }

}
