/**
 * Exercise 27: Record Validation Framework
 * Difficulty: Hard
 * 
 * Task: Create a validation framework for records.
 * 
 * Requirements:
 * 1. Create annotation-based validation rules
 * 2. Implement validator that checks records
 * 3. Support multiple validation rules
 * 4. Return validation results with error messages
 * 
 * Expected Output:
 * Validating: Person[name=, age=-5, email=invalid]
 * Validation failed:
 * - name: must not be blank
 * - age: must be between 0 and 150
 * - email: must be valid email format
 * 
 * Validating: Person[name=Alice, age=30, email=alice@example.com]
 * Validation passed!
 */
import java.util.*;
import java.util.function.Predicate;

public class Exercise27 {
    // TODO: Define validation result record
    record ValidationResult(boolean valid, List<String> errors) {}
    
    // TODO: Define validation rules
    record ValidationRule<T>(String field, Predicate<T> predicate, String errorMessage) {}
    
    // TODO: Create Person record
    
    // TODO: Implement Validator
    static class RecordValidator<T> {
        private final List<ValidationRule<T>> rules = new ArrayList<>();
        
        public void addRule(String field, Predicate<T> predicate, String errorMessage) {
            // TODO: Add validation rule
        }
        
        public ValidationResult validate(T record) {
            // TODO: Run all validations
            return new ValidationResult(true, new ArrayList<>());
        }
    }
    
    public static void main(String[] args) {
        // TODO: Create validator with rules
        
        // TODO: Validate invalid record
        
        // TODO: Validate valid record
    }
}
