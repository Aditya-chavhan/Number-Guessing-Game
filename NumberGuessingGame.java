package Projects;
import java.util.*;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int number = rand.nextInt(100) + 1; // random number 1-100
        int guess = 0;
        int attempts = 0;

        System.out.println("NUMBER GUESSING GAME");
        System.out.println("Guess number between 1 to 100");

        while (attempts < 7) {

            System.out.print("Enter your guess: ");
            guess = sc.nextInt();

            attempts = attempts + 1;

            if (guess == number) {
                System.out.println("Correct! You win.");
                break;
            }
            else {
                if (guess < number) {
                    System.out.println("Too Low");
                }
                else {
                    System.out.println("Too High");
                }
            }
        }

        if (guess != number) {
            System.out.println("You lost!");
            System.out.println("Correct number was: " + number);
        }
    }
}