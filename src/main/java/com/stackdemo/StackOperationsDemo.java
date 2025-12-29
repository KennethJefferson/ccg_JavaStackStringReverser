package com.stackdemo;

import java.util.Stack;

/**
 * StackOperationsDemo - Demonstrates all Stack operations in Java
 *
 * The Stack class in Java:
 * - Extends Vector class (which implements List, Collection, Iterable)
 * - Is a linear data structure with LIFO (Last In, First Out) principle
 * - Insertion and deletion happen only at one end (TOP)
 * - Is thread-safe (synchronized)
 *
 * Real-world applications of Stack:
 * - Browser back button navigation
 * - Undo operations in editors
 * - Expression evaluation and parsing
 * - Tree traversal (binary tree)
 * - Recursion implementation
 * - Compiler parsing trees
 *
 * @author Course Implementation
 * @version 1.0
 */
public class StackOperationsDemo {

    /**
     * Demonstrates basic Stack operations: push, pop, peek, isEmpty, size, search
     */
    public void demonstrateBasicOperations() {
        System.out.println("=== Stack Basic Operations Demo ===\n");

        // Create a Stack object - Stack is a generic type
        Stack<Integer> stack = new Stack<>();

        // Initial stack size
        System.out.println("Initial stack size: " + stack.size());
        System.out.println("Is stack empty? " + stack.isEmpty());
        System.out.println();

        // PUSH operation - Add elements to top of stack
        System.out.println("--- PUSH Operations ---");
        stack.push(10);
        System.out.println("Pushed: 10");
        stack.push(20);
        System.out.println("Pushed: 20");
        stack.push(30);
        System.out.println("Pushed: 30");
        stack.push(40);
        System.out.println("Pushed: 40");

        System.out.println("\nStack after pushing 4 elements: " + stack);
        System.out.println("Stack size: " + stack.size());
        System.out.println();

        // POP operation - Remove and return top element
        System.out.println("--- POP Operation ---");
        Integer popped = stack.pop();
        System.out.println("Popped element: " + popped);
        System.out.println("Stack after pop: " + stack);
        System.out.println();

        // PEEK operation - View top element without removing
        System.out.println("--- PEEK Operation ---");
        Integer topElement = stack.peek();
        System.out.println("Top element (peek): " + topElement);
        System.out.println("Stack after peek (unchanged): " + stack);
        System.out.println();

        // SIZE operation
        System.out.println("--- SIZE Operation ---");
        System.out.println("Current stack size: " + stack.size());
        System.out.println();

        // SEARCH operation - Returns 1-based position from top
        System.out.println("--- SEARCH Operation ---");
        int position = stack.search(10);
        System.out.println("Position of 10 from top: " + position);
        position = stack.search(30);
        System.out.println("Position of 30 from top: " + position);
        position = stack.search(100);
        System.out.println("Position of 100 (not found): " + position);
        System.out.println();

        // EMPTY operation
        System.out.println("--- EMPTY Check ---");
        System.out.println("Is stack empty? " + stack.empty());
    }

    /**
     * Explains the TOP index values and stack states
     */
    public void explainTopIndex() {
        System.out.println("\n=== Stack TOP Index Explanation ===\n");

        System.out.println("TOP index values indicate stack status:");
        System.out.println("  TOP = -1    : Stack is EMPTY");
        System.out.println("  TOP = 0     : Stack has ONE element");
        System.out.println("  TOP = n-1   : Stack is FULL (n = capacity)");
        System.out.println("  TOP = n     : Stack OVERFLOW condition");
        System.out.println();

        // Demonstrate with example
        Stack<String> stack = new Stack<>();
        System.out.println("Empty stack, conceptual TOP = -1");
        System.out.println("Stack: " + stack);

        stack.push("First");
        System.out.println("\nAfter push('First'), TOP = 0");
        System.out.println("Stack: " + stack);

        stack.push("Second");
        System.out.println("\nAfter push('Second'), TOP = 1");
        System.out.println("Stack: " + stack);

        stack.push("Third");
        System.out.println("\nAfter push('Third'), TOP = 2");
        System.out.println("Stack: " + stack);
    }

    /**
     * Demonstrates Stack thread safety note and ArrayDeque alternative
     */
    public void discussThreadSafety() {
        System.out.println("\n=== Stack Thread Safety ===\n");

        System.out.println("Important Notes:");
        System.out.println("1. Stack class is THREAD-SAFE (synchronized)");
        System.out.println("2. This can be overhead in single-threaded environments");
        System.out.println("3. For non-thread-safe scenarios, use ArrayDeque instead");
        System.out.println();

        System.out.println("Example with ArrayDeque (more efficient for single-threaded):");
        System.out.println("  Deque<Integer> stack = new ArrayDeque<>();");
        System.out.println("  stack.push(10);    // Add to top");
        System.out.println("  stack.pop();       // Remove from top");
        System.out.println("  stack.peek();      // View top");
    }

    /**
     * Main method to run all demonstrations
     */
    public static void main(String[] args) {
        StackOperationsDemo demo = new StackOperationsDemo();

        demo.demonstrateBasicOperations();
        demo.explainTopIndex();
        demo.discussThreadSafety();
    }
}
