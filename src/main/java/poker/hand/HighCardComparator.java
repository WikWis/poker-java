package poker.hand;

import poker.card.Card;

import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class HighCardComparator implements Comparator<Set<Card>> {
    @Override
    public int compare(Set<Card> o1, Set<Card> o2) {
        List<Integer> ranks1 = o1.stream()
                .map(card -> card.rank().value)
                .sorted(Integer::compare)
                .toList();

        List<Integer> ranks2 = o2.stream()
                .map(card -> card.rank().value)
                .sorted(Integer::compare)
                .toList();

        for (int i = 0; i < ranks1.size(); i++) {
            if (!ranks1.get(i).equals(ranks2.get(i))) {
                return ranks1.get(i).compareTo(ranks2.get(i));
            }
        }

        return 0;
    }
}
