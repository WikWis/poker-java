package app;

import game.engine.GameEngine;
import game.engine.HandEvaluator;
import game.engine.PlayerManager;
import game.view.GameView;
import poker.card.*;
import poker.deck.StandardDeck;
import poker.deck.base.Deck;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    static void main() {
        GameEngine engine = GameEngine.builder()
                .playerManager(new PlayerManager())
                .view(new GameView())
                .deck(new StandardDeck(Deck.ShortDeck))
                .build();

        HandEvaluator evaluator = new HandEvaluator();

        Set<Card> royalFlush = new TreeSet<>(new CardComparator());
        royalFlush.add(new Card(Suit.CLUBS, FaceCard.ACE, Rank.ACE));
        royalFlush.add(new Card(Suit.CLUBS, FaceCard.KING, Rank.KING));
        royalFlush.add(new Card(Suit.CLUBS, FaceCard.QUEEN, Rank.QUEEN));
        royalFlush.add(new Card(Suit.CLUBS, FaceCard.JACK, Rank.JACK));
        royalFlush.add(new Card(Suit.CLUBS, FaceCard.TEN, Rank.TEN));

        Set<Card> straightFlush = new TreeSet<>(new CardComparator());
        straightFlush.add(new Card(Suit.CLUBS, FaceCard.NINE, Rank.NINE));
        straightFlush.add(new Card(Suit.CLUBS, FaceCard.EIGHT, Rank.EIGHT));
        straightFlush.add(new Card(Suit.CLUBS, FaceCard.SEVEN, Rank.SEVEN));
        straightFlush.add(new Card(Suit.CLUBS, FaceCard.SIX, Rank.SIX));
        straightFlush.add(new Card(Suit.CLUBS, FaceCard.FIVE, Rank.FIVE));


        Set<Card> fourOfAKind = new TreeSet<>(new CardComparator());
        fourOfAKind.add(new Card(Suit.CLUBS, FaceCard.NINE, Rank.NINE));
        fourOfAKind.add(new Card(Suit.HEARTS, FaceCard.NINE, Rank.NINE));
        fourOfAKind.add(new Card(Suit.DIAMONDS, FaceCard.NINE, Rank.NINE));
        fourOfAKind.add(new Card(Suit.SPADES, FaceCard.FIVE, Rank.FIVE));
        fourOfAKind.add(new Card(Suit.CLUBS, FaceCard.FIVE, Rank.FIVE));

        Set<Card> threeOfAKind = new TreeSet<>(new CardComparator());
        threeOfAKind.add(new Card(Suit.CLUBS, FaceCard.NINE, Rank.NINE));
        threeOfAKind.add(new Card(Suit.HEARTS, FaceCard.NINE, Rank.NINE));
        threeOfAKind.add(new Card(Suit.DIAMONDS, FaceCard.NINE, Rank.NINE));
        threeOfAKind.add(new Card(Suit.SPADES, FaceCard.FIVE, Rank.FIVE));
        threeOfAKind.add(new Card(Suit.CLUBS, FaceCard.FOUR, Rank.FOUR));

        Set<Card> twoPair = new TreeSet<>(new CardComparator());
        twoPair.add(new Card(Suit.CLUBS, FaceCard.NINE, Rank.NINE));
        twoPair.add(new Card(Suit.HEARTS, FaceCard.NINE, Rank.NINE));
        twoPair.add(new Card(Suit.DIAMONDS, FaceCard.TEN, Rank.TEN));
        twoPair.add(new Card(Suit.SPADES, FaceCard.FIVE, Rank.FIVE));
        twoPair.add(new Card(Suit.CLUBS, FaceCard.FOUR, Rank.FOUR));

        System.out.println(evaluator.evaluate(royalFlush));
        System.out.println(evaluator.evaluate(straightFlush));
        System.out.println(evaluator.evaluate(fourOfAKind));
        System.out.println(evaluator.evaluate(threeOfAKind));
        System.out.println(evaluator.evaluate(twoPair));

        engine.start();
    }
}
