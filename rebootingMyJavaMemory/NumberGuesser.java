package rebootingMyJavaMemory; // Folder name where this file lives
import java.util.Random; // Bring in the tool that picks random numbers
import java.util.Scanner; // Bring in the tool that reads what the user types

public class NumberGuesser { // Start of the program file
    public static void main(String[] args) { // Java starts running from right here
       Scanner scanner = new Scanner(System.in); // Turn on keyboard reading
        Random random = new Random(); // Set up the random number picker
        int secretGuess = random.nextInt(1, 101); // Pick the secret number (101 is left out, so it's 1 to 100)
        int guessCounter = 0; // Start counting tries from zero

         System.out.print("I'm thinking of a number between 1 and 100.\nYou have 7 attempts. ");

        


        
       while (guessCounter < 7) { // Keep looping as long as they haven't hit 7 tries yet
        guessCounter += 1; // Add 1 to the try count
        
    int userInput = readGuess(scanner);
    if (secretGuess == userInput) { // Did they nail the secret number?
        System.out.println("Correct! you got it in " + guessCounter + " guesses."); // Celebrate and show how many tries it took
        break; // Stop the game loop right now since they won
    } else if (guessCounter >= 7) { // Missed it, and that was their 7th try?
        System.out.println("Sorry, you've used all your attempts. The number was " + secretGuess); // Game over, reveal the answer
        break; // Stop the game loop right now since tries are up
    } else if (userInput < secretGuess) { // Guess was smaller than the answer?
        System.out.println("Too low!"); // Nudge them to guess bigger next round
    } else { // Only option left: guess was bigger than the answer
        System.out.println("Too high!"); // Nudge them to guess smaller next round
    }
}
scanner.close(); // Shut down keyboard reading since the game is done
    }
    private static int readGuess(Scanner scanner) {
    while (true) {
          
        System.out.print("Guess>>> "); // Ask for a guess and move to the next line
       if (!scanner.hasNextInt()) { // If what they typed isn't a whole number, trap them in here
            String badInput = scanner.next(); // Grab the bad word so it doesn't get stuck forever
            System.out.println( badInput + " is not a number. Try again."); // Tell them to type a real number
            continue;
        }
        int guess = scanner.nextInt(); // 3. read the int
        if (guess >= 1 && guess <= 100) { // 4. within 1 to 100? return it
            return guess;
        } else { // 5. otherwise, say it's out of range
            System.out.println(guess + " is out of range. Please guess a number between 1 and 100.");
        }
    }
}
}
