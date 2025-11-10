/**
 * Exercise 20: Chess Piece Movement
 * Difficulty: Medium
 * 
 * Learn: Complex logic with multiple return types
 */
public class Exercise20 {
    
    // TODO: Complete this method using switch expression
    // Return the maximum squares a piece can move in one turn:
    // Pawn: 1 (or 2 on first move, but return 1 for simplicity)
    // Knight: "L-shape" (return 0 for special case)
    // Bishop: 7 (diagonal across board)
    // Rook: 7 (straight across board)
    // Queen: 7 (any direction)
    // King: 1 (any direction)
    public static int getMaxMovement(String piece) {
        // Write your code here
        return 0;
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(getMaxMovement("Pawn"));    // Should print: 1
        System.out.println(getMaxMovement("Knight"));  // Should print: 0
        System.out.println(getMaxMovement("Queen"));   // Should print: 7
        System.out.println(getMaxMovement("King"));    // Should print: 1
    }
}
