package poker.shuffle;

import poker.card.Card;

import java.util.List;

public interface Shuffle {
    List<Card> shuffle(List<Card> cards);
}
