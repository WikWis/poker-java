package game.view;

import game.player.Player;
import poker.deck.base.Deck;

import java.util.Scanner;

public class GameView {

    public void printStartGameMessage() {
        System.out.println("******\tGra w pokera\t******\n");
    }

    public void printDeck(String message, Deck deck) {
        System.out.println(message + deck.toString());
    }

    public void printPlayerHand(Player player) {
        String cardFaceCard = String.join(", ",
                player.hand().stream()
                        .map(Object::toString)
                        .toList()
        );
        System.out.println("Karty gracza " + player.name() + ": [" + cardFaceCard + "]");
    }

    public Player getPlayer() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj nazwę gracza: ");
        String name = scanner.nextLine();
        return new Player(name);
    }

}
