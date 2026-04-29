package poker.hand;

import poker.card.Card;
import poker.card.FaceCard;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class StandardHandEvaluator implements HandEvaluator {

    public HandType evaluate(Set<Card> hand) {

        if (isRoyalFlush(hand))
            return HandType.ROYAL_FLUSH;

        if (isStraightFlush(hand))
            return HandType.STRAIGHT_FLUSH;

        if (isFourOfAKind(hand))
            return HandType.FOUR_OF_A_KIND;

        if (isFullHouse(hand))
            return HandType.FULL_HOUSE;

        if (isFlush(hand))
            return HandType.FLUSH;

        if (isStraight(hand))
            return HandType.STRAIGHT;

        if (isThreeOfAKind(hand))
            return HandType.THREE_OF_A_KIND;

        if (isTwoPair(hand))
            return HandType.TWO_PAIR;

        if (isOnePair(hand))
            return HandType.ONE_PAIR;

        return HandType.HIGH_CARD;
    }

    private boolean isRoyalFlush(Set<Card> hand) {
        Set<FaceCard> royal = Set.of(
                FaceCard.TEN,
                FaceCard.JACK,
                FaceCard.QUEEN,
                FaceCard.KING,
                FaceCard.ACE
        );

        Set<FaceCard> faces = hand.stream()
                .map(Card::faceCard)
                .collect(Collectors.toSet());

        return isFlush(hand) && faces.equals(royal);
    }

    private boolean isStraightFlush(Set<Card> hand) {
        return isStraight(hand) && isFlush(hand);
    }

    private boolean isFourOfAKind(Set<Card> hand) {
        Map<FaceCard, Long> counts =
                hand.stream()
                        .collect(Collectors.groupingBy(
                                Card::faceCard,
                                Collectors.counting()
                        ));

        int numberOfFaceCards = counts.size();

        return numberOfFaceCards == 2 && counts.containsValue(4L) && counts.containsValue(1L);
    }

    private boolean isFullHouse(Set<Card> hand) {
        Map<FaceCard, Long> counts =
                hand.stream()
                        .collect(Collectors.groupingBy(
                                Card::faceCard,
                                Collectors.counting()
                        ));

        int numberOfFaceCards = counts.size();

        return numberOfFaceCards == 2 && counts.containsValue(3L) && counts.containsValue(2L);
    }

    private boolean isFlush(Set<Card> hand) {
        return hand.stream()
                .map(Card::suit)
                .distinct()
                .count() == 1;
    }

    // https://forumserver.twoplustwo.com/32/beginners-general-questions/easy-algorithm-straights-1777917/
    public boolean isStraight(Set<Card> hand) {
        List<Integer> ranks = hand.stream()
                .map(card -> card.rank().value)
                .distinct()
                .sorted()
                .toList();

        if (ranks.size() != 5)
            return false;

        return ranks.get(4) - ranks.get(0) == 4;
    }

    private boolean isThreeOfAKind(Set<Card> hand) {
        Map<FaceCard, Long> counts =
                hand.stream()
                        .collect(Collectors.groupingBy(
                                Card::faceCard,
                                Collectors.counting()
                        ));

        int numberOfFaceCards = counts.size();

        return numberOfFaceCards == 3 && counts.containsValue(3L) && counts.containsValue(1L);
    }

    private boolean isTwoPair(Set<Card> hand) {
        Map<FaceCard, Long> counts =
                hand.stream()
                        .collect(Collectors.groupingBy(
                                Card::faceCard,
                                Collectors.counting()
                        ));

        int numberOfFaceCards = counts.size();

        return numberOfFaceCards == 3 && counts.containsValue(2L);
    }

    private boolean isOnePair(Set<Card> hand) {
        Map<FaceCard, Long> counts =
                hand.stream()
                        .collect(Collectors.groupingBy(
                                Card::faceCard,
                                Collectors.counting()
                        ));

        int numberOfFaceCards = counts.size();

        return numberOfFaceCards == 4 && counts.containsValue(2L);
    }

}
