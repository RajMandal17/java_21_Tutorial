/**
 * Exercise 22: Roman Numeral Converter
 * Difficulty: Hard
 * 
 * Learn: Handle complex string building logic
 */
public class Exercise22 {
    
    // TODO: Complete this method using switch expression with yield
    // Convert numbers 1-10 to Roman numerals:
    // 1:I, 2:II, 3:III, 4:IV, 5:V, 6:VI, 7:VII, 8:VIII, 9:IX, 10:X
    // For numbers > 10, return "Out of range"
    public static String toRoman(int number) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(toRoman(1));   // Should print: I
        System.out.println(toRoman(4));   // Should print: IV
        System.out.println(toRoman(9));   // Should print: IX
        System.out.println(toRoman(10));  // Should print: X
        System.out.println(toRoman(15));  // Should print: Out of range
    }
}
