package game.view;

import game.player.Player;
import poker.deck.base.Deck;

import java.util.ArrayList;
import java.util.List;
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

    public void printExchangeMessage(String playerName) {
        System.out.println("\n***Ruch gracza " + playerName);
    }

    public int getNumberToExchange() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj liczbę kart do wymiany: ");
        return scanner.nextInt();
    }

    public List<Integer> getCardIdListToExchange(int numberToExchange) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();

        System.out.println("Wskaż karty do wymiany: ");

        for (int i = 0; i < numberToExchange; i++) {
            int number = scanner.nextInt();
            list.add(number);
        }

        return list;
    }

    public Player getPlayer() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj nazwę gracza: ");
        String name = scanner.nextLine();
        return new Player(name);
    }

}
