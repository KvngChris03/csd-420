import java.util.Random;
import java.util.Scanner;

/**
 * RockPaperScissors_cjc
 *
 * Simulates a single round of Rock-Paper-Scissors against the computer.
 * The computer randomly selects 1 (Rock), 2 (Paper), or 3 (Scissors),
 * the user is prompted to enter their own choice, and the program
 * displays both selections along with the result of the round.
 *
 * Christopher Craig
 * August 23, 2026
 */
public class RockPaperScissors_cjc {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        // Computer randomly picks 1, 2, or 3
        int computerChoice = random.nextInt(3) + 1;

        // Prompt the user for their choice
        int userChoice = 0;
        while (userChoice < 1 || userChoice > 3) {
            System.out.print("Enter your choice (1 = Rock, 2 = Paper, 3 = Scissors): ");
            userChoice = input.nextInt();
            if (userChoice < 1 || userChoice > 3) {
                System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }

        // Convert numeric choices into readable names
        String computerName = nameFor(computerChoice);
        String userName = nameFor(userChoice);

        // Determine the result of the round
        String result = determineResult(userChoice, computerChoice);

        // Display a clear summary of the round
        System.out.println();
        System.out.println("Computer selected: " + computerName);
        System.out.println("You selected: " + userName);
        System.out.println(result);

        input.close();
    }

    /**
     * Converts a numeric choice (1, 2, or 3) into its corresponding
     * Rock-Paper-Scissors name.
     */
    public static String nameFor(int choice) {
        switch (choice) {
            case 1:
                return "Rock";
            case 2:
                return "Paper";
            case 3:
                return "Scissors";
            default:
                return "Unknown";
        }
    }

    /**
     * Compares the user's choice against the computer's choice and
     * returns a message describing the outcome of the round.
     */
    public static String determineResult(int userChoice, int computerChoice) {
        if (userChoice == computerChoice) {
            return "It's a tie!";
        }

        boolean userWins = (userChoice == 1 && computerChoice == 3)
                || (userChoice == 2 && computerChoice == 1)
                || (userChoice == 3 && computerChoice == 2);

        return userWins ? "You win!" : "The computer wins!";
    }
}
