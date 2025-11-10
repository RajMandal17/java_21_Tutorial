/**
 * Exercise 23: Event Sourcing with Records
 * Difficulty: Hard
 * 
 * Task: Implement event sourcing pattern using records.
 * 
 * Requirements:
 * 1. Create sealed Event interface with event records
 * 2. Create aggregate state record
 * 3. Implement event application logic
 * 4. Rebuild state from event history
 * 
 * Expected Output:
 * Account created: AccountId=ACC123
 * Deposited $1000.00, Balance: $1000.00
 * Withdrew $250.00, Balance: $750.00
 * Deposited $500.00, Balance: $1250.00
 * 
 * Final state: Account[id=ACC123, balance=1250.0, active=true]
 */
import java.time.*;
import java.util.*;

public class Exercise23 {
    // TODO: Define sealed Event interface
    sealed interface AccountEvent permits AccountCreated, MoneyDeposited, MoneyWithdrawn, AccountClosed {}
    
    // TODO: Define event records with timestamp
    
    // TODO: Define Account state record
    
    // TODO: Implement event application
    static class EventStore {
        private final List<AccountEvent> events = new ArrayList<>();
        
        public void append(AccountEvent event) {
            // TODO: Add event
        }
        
        public Account rebuild(String accountId) {
            // TODO: Replay events to rebuild state
            return null;
        }
    }
    
    public static void main(String[] args) {
        // TODO: Create events and rebuild state
    }
}
