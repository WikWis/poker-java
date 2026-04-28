package poker.deck;

import poker.card.Card;
import poker.deck.base.Deck;
import poker.shuffle.Shuffle;

import java.util.List;

public class StandardDeck implements Deck {

    private final List<Card> cards;

    public StandardDeck(List<Card> cards) {
        this.cards = cards;
    }

    @Override
    public Card draw() {
        Card card = cards.getFirst();
        cards.removeFirst();
        return card;
    }

    @Override
    public List<Card> draw(int count) {
        List<Card> toBeDrawn = cards.stream()
                .limit(count)
                .toList();
        cards.removeAll(toBeDrawn);
        return toBeDrawn;
    }

    @Override
    public void shuffle(Shuffle shuffleStrategy) {
        List<Card> shuffled = shuffleStrategy.shuffle(cards);
        cards.clear();
        cards.addAll(shuffled);
    }

    @Override
    public int size() {
        return cards.size();
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (Card card : cards) {
            builder.append(card).append(" ");
        }
        return builder.toString();
    }
}
