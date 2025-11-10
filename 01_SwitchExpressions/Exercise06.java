/**
 * Exercise 06: Character Switch
 * Difficulty: Easy
 * 
 * Learn: Use switch expression with char type
 */
public class Exercise06 {
    
    // TODO: Complete this method using switch expression
    // Return "Vowel" for a,e,i,o,u (both uppercase and lowercase)
    // Return "Consonant" for other letters
    public static String getLetterType(char letter) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(getLetterType('a'));  // Should print: Vowel
        System.out.println(getLetterType('E'));  // Should print: Vowel
        System.out.println(getLetterType('b'));  // Should print: Consonant
        System.out.println(getLetterType('Z'));  // Should print: Consonant
    }
}
