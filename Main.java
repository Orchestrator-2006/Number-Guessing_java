
import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int secretNumber = rand.nextInt(100) + 1;
        int attempts = 1;
        int guess;

        System.out.println("======= Number Guessing Game =======");
        System.out.println("I have selected a number between 1 and 100.");
        System.out.println("Try to guess it!");

        // First guess
        System.out.print("Enter your guess: ");

        while (true) {

            // Check whether input is an integer
            if (sc.hasNextInt()) {
                guess = sc.nextInt();

                // Check whether number is between 1 and 100
                if (guess >= 1 && guess <= 100) {
                    break;
                } else {
                    System.out.println("Please enter a number between 1 and 100.");
                }

            } else {
                System.out.println("Invalid input! Please enter a valid number.");
                sc.next();
            }

            System.out.print("Try again: ");
        }

        // Main guessing loop
        while (guess != secretNumber) {

            if (guess > secretNumber) {
                System.out.println("Too High! Try again.");
            } else {
                System.out.println("Too Low! Try again.");
            }

            System.out.print("Enter your next guess: ");

            // Validate next guess
            while (true) {

                if (sc.hasNextInt()) {
                    guess = sc.nextInt();

                    if (guess >= 1 && guess <= 100) {
                        break;
                    } else {
                        System.out.println("Please enter a number between 1 and 100.");
                    }

                } else {
                    System.out.println("Invalid input! Please enter a valid number.");
                    sc.next();
                }

                System.out.print("Try again: ");
            }

            attempts++;
        }

        System.out.println("Congratulations! Correct Guess!");
        System.out.println("Total attempts: " + attempts);

        sc.close();
    }
}
