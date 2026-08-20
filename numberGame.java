import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        char playAgain;

        System.out.println("=================================");
        System.out.println("       WELCOME TO NUMBER GAME");
        System.out.println("=================================");

        do {
            int number = random.nextInt(100) + 1;
            int guess;
            int attempts = 0;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("Try to guess the number!");

            do {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess > number) {
                    System.out.println("Too high! Try again.");
                } 
                else if (guess < number) {
                    System.out.println("Too low! Try again.");
                } 
                else {
                    System.out.println("Correct! You guessed the number.");
                    System.out.println("Number of attempts: " + attempts);

                    int score = Math.max(100 - (attempts - 1) * 10, 10);
                    totalScore += score;

                    System.out.println("Your score for this round: " + score);
                }

            } while (guess != number);

            System.out.print("\nDo you want to play another round? (Y/N): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'Y' || playAgain == 'y');

        System.out.println("\n=================================");
        System.out.println("          GAME OVER");
        System.out.println("=================================");
        System.out.println("Your total score: " + totalScore);
        System.out.println("Thank you for playing!");

        sc.close();
    }
}