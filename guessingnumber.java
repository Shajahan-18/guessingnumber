import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    static Scanner sc = new Scanner(System.in);

    public static void guessingGame() {

        System.out.println("=== Number Guessing Game ===");
        System.out.println("I'm thinking of a number between 1 and 100.\n");

        Random random = new Random();
        int secret = random.nextInt(100) + 1;

        int attempts = 0;
        int maxAttempts = 10;

        while (attempts < maxAttempts) {

            System.out.print("Attempt " + (attempts + 1) + "/" + maxAttempts + " - Your guess: ");

            // Validate input
            if (!sc.hasNextInt()) {
                System.out.println("Please enter a whole number.\n");
                sc.next();
                continue;
            }

            int guess = sc.nextInt();

            if (guess < 1 || guess > 100) {
                System.out.println("Please guess a number between 1 and 100.\n");
                continue;
            }

            attempts++;

            if (guess < secret) {
                System.out.println("Too low! Try higher.\n");
            } 
            else if (guess > secret) {
                System.out.println("Too high! Try lower.\n");
            } 
            else {
                System.out.println("Correct! You guessed it in " + attempts + " attempt(s). Well done!\n");
                return;
            }
        }

        System.out.println("Out of attempts! The number was " + secret + ". Better luck next time!\n");
    }

    public static boolean playAgain() {

        while (true) {

            System.out.print("Play again? (yes/no): ");

            String choice = sc.next().toLowerCase();

            if (choice.equals("yes") || choice.equals("y")) {
                return true;
            } 
            else if (choice.equals("no") || choice.equals("n")) {
                return false;
            } 
            else {
                System.out.println("Please type yes or no.");
            }
        }
    }

    public static void main(String[] args) {

        while (true) {

            guessingGame();

            if (!playAgain()) {
                System.out.println("Thanks for playing. Goodbye!");
                break;
            }
        }

        sc.close();
    }
}
