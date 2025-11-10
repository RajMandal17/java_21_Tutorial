/**
 * Exercise 28: Record-Based Immutable Collections
 * Difficulty: Hard
 * 
 * Task: Create immutable collection wrappers using records.
 * 
 * Requirements:
 * 1. Create ImmutableList, ImmutableSet, ImmutableMap records
 * 2. Ensure deep immutability
 * 3. Implement common operations returning new instances
 * 4. Support builder pattern
 * 
 * Expected Output:
 * Original list: ImmutableList[elements=[1, 2, 3]]
 * After add: ImmutableList[elements=[1, 2, 3, 4]]
 * Original unchanged: ImmutableList[elements=[1, 2, 3]]
 * 
 * Mapped: ImmutableList[elements=[2, 4, 6]]
 * Filtered: ImmutableList[elements=[2, 4]]
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Exercise28 {
    // TODO: Define ImmutableList record
    record ImmutableList<T>(List<T> elements) {
        public ImmutableList {
            // TODO: Defensive copy
        }
        
        public ImmutableList<T> add(T element) {
            // TODO: Return new list with element added
            return this;
        }
        
        public ImmutableList<T> remove(T element) {
            // TODO: Return new list without element
            return this;
        }
        
        public <R> ImmutableList<R> map(Function<T, R> mapper) {
            // TODO: Map and return new list
            return null;
        }
        
        public ImmutableList<T> filter(Predicate<T> predicate) {
            // TODO: Filter and return new list
            return this;
        }
    }
    
    public static void main(String[] args) {
        // TODO: Demonstrate immutable list operations
    }
}
