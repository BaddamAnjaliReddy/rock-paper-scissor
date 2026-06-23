import java.util.Random;
import java.util.Scanner;

/**
 * Rock Paper Scissors Game - Core Java Implementation
 * A console-based game where player competes against computer
 * 
 * Features:
 * - Input validation
 * - Score tracking
 * - Win percentage calculation
 * - Game loop with continue option
 * - Final results display
 */
public class RockPaperScissors {
    
    // Constants for game choices
    private static final String ROCK = "Rock";
    private static final String PAPER = "Paper";
    private static final String SCISSORS = "Scissors";
    
    // Score variables
    private static int playerScore = 0;
    private static int computerScore = 0;
    private static int totalGames = 0;
    
    // Random number generator for computer choice
    private static Random random = new Random();
    // Scanner for user input
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   ROCK PAPER SCISSORS - JAVA GAME");
        System.out.println("========================================");
        System.out.println();
        
        boolean playGame = true;
        
        while (playGame) {
            // Display game menu
            displayMenu();
            
            // Get player choice
            String playerChoice = getPlayerChoice();
            
            // Check if player wants to exit
            if (playerChoice == null) {
                break;
            }
            
            // Get computer choice
            String computerChoice = getComputerChoice();
            
            // Display choices
            displayChoices(playerChoice, computerChoice);
            
            // Determine winner and update scores
            determineWinner(playerChoice, computerChoice);
            
            // Display current scores
            displayScores();
            
            // Ask if player wants to continue
            playGame = askContinue();
        }
        
        // Display final results
        displayFinalResults();
        
        // Close scanner
        scanner.close();
        
        System.out.println("Thank you for playing! Goodbye!");
    }
    
    /**
     * Displays the game menu with choices
     */
    private static void displayMenu() {
        System.out.println("--- NEW GAME ---");
        System.out.println("Choose your weapon:");
        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");
        System.out.println("4. Exit Game");
        System.out.println();
    }
    
    /**
     * Gets and validates player choice
     * @return Player's choice (Rock, Paper, or Scissors) or null if exiting
     */
    private static String getPlayerChoice() {
        int choice = 0;
        boolean validInput = false;
        
        while (!validInput) {
            System.out.print("Enter your choice (1-4): ");
            
            try {
                choice = Integer.parseInt(scanner.nextLine());
                
                if (choice >= 1 && choice <= 4) {
                    validInput = true;
                } else {
                    System.out.println("Invalid input! Please enter a number between 1 and 4.");
                    System.out.println();
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
                System.out.println();
            }
        }
        
        // Handle exit option
        if (choice == 4) {
            return null;
        }
        
        // Convert number to choice string
        switch (choice) {
            case 1:
                return ROCK;
            case 2:
                return PAPER;
            case 3:
                return SCISSORS;
            default:
                return ROCK; // Default fallback
        }
    }
    
    /**
     * Generates random computer choice
     * @return Computer's choice (Rock, Paper, or Scissors)
     */
    private static String getComputerChoice() {
        // Generate random number between 0 and 2
        int randomNum = random.nextInt(3);
        
        switch (randomNum) {
            case 0:
                return ROCK;
            case 1:
                return PAPER;
            case 2:
                return SCISSORS;
            default:
                return ROCK; // Default fallback
        }
    }
    
    /**
     * Displays both player and computer choices
     * @param playerChoice Player's choice
     * @param computerChoice Computer's choice
     */
    private static void displayChoices(String playerChoice, String computerChoice) {
        System.out.println();
        System.out.println("========================================");
        System.out.println("Your choice: " + playerChoice);
        System.out.println("Computer's choice: " + computerChoice);
        System.out.println("========================================");
        System.out.println();
    }
    
    /**
     * Determines the winner and updates scores
     * @param playerChoice Player's choice
     * @param computerChoice Computer's choice
     */
    private static void determineWinner(String playerChoice, String computerChoice) {
        totalGames++;
        
        System.out.println("RESULT: ");
        
        // Check if choices are the same
        if (playerChoice.equals(computerChoice)) {
            System.out.println("It's a TIE! Both chose " + playerChoice);
        }
        // Player wins conditions
        else if ((playerChoice.equals(ROCK) && computerChoice.equals(SCISSORS)) ||
                 (playerChoice.equals(PAPER) && computerChoice.equals(ROCK)) ||
                 (playerChoice.equals(SCISSORS) && computerChoice.equals(PAPER))) {
            System.out.println("You WIN! " + playerChoice + " beats " + computerChoice);
            playerScore++;
        }
        // Computer wins conditions
        else {
            System.out.println("You LOSE! " + computerChoice + " beats " + playerChoice);
            computerScore++;
        }
        
        System.out.println();
    }
    
    /**
     * Displays current scores
     */
    private static void displayScores() {
        System.out.println("--- CURRENT SCORES ---");
        System.out.println("Games Played: " + totalGames);
        System.out.println("Your Score: " + playerScore);
        System.out.println("Computer Score: " + computerScore);
        
        // Calculate win percentage
        if (totalGames > 0) {
            double winPercentage = (playerScore / totalGames) * 100;
            System.out.println("Your Win Rate: " + String.format("%.2f", winPercentage) + "%");
        }
        System.out.println();
    }
    
    /**
     * Asks player if they want to continue playing
     * @return true if player wants to continue, false otherwise
     */
    private static boolean askContinue() {
        System.out.print("Want to play again? (yes/no): ");
        String response = scanner.nextLine().toLowerCase();
        
        return response.equals("yes") || response.equals("y");
    }
    
    /**
     * Displays final game results
     */
    private static void displayFinalResults() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("   FINAL RESULTS");
        System.out.println("========================================");
        System.out.println("Total Games Played: " + totalGames);
        System.out.println("Your Wins: " + playerScore);
        System.out.println("Computer Wins: " + computerScore);
        System.out.println("Ties: " + (totalGames - playerScore - computerScore));
        
        if (totalGames > 0) {
            double winPercentage = (playerScore / totalGames) * 100;
            System.out.println("Your Overall Win Rate: " + String.format("%.2f", winPercentage) + "%");
        }
        
        System.out.println();
        
        // Display final message based on performance
        if (playerScore > computerScore) {
            System.out.println("Congratulations! You are the CHAMPION!");
        } else if (playerScore < computerScore) {
            System.out.println("The computer won! Try again to beat it!");
        } else {
            System.out.println("Great match! It's an even draw!");
        }
        System.out.println("========================================");
    }
}