/**
 * Exercise 24: Loan Eligibility Calculator
 * Difficulty: Hard
 * 
 * Learn: Multi-factor decision making with switch
 */
public class Exercise24 {
    
    // TODO: Complete this method using switch expression with yield
    // Determine loan eligibility based on credit score and income:
    // Excellent (750+) & income >= 50k: "Approved - Premium rate"
    // Excellent (750+) & income < 50k: "Approved - Standard rate"
    // Good (650-749) & income >= 50k: "Approved - Standard rate"
    // Good (650-749) & income < 50k: "Approved - Higher rate"
    // Fair (550-649): "Approved - High rate with guarantor"
    // Poor (<550): "Rejected"
    // Hint: Create a combined category first
    public static String checkLoanEligibility(int creditScore, int income) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(checkLoanEligibility(780, 60000));  // Should print: Approved - Premium rate
        System.out.println(checkLoanEligibility(700, 45000));  // Should print: Approved - Higher rate
        System.out.println(checkLoanEligibility(600, 40000));  // Should print: Approved - High rate with guarantor
        System.out.println(checkLoanEligibility(500, 30000));  // Should print: Rejected
    }
}
