package game.context;

import game.player.Player;
import poker.card.Card;
import poker.deck.Deck;
import poker.hand.HandType;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class GameView {

    public void printStartGameMessage() {
        System.out.println("******\tGra w pokera\t******\n");
    }

    public void printDeck(String message, Deck deck) {
        System.out.println(message + deck.toString());
    }

    public void printHand(String playerName, Set<Card> hand) {
        System.out.println("Karty gracza " + playerName+ ": " + hand);
    }

    public void printExchangeMessage(String playerName) {
        System.out.println("\n*** Ruch gracza " + playerName);
    }

    public void printGameResult(String playerName, HandType handType, Set<Card> hand) {
        System.out.println("Wynika gracza: " + playerName + " to: " + handType + ". : " + hand);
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
