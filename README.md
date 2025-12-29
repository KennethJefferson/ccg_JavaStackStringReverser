# Java Stack String Reverser

A beginner-friendly Java project demonstrating Stack data structure operations through string reversal algorithms.

## 📚 Project Overview

This project implements string reversal using Java's Stack class, demonstrating the **LIFO (Last In, First Out)** principle. It's based on the Coursera Java Fullstack Developer Specialization course content covering data structures.

## 🎯 Learning Objectives

- Understand the Stack data structure and LIFO principle
- Learn Stack operations: `push()`, `pop()`, `peek()`, `isEmpty()`, `search()`
- Apply Stack to solve practical problems (string reversal)
- Understand Stack's relationship to Vector class
- Learn when to use Stack vs ArrayDeque

## 📁 Project Structure

```
Project_JavaStackStringReverser/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── stackdemo/
│                   ├── Main.java              # Entry point with demos
│                   ├── StringReverser.java    # String reversal using Stack
│                   └── StackOperationsDemo.java # Stack operations examples
├── README.md
├── USAGE.md
└── CHANGELOG.md
```

## 🔧 Stack Class in Java

### Class Hierarchy
```
java.lang.Object
    └── java.util.AbstractCollection<E>
        └── java.util.AbstractList<E>
            └── java.util.Vector<E>
                └── java.util.Stack<E>
```

### Implemented Interfaces
- `List`
- `Collection`
- `Iterable`
- `Cloneable`
- `Serializable`

## 📖 Key Concepts

### LIFO Principle
- **Last In, First Out**: The last element added is the first one removed
- All operations happen at ONE end (TOP)
- Similar to stacking books - you pick from the top

### Stack Operations
| Operation | Description | Return Value |
|-----------|-------------|--------------|
| `push(E)` | Add element to top | The pushed element |
| `pop()` | Remove and return top element | The removed element |
| `peek()` | View top element without removing | Top element |
| `isEmpty()` | Check if stack is empty | boolean |
| `search(Object)` | Find element position from top | 1-based position or -1 |

### TOP Index States
| TOP Value | Stack State |
|-----------|-------------|
| -1 | Empty |
| 0 | One element |
| n-1 | Full (n = capacity) |
| n | Overflow |

## 🚀 Getting Started

### Prerequisites
- Java JDK 8 or higher
- Any Java IDE (IntelliJ, Eclipse, VS Code) or command line

### Compile and Run

```bash
# Navigate to project directory
cd Project_JavaStackStringReverser

# Compile
javac -d out src/main/java/com/stackdemo/*.java

# Run Main (String Reverser Demo)
java -cp out com.stackdemo.Main

# Run Stack Operations Demo
java -cp out com.stackdemo.StackOperationsDemo
```

## 💡 Real-World Stack Applications

1. **Browser Back Button** - Navigate to previous pages in order
2. **Undo Operations** - Text editors maintain action history
3. **Expression Evaluation** - Mathematical expressions, postfix notation
4. **Tree Traversal** - Binary tree, depth-first search
5. **Recursion** - Call stack management
6. **Compiler Parsing** - Syntax trees, bracket matching

## ⚠️ Important Notes

### Thread Safety
- `Stack` class is **thread-safe** (synchronized)
- This can be overhead in single-threaded environments
- Use `ArrayDeque` for non-thread-safe scenarios:

```java
// Alternative for single-threaded use
Deque<Integer> stack = new ArrayDeque<>();
stack.push(10);
stack.pop();
stack.peek();
```

## 📝 Example Output

```
=== Demo 1: Basic String Reversal ===
Original string: abcd
Reversed string: dcba

=== Step-by-Step Stack Process ===
Input string: "abc"

Step 1: PUSH each character onto Stack
  Push 'a' -> Stack: [a]
  Push 'b' -> Stack: [ab]
  Push 'c' -> Stack: [abc]

Step 2: POP each character (LIFO order)
  Pop 'c' -> Result: "c", Stack: [ab]
  Pop 'b' -> Result: "cb", Stack: [a]
  Pop 'a' -> Result: "cba", Stack: []

Final reversed string: "cba"
```

## 📚 Course Reference

This project is based on:
- **Course**: Coursera Java Fullstack Developer Specialization
- **Module**: Data Structures in Java
- **Section**: Stack & Queue in Java
- **Lectures**:
  - Working with Stack
  - Stack Operations
  - Exercise on Stack

## 📄 License

Educational project for learning purposes.
