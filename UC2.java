// UC2: Randomly decide who plays first and assign symbols

import java.util.Random;

public class UC2 {
    public static void main(String[] args) {
        
        String player1 = "Player";
        String player2 = "Computer";

        char symbol1, symbol2;
        String currentPlayer;

        Random random = new Random();
        int toss = random.nextInt(2);   // 0 or 1

        if (toss == 0) {
            currentPlayer = player1;
            symbol1 = 'X';
            symbol2 = 'O';
        } else {
            currentPlayer = player2;
            symbol1 = 'O';
            symbol2 = 'X';
        }

        System.out.println("Game Started!");
        System.out.println(player1 + " Symbol: " + symbol1);
        System.out.println(player2 + " Symbol: " + symbol2);
        System.out.println(currentPlayer + " will play first.");
    }
}