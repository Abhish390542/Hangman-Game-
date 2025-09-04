import java.util.*;

public class HangmanGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean playAgain = true;

        // Ask both players for their names once
        System.out.print("Enter name for Player 1 (word setter): ");
        String player1 = sc.nextLine().trim();
        System.out.print("Enter name for Player 2 (guesser): ");
        String player2 = sc.nextLine().trim();

        while (playAgain) {
            // --- Player 1 enters secret word ---
            String word;
            while (true) {
                System.out.print(player1 + ", enter the secret word (letters only): ");
                word = sc.nextLine().trim().toLowerCase();
                if (word.isEmpty()) {
                    System.out.println("Empty input. Please enter a word.");
                    continue;
                }
                if (!word.matches("[a-zA-Z]+")) {
                    System.out.println("Invalid characters entered! Please use letters only (no numbers, spaces or special characters).");
                    continue;
                }
                break;
            }

            clearScreen(); // hide word from player2

            // --- Setup game state ---
            char[] progress = new char[word.length()];
            Arrays.fill(progress, '_');
            int lives = 4;
            Set<Character> guessedLetters = new HashSet<>();

            // --- Player 2 guesses ---
            while (lives > 0 && new String(progress).contains("_")) {
                System.out.println("\nWord: " + String.valueOf(progress));
                System.out.println("Lives left: " + lives);

                char guessChar;
                // validate guess
                while (true) {
                    System.out.print(player2 + ", guess a letter: ");
                    String guessLine = sc.nextLine().trim().toLowerCase();

                    if (guessLine.length() != 1) {
                        System.out.println("Invalid input! Enter exactly one letter.");
                        continue;
                    }

                    guessChar = guessLine.charAt(0);
                    if (!Character.isLetter(guessChar)) {
                        System.out.println("Invalid characters entered! Please enter a letter (a-z).");
                        continue;
                    }

                    if (guessedLetters.contains(guessChar)) {
                        System.out.println("You already guessed '" + guessChar + "'. Try another.");
                        continue;
                    }

                    guessedLetters.add(guessChar);
                    break;
                }

                // Check if guess is correct
                boolean correct = false;
                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == guessChar) {
                        progress[i] = guessChar;
                        correct = true;
                    }
                }

                if (correct) {
                    System.out.println("Good guess!");
                } else {
                    lives--;
                    System.out.println("Wrong guess!");
                }
            }

            // --- Round result ---
            if (new String(progress).equals(word)) {
                System.out.println("\n🎉 " + player2 + " guessed the word: " + word);
            } else {
                System.out.println("\n❌ Out of lives! The word was: " + word);
                System.out.println(player1 + " wins this round!");
            }

            // --- Continue? ---
            System.out.print("\nDo you want to play another round (swap roles)? (yes/no): ");
            String answer = sc.nextLine().trim();
            if (answer.equalsIgnoreCase("yes")) {
                // swap player roles
                String temp = player1;
                player1 = player2;
                player2 = temp;
            } else {
                playAgain = false;
                System.out.println("Game Over. Thanks for playing, " + player1 + " and " + player2 + "!");
            }
        }

        sc.close();
    }

    private static void clearScreen() {
        for (int i = 0; i < 30; i++) System.out.println();
    }
}
