package candycrush;

import java.util.PriorityQueue;

// Player class to store name and score
class Player {

    String name;
    int score;

    Player(String name, int score) {
        this.name = name;
        this.score = score;
    }
}

// Leaderboard using PriorityQueue
public class Leaderboard {

    PriorityQueue<Player> pq =
            new PriorityQueue<>((a, b) -> b.score - a.score);

    // Add player score
    public void addScore(String name, int score) {

        pq.add(new Player(name, score));
    }

    // Show top player
    public void showLeaderboard() {

        Player p = pq.peek();

        if (p != null) {

            System.out.println("\nLeaderboard");
            System.out.println(p.name + " - " + p.score);
        } else {
            System.out.println("No scores yet");
        }
    }
}