package game.context;

import game.player.Player;
import game.state.flow.GameMode;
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
        System.out.println("Karty gracza " + playerName + ": " + hand);
    }

    public void printExchangeMessage(String playerName) {
        System.out.println("\n*** Ruch gracza " + playerName);
    }

    public void printGameResult(String playerName, HandType handType, Set<Card> hand) {
        System.out.println("Wynika gracza: " + playerName + " to: " + handType + ". : " + hand);
    }

    public void printGameModeList() {
        System.out.println("\nWybierz tryb gry:");
        System.out.println("1. Scenariusz gra w \"odsłonięte karty\"");
        System.out.println("2. Scenariusz reżyserowany - diagnostyczny.");
    }

    public GameMode getGameMode() {
        System.out.print("Tryb gry: ");
        Scanner scanner = new Scanner(System.in);
        int gameMode = scanner.nextInt();

        while (gameMode != 1 && gameMode != 2) {
            System.out.print("Podaj ponownie (1 lub 2): ");
            gameMode = scanner.nextInt();
        }

        return gameMode == 1 ? GameMode.OPEN_CARDS : GameMode.DIAGNOSTICS;
    }

    public int getNumberToExchange() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj liczbę kart do wymiany: ");
        int number = scanner.nextInt();

        while (number < 0 || number > 5) {
            System.out.print("Podaj liczbę w przedziale <1, 5>: ");
            number = scanner.nextInt();
        }

        return number;
    }

    public List<Integer> getCardIdListToExchange(int numberToExchange) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();

        System.out.print("Wskaż karty do wymiany: ");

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

    public List<Integer> getSelectedIdCardsByPlayer(String playerName) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();

        System.out.println("\nPodaj karty dla: " + playerName);
        for (int i = 0; i < 5; i++) {
            int number = scanner.nextInt();

            if (list.contains(number)) {
                System.out.println("Podaj inny numer karty:");
                i -= 1;
                continue;
            }

            list.add(number);
        }

        return list;
    }

}
