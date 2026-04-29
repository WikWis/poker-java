package poker.deck;

import poker.card.FaceCard;
import poker.card.Rank;
import poker.card.Suit;
import poker.shuffle.Shuffle;
import poker.card.Card;

import java.util.ArrayList;
import java.util.List;

public interface Deck {

    Card draw();

    List<Card> draw(int count);

    void shuffle(Shuffle shuffleStrategy);

    int size();

    // (9, 10, Jack, Queen, King, Ace)
    List<Card> SHORT_DECK_CARDS = new ArrayList<>(List.of(
            // Clubs
            new Card(Suit.CLUBS, FaceCard.NINE, Rank.NINE),
            new Card(Suit.CLUBS, FaceCard.TEN, Rank.TEN),
            new Card(Suit.CLUBS, FaceCard.JACK, Rank.JACK),
            new Card(Suit.CLUBS, FaceCard.QUEEN, Rank.QUEEN),
            new Card(Suit.CLUBS, FaceCard.KING, Rank.KING),
            new Card(Suit.CLUBS, FaceCard.ACE, Rank.ACE),
            // Diamonds
            new Card(Suit.DIAMONDS, FaceCard.NINE, Rank.NINE),
            new Card(Suit.DIAMONDS, FaceCard.TEN, Rank.TEN),
            new Card(Suit.DIAMONDS, FaceCard.JACK, Rank.JACK),
            new Card(Suit.DIAMONDS, FaceCard.QUEEN, Rank.QUEEN),
            new Card(Suit.DIAMONDS, FaceCard.KING, Rank.KING),
            new Card(Suit.DIAMONDS, FaceCard.ACE, Rank.ACE),
            // Hearts
            new Card(Suit.HEARTS, FaceCard.NINE, Rank.NINE),
            new Card(Suit.HEARTS, FaceCard.TEN, Rank.TEN),
            new Card(Suit.HEARTS, FaceCard.JACK, Rank.JACK),
            new Card(Suit.HEARTS, FaceCard.QUEEN, Rank.QUEEN),
            new Card(Suit.HEARTS, FaceCard.KING, Rank.KING),
            new Card(Suit.HEARTS, FaceCard.ACE, Rank.ACE),
            // Spades
            new Card(Suit.SPADES, FaceCard.NINE, Rank.NINE),
            new Card(Suit.SPADES, FaceCard.TEN, Rank.TEN),
            new Card(Suit.SPADES, FaceCard.JACK, Rank.JACK),
            new Card(Suit.SPADES, FaceCard.QUEEN, Rank.QUEEN),
            new Card(Suit.SPADES, FaceCard.KING, Rank.KING),
            new Card(Suit.SPADES, FaceCard.ACE, Rank.ACE)
    ));
}
