# 02 - Pattern Matching

## 📖 What is Pattern Matching?

Pattern matching in Java 21 allows you to test and extract values from objects in a more concise way. It combines type testing, casting, and variable extraction into a single operation.

## 🔑 Key Features

### 1. Pattern Matching for instanceof
```java
// Old way
if (obj instanceof String) {
    String str = (String) obj;
    System.out.println(str.length());
}

// New way with pattern matching
if (obj instanceof String str) {
    System.out.println(str.length());
}
```

### 2. Pattern Matching in Switch
```java
Object obj = "Hello";
String result = switch (obj) {
    case String s -> "String of length " + s.length();
    case Integer i -> "Integer: " + i;
    case null -> "It's null";
    default -> "Unknown type";
};
```

### 3. Guarded Patterns
```java
switch (obj) {
    case String s when s.length() > 5 -> "Long string";
    case String s -> "Short string";
    case Integer i when i > 100 -> "Large number";
    case Integer i -> "Small number";
    default -> "Other";
}
```

### 4. Record Patterns (Nested Patterns)
```java
record Point(int x, int y) {}

Object obj = new Point(10, 20);
if (obj instanceof Point(int x, int y)) {
    System.out.println("x=" + x + ", y=" + y);
}
```

## 📝 Exercise Difficulty Levels

- **Easy (1-10)**: Basic instanceof patterns, simple type testing
- **Medium (11-20)**: Switch with patterns, guarded patterns, multiple types
- **Hard (21-30)**: Record patterns, nested patterns, complex hierarchies

## 🎯 Learning Objectives

By completing these exercises, you will:
- ✅ Master pattern matching for instanceof
- ✅ Use pattern matching in switch statements
- ✅ Apply guarded patterns with when clauses
- ✅ Work with record patterns and deconstruction
- ✅ Handle complex type hierarchies

## 🚀 Getting Started

1. Open `Exercise01.java`
2. Read the comments and complete the TODO sections
3. Compile: `javac Exercise01.java`
4. Run: `java Exercise01`
5. Move to next exercise when successful

---

**Start with Exercise01.java and work your way up!**
