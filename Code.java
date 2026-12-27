import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        String again;

        System.out.println("===== Number Guessing Game =====");
        do {
            int secret = random.nextInt(100) + 1;   // 1 to 100
            int guess = 0;
            int count = 0;
            System.out.println("\nI picked a number between 1 and 100.");

            while (guess != secret) {
                System.out.print("Your guess: ");
                try {
                    guess = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Enter a whole number.");
                    continue;
                }
                if (guess < 1 || guess > 100) {
                    System.out.println("Number must be from 1 to 100.");
                    continue;
                }

                count++;   // valid guess matrame count avuthundi
                if (guess > secret) {
                    System.out.println("Too high!  Guesses so far: " + count);
                } else if (guess < secret) {
                    System.out.println("Too low!   Guesses so far: " + count);
                }
            }

            System.out.println("Congratulations! " + secret + " is correct.");
            System.out.println("Total guesses: " + count);

            System.out.print("Play again? (y/n): ");
            again = sc.nextLine().trim();
        } while (again.equalsIgnoreCase("y"));

        System.out.println("Thanks for playing!");
        sc.close();
    }
}
