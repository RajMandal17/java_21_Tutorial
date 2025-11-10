/**
 * Exercise 20: Payment Method Handler
 * Difficulty: Medium
 * 
 * Learn: Complex sealed hierarchy with pattern matching
 */
public class Exercise20 {
    
    sealed interface Payment permits CreditCard, DebitCard, Cash, Crypto {}
    record CreditCard(String number, String type) implements Payment {}
    record DebitCard(String number, String bank) implements Payment {}
    record Cash(double amount) implements Payment {}
    record Crypto(String coin, double amount) implements Payment {}
    
    // TODO: Complete this method using pattern matching
    // CreditCard with type "Visa" -> "Visa Credit: ****" + last 4 digits
    // CreditCard with type "Mastercard" -> "Mastercard: ****" + last 4 digits
    // DebitCard -> "Debit from " + bank
    // Cash with amount > 1000 -> "Large cash: $" + amount
    // Cash -> "Cash: $" + amount
    // Crypto -> coin + ": " + amount + " coins"
    public static String processPayment(Payment payment) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(processPayment(new CreditCard("1234567890123456", "Visa")));     
        // Should print: Visa Credit: ****3456
        System.out.println(processPayment(new DebitCard("9876543210987654", "Chase")));     
        // Should print: Debit from Chase
        System.out.println(processPayment(new Cash(1500)));                                  
        // Should print: Large cash: $1500.0
        System.out.println(processPayment(new Crypto("Bitcoin", 0.5)));                     
        // Should print: Bitcoin: 0.5 coins
    }
}
