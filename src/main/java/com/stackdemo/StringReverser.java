package com.stackdemo;

import java.util.Stack;

/**
 * StringReverser - Demonstrates Stack operations by reversing strings
 *
 * This class implements string reversal using the Stack data structure,
 * demonstrating the LIFO (Last In, First Out) principle.
 *
 * Key Stack Operations Used:
 * - push(): Add element to top of stack
 * - pop(): Remove and return top element
 * - isEmpty(): Check if stack has elements
 *
 * @author Course Implementation
 * @version 1.0
 */
public class StringReverser {

    /**
     * Reverses a string using Stack operations.
     *
     * Algorithm:
     * 1. Push each character of input string onto the stack
     * 2. Pop characters one by one (LIFO order reverses them)
     * 3. Build reversed string from popped characters
     *
     * @param input The string to be reversed
     * @return The reversed string
     */
    public String reverse(String input) {
        // Handle null or empty input
        if (input == null || input.isEmpty()) {
            return input;
        }

        // Create a stack of characters
        Stack<Character> stack = new Stack<>();

        // Push each character onto the stack
        // Using toCharArray() to convert string to character array
        for (char ch : input.toCharArray()) {
            stack.push(ch);
        }

        // Build reversed string by popping characters
        String reversed = "";

        // Pop characters while stack is not empty
        while (!stack.isEmpty()) {
            // += operator appends each popped character
            reversed += stack.pop();
        }

        return reversed;
    }

    /**
     * Reverses a string using StringBuilder for better performance.
     * This is an optimized version of the reverse method.
     *
     * @param input The string to be reversed
     * @return The reversed string
     */
    public String reverseOptimized(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        Stack<Character> stack = new Stack<>();

        // Push all characters
        for (char ch : input.toCharArray()) {
            stack.push(ch);
        }

        // Use StringBuilder for efficiency
        StringBuilder reversed = new StringBuilder(input.length());

        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        return reversed.toString();
    }
}
