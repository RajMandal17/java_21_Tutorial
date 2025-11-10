/**
 * Exercise 29: Investment Portfolio Analyzer
 * Difficulty: Hard
 * 
 * Learn: Financial calculations with risk assessment
 */
public class Exercise29 {
    
    // TODO: Complete this method using switch expression with yield
    // Recommend investment strategy based on age, risk tolerance, and amount:
    // Young (<30) & High risk: "80% Stocks, 15% Crypto, 5% Bonds"
    // Young (<30) & Medium risk: "60% Stocks, 30% Bonds, 10% Cash"
    // Young (<30) & Low risk: "40% Stocks, 50% Bonds, 10% Cash"
    // Middle (30-50) & High risk: "70% Stocks, 20% Bonds, 10% Crypto"
    // Middle (30-50) & Medium risk: "50% Stocks, 40% Bonds, 10% Cash"
    // Middle (30-50) & Low risk: "30% Stocks, 60% Bonds, 10% Cash"
    // Senior (>50) & High risk: "50% Stocks, 40% Bonds, 10% Cash"
    // Senior (>50) & Medium risk: "30% Stocks, 60% Bonds, 10% Cash"
    // Senior (>50) & Low risk: "10% Stocks, 80% Bonds, 10% Cash"
    public static String recommendInvestment(int age, String riskTolerance) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(recommendInvestment(25, "High"));     // Should print: 80% Stocks, 15% Crypto, 5% Bonds
        System.out.println(recommendInvestment(40, "Medium"));   // Should print: 50% Stocks, 40% Bonds, 10% Cash
        System.out.println(recommendInvestment(60, "Low"));      // Should print: 10% Stocks, 80% Bonds, 10% Cash
    }
}
