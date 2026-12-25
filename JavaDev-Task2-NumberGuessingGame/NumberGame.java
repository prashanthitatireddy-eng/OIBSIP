import java.util.Scanner;
import java.util.Random;

public class NumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int number = rand.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;

        System.out.println("Welcome! I have selected a number between 1 and 100. Guess it!");

        while (guess != number) {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            attempts++;

            if (guess < number) {
                System.out.println("Too low! Try a higher number.");
            } else if (guess > number) {
                System.out.println("Too high! Try a lower number.");
            } else { 
                System.out.println("Correct! You guessed the number");
            }
        }
        sc.close();
    }
}
