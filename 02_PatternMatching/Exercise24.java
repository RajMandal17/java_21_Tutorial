/**
 * Exercise 24: Binary Tree Pattern Matching
 * Difficulty: Hard
 * 
 * Learn: Tree traversal with pattern matching
 */
public class Exercise24 {
    
    sealed interface Tree permits Leaf, Node {}
    record Leaf(int value) implements Tree {}
    record Node(Tree left, Tree right) implements Tree {}
    
    // TODO: Complete this method using pattern matching
    // Calculate sum of all leaf values in the tree
    // Leaf -> return value
    // Node -> return sum of left tree + sum of right tree
    public static int sumTree(Tree tree) {
        // Write your code here
        return 0;
    }
    
    // TODO: Complete this method using pattern matching
    // Count total number of leaves in the tree
    public static int countLeaves(Tree tree) {
        // Write your code here
        return 0;
    }
    
    public static void main(String[] args) {
        // Test cases
        //       Node
        //      /    \
        //   Leaf(5)  Node
        //           /    \
        //        Leaf(3) Leaf(7)
        Tree tree = new Node(new Leaf(5), new Node(new Leaf(3), new Leaf(7)));
        
        System.out.println(sumTree(tree));      // Should print: 15
        System.out.println(countLeaves(tree));  // Should print: 3
    }
}
