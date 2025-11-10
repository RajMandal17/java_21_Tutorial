/**
 * Exercise 11: Yield Keyword Introduction
 * Difficulty: Medium
 * 
 * Learn: Use yield for multi-line case blocks
 */
public class Exercise11 {
    
    // TODO: Complete this method using switch expression with yield
    // Calculate bonus: Manager=20%, Engineer=15%, Analyst=10%, Others=5%
    // Use yield to calculate: salary * bonusPercentage / 100
    public static double calculateBonus(String role, double salary) {
        // Write your code here
        return 0.0;
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(calculateBonus("Manager", 5000));   // Should print: 1000.0
        System.out.println(calculateBonus("Engineer", 4000));  // Should print: 600.0
        System.out.println(calculateBonus("Analyst", 3000));   // Should print: 300.0
        System.out.println(calculateBonus("Intern", 2000));    // Should print: 100.0
    }
}
