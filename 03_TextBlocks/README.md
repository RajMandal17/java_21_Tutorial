# Topic 3: Text Blocks 📝

## Overview
Text Blocks (introduced in Java 13, standardized in Java 15) provide a cleaner way to write multi-line strings in Java. They eliminate the need for escape sequences and string concatenation for multi-line text.

## Key Features
1. **Multi-line strings** - Write strings spanning multiple lines
2. **No escape sequences** - No need for `\n` or `\"`
3. **Automatic formatting** - Preserves indentation and formatting
4. **Incidental whitespace** - Smart handling of leading/trailing spaces
5. **String methods** - All String methods work with text blocks

## Syntax
```java
String textBlock = """
    This is a text block
    It can span multiple lines
    Without escape sequences
    """;
```

## Important Methods
- `String.stripIndent()` - Remove incidental whitespace
- `String.translateEscapes()` - Process escape sequences
- `String.formatted()` - Format text blocks with placeholders

## Learning Path
- **Easy (1-10)**: Basic text blocks, multi-line strings, simple formatting
- **Medium (11-20)**: String manipulation, JSON/XML/SQL generation, escape sequences
- **Hard (21-30)**: Complex formatting, performance optimization, real-world scenarios

## Tips
1. Text blocks start with `"""` followed by a line terminator
2. Closing `"""` position determines indentation removal
3. Use `\` at end of line to join lines without newline
4. Use `\s` to preserve trailing spaces
5. Text blocks are just String objects at runtime

---
**Total Exercises**: 30 (Easy: 10, Medium: 10, Hard: 10)
