package game.state.standard;

import game.context.GameContext;
import game.context.GameResult;
import game.context.PokerGameResolver;
import game.player.Player;
import game.state.base.GameState;
import poker.hand.HandEvaluator;
import poker.hand.HandType;
import poker.hand.StandardHandEvaluator;

public class EvaluateGameResult implements GameState {
    @Override
    public void handle(GameContext context) {

        HandEvaluator evaluator = new StandardHandEvaluator();
        PokerGameResolver pokerGameResolver = new PokerGameResolver();

        Player player1 = context.playerManager().getPlayer1();
        Player player2 = context.playerManager().getPlayer2();

        HandType player1HandType = evaluator.evaluate(player1.hand());
        HandType player2HandType = evaluator.evaluate(player2.hand());

        GameResult result = pokerGameResolver.resolve(player1, player2);
        handleResult(result, player1.name(), player2.name());

        context.view().printGameResult(player1.name(), player1HandType, player1.hand());
        context.view().printGameResult(player2.name(), player2HandType, player2.hand());

        context.setState(new EndGame());
    }

    private void handleResult(GameResult result, String player1Name, String player2Name) {

        if (result.equals(GameResult.PLAYER1_WIN)) {
            System.out.println("\nWygrana gracza: " + player1Name + "\n");
            return;
        }

        if (result.equals(GameResult.PLAYER2_WIN)) {
            System.out.println("\nWygrana gracza: " + player2Name + "\n");
            return;
        }

        System.out.println("Remis");
    }

}
