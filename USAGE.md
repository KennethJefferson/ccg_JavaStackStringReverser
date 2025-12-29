# Usage Guide - Java Stack String Reverser

## Quick Start

### 1. Compile the Project

```bash
cd "N:/__Java.Web.Spring/__withoutProjects/New Folder/Coursera - Java Fullstack Developer Specialization/CODE/__CC_Projects/Project_JavaStackStringReverser"

# Create output directory
mkdir -p out

# Compile all Java files
javac -d out src/main/java/com/stackdemo/*.java
```

### 2. Run the Demonstrations

```bash
# Run the main string reverser demo
java -cp out com.stackdemo.Main

# Run stack operations demo
java -cp out com.stackdemo.StackOperationsDemo
```

## Class Usage Examples

### StringReverser Class

```java
import com.stackdemo.StringReverser;

public class Example {
    public static void main(String[] args) {
        StringReverser reverser = new StringReverser();

        // Basic reversal
        String original = "Hello World";
        String reversed = reverser.reverse(original);
        System.out.println(reversed);  // dlroW olleH

        // Optimized version (uses StringBuilder)
        String optimizedReversed = reverser.reverseOptimized(original);
        System.out.println(optimizedReversed);  // dlroW olleH

        // Palindrome check
        String word = "radar";
        boolean isPalindrome = word.equals(reverser.reverse(word));
        System.out.println(word + " is palindrome: " + isPalindrome);  // true
    }
}
```

### Stack Operations

```java
import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        // Create a Stack of Integers
        Stack<Integer> stack = new Stack<>();

        // PUSH - Add elements to top
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Stack: " + stack);  // [10, 20, 30]

        // PEEK - View top without removing
        int top = stack.peek();
        System.out.println("Top element: " + top);  // 30

        // POP - Remove and return top
        int removed = stack.pop();
        System.out.println("Removed: " + removed);  // 30
        System.out.println("Stack after pop: " + stack);  // [10, 20]

        // SEARCH - Find element (1-based from top)
        int position = stack.search(10);
        System.out.println("Position of 10: " + position);  // 2

        // isEmpty - Check if empty
        System.out.println("Is empty: " + stack.isEmpty());  // false

        // SIZE - Get count
        System.out.println("Size: " + stack.size());  // 2
    }
}
```

## Interactive Mode

When running the Main class, you can enter strings interactively:

```
=== Interactive Mode ===
Enter strings to reverse (type 'exit' to quit):

Enter string: Java Programming
Reversed: gnimmargorP avaJ

Enter string: Stack Data Structure
Reversed: erutcurtS ataD kcatS

Enter string: exit
Goodbye!
```

## Algorithm Explanation

### String Reversal Using Stack

**Input:** `"abc"`

**Step 1: Push Characters**
```
Push 'a' → Stack: [a]
Push 'b' → Stack: [a, b]
Push 'c' → Stack: [a, b, c]  ← TOP
```

**Step 2: Pop Characters (LIFO)**
```
Pop → 'c', Result: "c"
Pop → 'b', Result: "cb"
Pop → 'a', Result: "cba"
```

**Output:** `"cba"`

### Code Implementation

```java
public String reverse(String input) {
    Stack<Character> stack = new Stack<>();

    // Push each character
    for (char ch : input.toCharArray()) {
        stack.push(ch);
    }

    // Pop to build reversed string
    String reversed = "";
    while (!stack.isEmpty()) {
        reversed += stack.pop();
    }

    return reversed;
}
```

## Common Use Cases

### 1. Reverse a Word
```java
StringReverser reverser = new StringReverser();
System.out.println(reverser.reverse("Java"));  // avaJ
```

### 2. Check Palindrome
```java
String word = "madam";
boolean isPalindrome = word.equals(reverser.reverse(word));
// true
```

### 3. Reverse Each Word in Sentence
```java
String sentence = "Hello World";
String[] words = sentence.split(" ");
StringBuilder result = new StringBuilder();

for (String word : words) {
    result.append(reverser.reverse(word)).append(" ");
}
System.out.println(result.toString().trim());  // olleH dlroW
```

## Performance Considerations

### Basic vs Optimized Method

| Method | String Concatenation | Memory |
|--------|---------------------|--------|
| `reverse()` | `+=` operator | Creates new String each iteration |
| `reverseOptimized()` | StringBuilder | Mutable, more efficient |

For long strings, use `reverseOptimized()`:

```java
// For short strings (< 100 chars)
reverser.reverse(str);

// For long strings
reverser.reverseOptimized(str);
```

## Troubleshooting

### ClassNotFoundException
```bash
# Make sure you're in the correct directory
cd "N:/__Java.Web.Spring/__withoutProjects/New Folder/Coursera - Java Fullstack Developer Specialization/CODE/__CC_Projects/Project_JavaStackStringReverser"

# Recompile
javac -d out src/main/java/com/stackdemo/*.java

# Run with correct classpath
java -cp out com.stackdemo.Main
```

### EmptyStackException
This occurs when calling `pop()` or `peek()` on an empty stack:

```java
Stack<Integer> stack = new Stack<>();

// Wrong - will throw EmptyStackException
// stack.pop();

// Correct - check first
if (!stack.isEmpty()) {
    stack.pop();
}
```
