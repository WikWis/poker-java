package poker.shuffle;

import poker.card.Card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BaseShuffle implements Shuffle {
    @Override
    public List<Card> shuffle(List<Card> cards) {
        List<Card> copy = new ArrayList<>(cards);
        Collections.shuffle(copy);
        return copy;
    }
}
