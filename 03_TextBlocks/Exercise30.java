/**
 * Exercise 30: Template Engine Implementation
 * Difficulty: Hard
 * 
 * Task: Build a simple template engine that processes text blocks with placeholders.
 * 
 * Requirements:
 * 1. Create a template processor class
 * 2. Support variable substitution {{variable}}
 * 3. Support loops {{#each items}}...{{/each}}
 * 4. Support conditionals {{#if condition}}...{{/if}}
 * 5. Process nested structures
 * 
 * Expected Output: Processed template with all substitutions made
 */
public class Exercise30 {
    static class TemplateEngine {
        // TODO: Implement template processing methods
        
        public String process(String template, java.util.Map<String, Object> context) {
            // TODO: Replace variables {{variable}}
            // TODO: Process loops {{#each items}}
            // TODO: Process conditionals {{#if condition}}
            return template;
        }
    }
    
    public static void main(String[] args) {
        String template = """
            # User Report
            
            Hello {{userName}}!
            
            {{#if isPremium}}
            You are a premium member with {{points}} points.
            {{/if}}
            
            Your recent orders:
            {{#each orders}}
            - Order #{{id}}: {{product}} - ${{price}}
            {{/each}}
            
            Thank you for your business!
            """;
        
        // TODO: Create context with data
        java.util.Map<String, Object> context = new java.util.HashMap<>();
        context.put("userName", "Alice");
        context.put("isPremium", true);
        context.put("points", 1500);
        
        java.util.List<java.util.Map<String, Object>> orders = new java.util.ArrayList<>();
        // TODO: Add order data
        
        context.put("orders", orders);
        
        // TODO: Process template
        TemplateEngine engine = new TemplateEngine();
        String result = engine.process(template, context);
        
        System.out.println(result);
    }
}
