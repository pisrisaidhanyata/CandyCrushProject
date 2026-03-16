package candycrush;

import java.util.Scanner;

// Main class controlling the game
public class MainGame {

    public static void main(String[] args) {

        // Scanner object to take user input
        Scanner sc = new Scanner(System.in);

        // Creating objects for different game components
        UndoStack undo = new UndoStack();      // Handles undo operations using Stack
        ScoreManager score = new ScoreManager(); // Manages level scores
        Leaderboard board = new Leaderboard(); // Maintains leaderboard using Priority Queue
        LifeManager life = new LifeManager();  // Manages player lives using Queue

        // Taking player name as input
        System.out.print("Enter Player Name: ");
        String player = sc.nextLine();

        // Starting message
        System.out.println("\nCandy Crush Midnight Challenge Started");

        // Infinite loop to keep the game running until user exits
        while (true) {

            // Display menu options
            System.out.println("\n------ MENU ------");
            System.out.println("1 Start Level");        // Add level and score
            System.out.println("2 Lose Life");          // Decrease life
            System.out.println("3 Refill Life");        // Refill life from queue
            System.out.println("4 Undo Last Move");     // Undo previous move
            System.out.println("5 Show Scores");        // Display level scores
            System.out.println("6 Show Leaderboard");   // Display highest score player
            System.out.println("7 Exit");               // Exit game

            // Taking user choice
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            // Switch case to perform actions based on user choice
            switch (ch) {

                case 1:

                    // Input level number
                    System.out.print("Enter Level: ");
                    int level = sc.nextInt();

                    // Input score achieved in that level
                    System.out.print("Enter Score: ");
                    int scv = sc.nextInt();

                    // Store score in ScoreManager
                    score.addScore(level, scv);

                    // Push move into stack for undo feature
                    undo.addMove(level, scv);

                    break;

                case 2:

                    // Player loses a life
                    life.loseLife();

                    // Display remaining lives
                    life.showLives();
                    break;

                case 3:

                    // Refill life from queue
                    life.refillLife();

                    // Display updated lives
                    life.showLives();
                    break;

                case 4:

                    // Undo last move using stack
                    Move m = undo.undo();

                    // If a move exists, remove last score
                    if (m != null) {

                        score.removeLastScore();

                        // Display undo message
                        System.out.println("Last move undone (Level " + m.level + ")");
                    }

                    break;

                case 5:

                    // Show level-wise scores
                    score.showScores();
                    break;

                case 6:

                    // Add player's highest score to leaderboard
                    board.addScore(player, score.highestScore());

                    // Display leaderboard
                    board.showLeaderboard();
                    break;

                case 7:

                    // Exit the game
                    System.out.println("Game Ended");
                    return;

                default:

                    // If invalid option is entered
                    System.out.println("Invalid Choice");
            }
        }
    }
}