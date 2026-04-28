package poker.card.comparator;

import poker.card.Card;

import java.util.Comparator;

public class CardComparator implements Comparator<Card> {
    @Override
    public int compare(Card o1, Card o2) {
        return Comparator
                .comparing(Card::rank)
                .thenComparing(Card::suit)
                .compare(o1, o2);
    }
}
