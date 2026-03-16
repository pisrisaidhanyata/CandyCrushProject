package candycrush;

import java.util.*;

// Manages level scores using ArrayList
public class ScoreManager {

    ArrayList<Move> scores = new ArrayList<>();

    // Add new score
    public void addScore(int level, int score) {

        scores.add(new Move(level, score));
        System.out.println("Level " + level + " completed with score " + score);
    }

    // Remove last score when undo happens
    public void removeLastScore() {

        if (!scores.isEmpty()) {
            scores.remove(scores.size() - 1);
        }
    }

    // Find highest score
    public int highestScore() {

        int max = 0;

        for (Move m : scores) {

            if (m.score > max) {
                max = m.score;
            }
        }

        return max;
    }

    // Display scores
    public void showScores() {

        Collections.sort(scores, (a, b) -> a.level - b.level);

        System.out.println("\nLevel Score Summary");

        for (Move m : scores) {
            System.out.println("Level " + m.level + " -> " + m.score);
        }
    }
}