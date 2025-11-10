/**
 * Exercise 7: Indentation Control
 * Difficulty: Easy
 * 
 * Task: Understand how closing delimiter position affects indentation.
 * 
 * Requirements:
 * 1. Create two text blocks with same content
 * 2. Position closing delimiter differently
 * 3. Observe the indentation differences
 * 
 * Expected Output:
 * Version 1:
 *     Line 1
 *     Line 2
 *     Line 3
 * 
 * Version 2:
 * Line 1
 * Line 2
 * Line 3
 */
public class Exercise07 {
    public static void main(String[] args) {
        // TODO: Create text block with indented closing delimiter
        String version1 = """
            Line 1
            Line 2
            Line 3
            """;
        
        // TODO: Create text block with left-aligned closing delimiter
        String version2 = "";
        
        System.out.println("Version 1:\n" + version1);
        System.out.println("\nVersion 2:\n" + version2);
    }
}
