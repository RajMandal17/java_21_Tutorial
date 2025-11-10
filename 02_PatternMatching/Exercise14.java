/**
 * Exercise 14: Employee Record Pattern
 * Difficulty: Medium
 * 
 * Learn: Record patterns with conditional logic
 */
public class Exercise14 {
    
    record Employee(String name, int age, double salary) {}
    
    // TODO: Complete this method using record pattern with guards
    // Employee with salary > 100000 -> "High earner: " + name
    // Employee with salary > 50000 -> "Mid earner: " + name
    // Employee with salary <= 50000 -> "Entry level: " + name
    // Others -> "Not an employee"
    public static String classifyEmployee(Object obj) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(classifyEmployee(new Employee("Alice", 30, 120000)));  // Should print: High earner: Alice
        System.out.println(classifyEmployee(new Employee("Bob", 25, 60000)));     // Should print: Mid earner: Bob
        System.out.println(classifyEmployee(new Employee("Charlie", 22, 40000))); // Should print: Entry level: Charlie
    }
}
