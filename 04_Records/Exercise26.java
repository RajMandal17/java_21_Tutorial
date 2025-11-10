/**
 * Exercise 26: Record-Based Repository Pattern
 * Difficulty: Hard
 * 
 * Task: Implement repository pattern using records as entities.
 * 
 * Requirements:
 * 1. Create entity records with IDs
 * 2. Implement CRUD operations
 * 3. Support querying with predicates
 * 4. Implement optimistic locking with version field
 * 
 * Expected Output:
 * Created: Customer[id=1, name=Alice, email=alice@example.com, version=1]
 * Updated: Customer[id=1, name=Alice Johnson, email=alice@example.com, version=2]
 * Found by email: Customer[id=1, ...]
 * All customers: 3
 * Active customers: 2
 */
import java.util.*;
import java.util.function.Predicate;

public class Exercise26 {
    // TODO: Define Customer record with version
    
    // TODO: Implement Repository
    static class CustomerRepository {
        private final Map<Integer, Customer> storage = new HashMap<>();
        private int nextId = 1;
        
        public Customer save(Customer customer) {
            // TODO: Create new or update existing (check version)
            return customer;
        }
        
        public Optional<Customer> findById(int id) {
            // TODO: Find by ID
            return Optional.empty();
        }
        
        public List<Customer> findAll(Predicate<Customer> predicate) {
            // TODO: Find with predicate
            return new ArrayList<>();
        }
        
        public boolean delete(int id) {
            // TODO: Delete by ID
            return false;
        }
    }
    
    public static void main(String[] args) {
        // TODO: Demonstrate CRUD operations
    }
}
