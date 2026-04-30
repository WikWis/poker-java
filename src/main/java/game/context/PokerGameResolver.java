package game.context;

import game.player.Player;
import poker.hand.HandEvaluator;
import poker.hand.HandType;
import poker.hand.HighCardComparator;
import poker.hand.StandardHandEvaluator;

public class PokerGameResolver {

    public GameResult resolve(Player player1, Player player2) {
        HandEvaluator evaluator = new StandardHandEvaluator();
        HighCardComparator highCardComparator = new HighCardComparator();

        HandType player1HandType = evaluator.evaluate(player1.hand());
        HandType player2HandType = evaluator.evaluate(player2.hand());

        if (player1HandType.value > player2HandType.value) {
            return GameResult.PLAYER1_WIN;
        }

        if (player1HandType.value < player2HandType.value) {
            return GameResult.PLAYER2_WIN;
        }

        int comparisonResult = highCardComparator.compare(player1.hand(), player2.hand());

        if (comparisonResult > 0) {
            return GameResult.PLAYER1_WIN;
        }

        if (comparisonResult < 0) {
            return GameResult.PLAYER2_WIN;
        }

        return GameResult.DRAW;
    }

}
