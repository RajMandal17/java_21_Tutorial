# 01 - Switch Expressions

## 📖 What are Switch Expressions?

Java 21 enhanced switch statements with a more concise and expressive syntax. The new switch expressions:
- Use `->` arrow syntax instead of `:`
- Don't require `break` statements
- Can return values directly
- Support multiple case labels
- Use `yield` keyword for complex logic

## 🔑 Key Features

### 1. Arrow Syntax (`->`)
```java
// Old style
switch (day) {
    case MONDAY:
    case FRIDAY:
        System.out.println("Weekday");
        break;
    default:
        System.out.println("Other day");
}

// New style
switch (day) {
    case MONDAY, FRIDAY -> System.out.println("Weekday");
    default -> System.out.println("Other day");
}
```

### 2. Switch as Expression
```java
String result = switch (day) {
    case MONDAY, FRIDAY -> "Weekday";
    case SATURDAY, SUNDAY -> "Weekend";
    default -> "Other day";
};
```

### 3. Yield Keyword
```java
int result = switch (value) {
    case 1 -> 10;
    case 2 -> {
        int temp = value * 2;
        yield temp + 5;
    }
    default -> 0;
};
```

## 📝 Exercise Difficulty Levels

- **Easy (1-10)**: Basic syntax and simple cases
- **Medium (11-20)**: Multiple cases, yield keyword, practical scenarios
- **Hard (21-30)**: Complex logic, nested switches, real-world applications

## 🎯 Learning Objectives

By completing these exercises, you will:
- ✅ Master the arrow syntax (`->`)
- ✅ Understand switch expressions vs statements
- ✅ Use the `yield` keyword effectively
- ✅ Handle multiple case labels
- ✅ Apply switch expressions to real-world problems

## 🚀 Getting Started

1. Open `Exercise01.java`
2. Read the comments and complete the TODO sections
3. Compile: `javac Exercise01.java`
4. Run: `java Exercise01`
5. Move to next exercise when successful

---

**Start with Exercise01.java and work your way up!**
