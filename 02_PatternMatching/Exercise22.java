/**
 * Exercise 22: Expression Evaluator
 * Difficulty: Hard
 * 
 * Learn: Build expression tree evaluator with pattern matching
 */
public class Exercise22 {
    
    sealed interface Expr permits Const, Add, Multiply, Negate {}
    record Const(int value) implements Expr {}
    record Add(Expr left, Expr right) implements Expr {}
    record Multiply(Expr left, Expr right) implements Expr {}
    record Negate(Expr expr) implements Expr {}
    
    // TODO: Complete this method using recursive pattern matching
    // Evaluate the expression tree:
    // Const -> return value
    // Add -> evaluate left + right
    // Multiply -> evaluate left * right
    // Negate -> return -evaluate(expr)
    public static int evaluate(Expr expr) {
        // Write your code here
        return 0;
    }
    
    public static void main(String[] args) {
        // Test cases
        // 5 + 3 = 8
        System.out.println(evaluate(new Add(new Const(5), new Const(3))));  
        // Should print: 8
        
        // (2 * 3) + 4 = 10
        System.out.println(evaluate(new Add(new Multiply(new Const(2), new Const(3)), new Const(4))));  
        // Should print: 10
        
        // -(5 + 3) = -8
        System.out.println(evaluate(new Negate(new Add(new Const(5), new Const(3)))));  
        // Should print: -8
    }
}
