/**
 * Exercise 24: Record-Based Expression Tree
 * Difficulty: Hard
 * 
 * Task: Build and evaluate an expression tree using records.
 * 
 * Requirements:
 * 1. Create sealed Expr interface
 * 2. Define records for numbers, variables, and operations
 * 3. Implement evaluation with context
 * 4. Implement toString() for expression display
 * 
 * Expected Output:
 * Expression: ((x + 5) * (y - 2))
 * With x=10, y=7: Result = 75.0
 * With x=3, y=4: Result = 16.0
 */
import java.util.*;

public class Exercise24 {
    // TODO: Define sealed Expr interface
    sealed interface Expr permits Num, Var, Add, Sub, Mul, Div {}
    
    // TODO: Define expression records
    
    public static double eval(Expr expr, Map<String, Double> context) {
        // TODO: Evaluate expression with pattern matching
        return 0.0;
    }
    
    public static String exprToString(Expr expr) {
        // TODO: Convert expression to string
        return "";
    }
    
    public static void main(String[] args) {
        // TODO: Build expression: (x + 5) * (y - 2)
        
        // TODO: Evaluate with different contexts
    }
}
