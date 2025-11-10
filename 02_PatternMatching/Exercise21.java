/**
 * Exercise 21: Nested Record Pattern Matching
 * Difficulty: Hard
 * 
 * Learn: Deconstruct nested records with pattern matching
 */
public class Exercise21 {
    
    record Address(String street, String city, String zipCode) {}
    record Person(String name, int age, Address address) {}
    
    // TODO: Complete this method using nested record patterns
    // Extract and return: name + " lives in " + city + ", " + zipCode
    // If not a Person, return "Invalid data"
    public static String extractLocation(Object obj) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        Person person = new Person("Alice", 30, new Address("123 Main St", "NYC", "10001"));
        System.out.println(extractLocation(person));  
        // Should print: Alice lives in NYC, 10001
        
        Person person2 = new Person("Bob", 25, new Address("456 Oak Ave", "LA", "90001"));
        System.out.println(extractLocation(person2));  
        // Should print: Bob lives in LA, 90001
    }
}
