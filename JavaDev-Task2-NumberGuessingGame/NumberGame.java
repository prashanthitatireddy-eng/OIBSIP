import java.util.Scanner;
import java.util.Random;

public class NumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int number = rand.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;

        System.out.println("Welcome! Nenu 1-100 lo oka number anukunnanu. Guess cheyyi!");

        while (guess != number) {
            System.out.print("Nee guess enti? ");
            guess = sc.nextInt();
            attempts++;

            if (guess < number) {
                System.out.println("Konchem thakkuva cheppav, ekkuva try cheyyi!");
            } else if (guess > number) {
                System.out.println("Konchem ekkuva cheppav, thakkuva try cheyyi!");
            } else {
                System.out.println("Super! " + attempts + " attempts lo correct guess chesav!");
            }
        }
        sc.close();
    }
}
