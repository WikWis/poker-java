package poker.hand;

import poker.card.Card;

import java.util.Set;

public interface HandEvaluator {
    HandType evaluate(Set<Card> hand);
}
