/**
 * Exercise 08: Grade Calculator
 * Difficulty: Easy
 * 
 * Learn: Map ranges using switch expression
 */
public class Exercise08 {
    
    // TODO: Complete this method using switch expression
    // Convert numeric grade to letter grade:
    // 90-100: A, 80-89: B, 70-79: C, 60-69: D, below 60: F
    // Hint: Use grade/10 to simplify cases
    public static char getLetterGrade(int grade) {
        // Write your code here
        return 'F';
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(getLetterGrade(95));  // Should print: A
        System.out.println(getLetterGrade(82));  // Should print: B
        System.out.println(getLetterGrade(75));  // Should print: C
        System.out.println(getLetterGrade(55));  // Should print: F
    }
}
