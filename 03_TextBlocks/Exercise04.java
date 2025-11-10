/**
 * Exercise 4: Comparing Text Blocks with Traditional Strings
 * Difficulty: Easy
 * 
 * Task: Create the same string using both traditional and text block syntax.
 * 
 * Requirements:
 * 1. Create a traditional multi-line string with \n
 * 2. Create the same string using text blocks
 * 3. Compare them using equals()
 * 
 * Expected Output:
 * Traditional: Line 1
 * Line 2
 * Line 3
 * 
 * Text Block: Line 1
 * Line 2
 * Line 3
 * 
 * Are they equal? true
 */
public class Exercise04 {
    public static void main(String[] args) {
        // TODO: Create traditional string with escape sequences
        String traditional = "";
        
        // TODO: Create text block with same content
        String textBlock = "";
        
        System.out.println("Traditional: " + traditional);
        System.out.println("\nText Block: " + textBlock);
        System.out.println("\nAre they equal? " + traditional.equals(textBlock));
    }
}
