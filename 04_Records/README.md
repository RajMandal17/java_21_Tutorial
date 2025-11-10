# Topic 4: Records 📋

## Overview
Records (introduced in Java 14, standardized in Java 16) are a special kind of class designed to be transparent holders for immutable data. They automatically provide constructors, getters, equals(), hashCode(), and toString().

## Key Features
1. **Immutable by default** - All fields are final
2. **Compact syntax** - No boilerplate code
3. **Auto-generated methods** - Constructor, getters, equals, hashCode, toString
4. **Pattern matching support** - Deconstruction in switch and instanceof
5. **Can implement interfaces** - Add custom behavior
6. **Compact constructors** - Validation and normalization

## Syntax
```java
// Simple record
public record Person(String name, int age) {}

// With custom constructor
public record Point(int x, int y) {
    public Point {
        if (x < 0 || y < 0) {
            throw new IllegalArgumentException("Coordinates must be positive");
        }
    }
}
```

## Important Concepts
- **Canonical constructor** - Auto-generated constructor with all fields
- **Compact constructor** - Validation without repeating parameters
- **Accessor methods** - `name()` instead of `getName()`
- **Record patterns** - Deconstruction in pattern matching
- **Serialization** - Records are serializable by default

## Learning Path
- **Easy (1-10)**: Basic records, accessors, immutability
- **Medium (11-20)**: Validation, interfaces, nested records, pattern matching
- **Hard (21-30)**: Advanced patterns, builders, serialization, real-world applications

## Tips
1. Records are final and cannot be extended
2. All fields are private and final
3. Use compact constructor for validation
4. Records can have static fields and methods
5. Can implement interfaces but not extend classes
6. Perfect for DTOs, value objects, and data carriers

---
**Total Exercises**: 30 (Easy: 10, Medium: 10, Hard: 10)
