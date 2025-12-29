# CLAUDE.md - AI Assistant Instructions

## Project Overview

This is a beginner-level Java project demonstrating Stack data structure operations through string reversal.

## Key Files

| File | Purpose |
|------|---------|
| `StringReverser.java` | Core string reversal logic using Stack |
| `StackOperationsDemo.java` | Demonstrates all Stack operations |
| `Main.java` | Entry point with interactive demo |

## Build & Run Commands

```bash
# Compile
javac -d out src/main/java/com/stackdemo/*.java

# Run main demo
java -cp out com.stackdemo.Main

# Run stack operations demo
java -cp out com.stackdemo.StackOperationsDemo
```

## Code Patterns

### Stack Usage Pattern
```java
Stack<Character> stack = new Stack<>();
for (char ch : input.toCharArray()) {
    stack.push(ch);
}
while (!stack.isEmpty()) {
    result += stack.pop();
}
```

## Important Concepts

1. **LIFO Principle** - Last In, First Out
2. **Stack extends Vector** - Inherits all Vector methods
3. **Thread Safety** - Stack is synchronized (use ArrayDeque if not needed)
4. **TOP Index** - -1 (empty), 0 (one element), n-1 (full)

## When Modifying This Project

- Keep the package structure: `com.stackdemo`
- Maintain backward compatibility with existing methods
- Add new examples in Main.java for new features
- Update README.md and USAGE.md for documentation changes

## No External Dependencies

This project uses only Java standard library (`java.util.Stack`).
