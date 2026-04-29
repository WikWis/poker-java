package poker.hand;

public enum HandType {
    ROYAL_FLUSH("Poker Królewski", 9),
    STRAIGHT_FLUSH("Poker", 8),
    FOUR_OF_A_KIND("Kareta", 7),
    FULL_HOUSE("Full", 7),
    FLUSH("Kolor", 6),
    STRAIGHT("Strit", 5),
    THREE_OF_A_KIND("Trójka", 4),
    TWO_PAIR("2 Pary", 3),
    ONE_PAIR("Para", 2),
    HIGH_CARD("Wysoka karta", 1);

    public final String name;
    public final int value;

    HandType(String name, int value) {
        this.value = value;
        this.name = name;
    }

    @Override
    public String toString() {
        return this.name;
    }
}

