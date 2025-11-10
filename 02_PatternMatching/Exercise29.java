/**
 * Exercise 29: Compiler AST Pattern Matching
 * Difficulty: Hard
 * 
 * Learn: Abstract Syntax Tree manipulation
 */
import java.util.*;

public class Exercise29 {
    
    sealed interface Stmt permits VarDecl, Assignment, IfStmt, WhileStmt, Block {}
    record VarDecl(String name, Expr init) implements Stmt {}
    record Assignment(String name, Expr value) implements Stmt {}
    record IfStmt(Expr condition, Stmt thenBranch, Stmt elseBranch) implements Stmt {}
    record WhileStmt(Expr condition, Stmt body) implements Stmt {}
    record Block(List<Stmt> statements) implements Stmt {}
    
    sealed interface Expr permits Literal, Variable, Binary {}
    record Literal(int value) implements Expr {}
    record Variable(String name) implements Expr {}
    record Binary(Expr left, String op, Expr right) implements Expr {}
    
    // TODO: Complete this method using pattern matching
    // Count occurrences of a variable in statements:
    // VarDecl -> count in init expression + 1 (for declaration)
    // Assignment -> count in value expression
    // IfStmt -> count in condition + thenBranch + elseBranch
    // WhileStmt -> count in condition + body
    // Block -> sum of counts in all statements
    // Literal -> 0
    // Variable with matching name -> 1
    // Variable with different name -> 0
    // Binary -> count in left + count in right
    public static int countVariableUsage(String varName, Stmt stmt) {
        // Write your code here
        return 0;
    }
    
    // Helper method to count in expressions
    private static int countInExpr(String varName, Expr expr) {
        // Write your code here
        return 0;
    }
    
    public static void main(String[] args) {
        // Test case: int x = 5; x = x + 10;
        Block program = new Block(List.of(
            new VarDecl("x", new Literal(5)),
            new Assignment("x", new Binary(new Variable("x"), "+", new Literal(10)))
        ));
        
        System.out.println(countVariableUsage("x", program));  
        // Should print: 3 (declaration, left side of +, assignment target)
    }
}
