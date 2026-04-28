package poker.card;

public enum Suit {
    CLUBS("♣"),
    DIAMONDS("♦"),
    HEARTS("♥"),
    SPADES("♠");

    public final String sign;

    Suit(String sign) {
        this.sign = sign;
    }
}
