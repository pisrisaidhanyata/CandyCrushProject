package candycrush;

import java.util.*;

// Manages player lives using Queue
public class LifeManager {

    int lives = 5;

    Queue<Integer> refillQueue = new LinkedList<>();

    // Show remaining lives
    public void showLives() {

        System.out.println("Lives remaining: " + lives);
    }

    // Lose a life
    public void loseLife() {

        if (lives > 0) {

            lives--;
            refillQueue.add(1);

            System.out.println("Life lost");
        } else {
            System.out.println("No lives left");
        }
    }

    // Refill life from queue
    public void refillLife() {

        if (!refillQueue.isEmpty()) {

            refillQueue.poll();
            lives++;

            System.out.println("Life refilled");
        } else {
            System.out.println("No refill available");
        }
    }
}