package poker.card;

public record Card(Suit suit, FaceCard faceCard, Rank rank) {

    @Override
    public String toString() {
        return faceCard.sign + suit.sign;
    }
}
