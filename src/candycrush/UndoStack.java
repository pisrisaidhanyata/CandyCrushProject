package candycrush;

import java.util.Stack;

// Manages undo operations using Stack
public class UndoStack {

    Stack<Move> stack = new Stack<>();

    // Add move to stack
    public void addMove(int level, int score) {
        stack.push(new Move(level, score));
    }

    // Undo last move
    public Move undo() {

        if (!stack.isEmpty()) {
            return stack.pop();
        }

        System.out.println("No move to undo.");   
        return null;
    }
}