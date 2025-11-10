/**
 * Exercise 10: Simple Record Pattern
 * Difficulty: Easy
 * 
 * Learn: Basic record deconstruction with pattern matching
 */
public class Exercise10 {
    
    record Person(String name, int age) {}
    
    // TODO: Complete this method using pattern matching with record
    // Person -> return name + " is " + age + " years old"
    // Others -> return "Not a person"
    public static String describePerson(Object obj) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(describePerson(new Person("Alice", 25)));    // Should print: Alice is 25 years old
        System.out.println(describePerson(new Person("Bob", 30)));      // Should print: Bob is 30 years old
        System.out.println(describePerson("Not a person"));             // Should print: Not a person
    }
}
