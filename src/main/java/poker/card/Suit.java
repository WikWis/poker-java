package poker.card;

public enum Suit {
    Clubs("♣"),
    Diamonds("♦"),
    Hearts("♥"),
    Spades("♠");

    public final String sign;

    Suit(String sign) {
        this.sign = sign;
    }
}
