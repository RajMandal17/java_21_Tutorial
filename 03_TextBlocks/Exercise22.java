/**
 * Exercise 22: HTML Table Generator
 * Difficulty: Hard
 * 
 * Task: Generate a complete HTML table with styling from data.
 * 
 * Requirements:
 * 1. Create HTML page with embedded CSS
 * 2. Generate table dynamically from array data
 * 3. Include alternating row colors
 * 4. Add responsive styling
 * 
 * Expected Output: Complete HTML page with styled table
 */
public class Exercise22 {
    static class Employee {
        String name;
        String department;
        int salary;
        
        Employee(String name, String department, int salary) {
            this.name = name;
            this.department = department;
            this.salary = salary;
        }
    }
    
    public static void main(String[] args) {
        Employee[] employees = {
            new Employee("Alice Johnson", "Engineering", 95000),
            new Employee("Bob Smith", "Marketing", 75000),
            new Employee("Carol White", "Engineering", 105000),
            new Employee("David Brown", "Sales", 85000)
        };
        
        // TODO: Generate complete HTML with CSS and table
        StringBuilder html = new StringBuilder();
        
        // TODO: Add HTML header with CSS
        html.append("""
            <!DOCTYPE html>
            <html>
            <head>
                <title>Employee Directory</title>
                <style>
                    /* TODO: Add CSS styling */
                </style>
            </head>
            <body>
            """);
        
        // TODO: Add table with employee data
        
        // TODO: Close HTML
        html.append("""
            </body>
            </html>
            """);
        
        System.out.println(html.toString());
    }
}
