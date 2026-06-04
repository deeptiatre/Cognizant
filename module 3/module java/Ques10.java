import java.util.Scanner;
import java.util.Random;

public class Ques10 {
    public static void main(String[] args) {
        Random random = new Random();
        int targetNumber = random.nextInt(100) + 1;
        Scanner scanner = new Scanner(System.in);
        int guess;
        int attempts = 0;
        
        System.out.println("I have chosen a number between 1 and 100. Guess it!");
        
        do {
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();
            attempts++;
            
            if (guess > targetNumber) {
                System.out.println("Too high!");
            } else if (guess < targetNumber) {
                System.out.println("Too low!");
            } else {
                System.out.println("Congratulations! You guessed correctly in " + attempts + " attempts.");
            }
        } while (guess != targetNumber);
        
        scanner.close();
    }
}
