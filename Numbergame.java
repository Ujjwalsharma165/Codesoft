import java.util.Random;
import java.util.Scanner;

public class Numbergame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int score = 0;
        char choice;

        do {
            int num = r.nextInt(100) + 1;
            int guess;
            int attempts = 0;

            System.out.println("Guess a number between 1 and 100");

            while (attempts < 10) {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess == num) {
                    System.out.println("Correct! You guessed the number.");
                    score++;
                    break;
                } else if (guess > num) {
                    System.out.println("Too High");
                } else {
                    System.out.println("Too Low");
                }
            }

            if (attempts == 10) {
                System.out.println("You lost! Number was " + num);
            }

            System.out.println("Score = " + score);
            System.out.print("Play again? (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        System.out.println("Final Score = " + score);

        sc.close();
    }
}