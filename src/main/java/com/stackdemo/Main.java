package com.stackdemo;

import java.util.Scanner;

/**
 * Main - Entry point demonstrating Stack-based String Reversal
 *
 * This program demonstrates the practical application of Stack data structure
 * by reversing strings using the LIFO (Last In, First Out) principle.
 *
 * @author Course Implementation
 * @version 1.0
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║     Java Stack String Reverser Demonstration       ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println();

        // Create StringReverser instance
        StringReverser reverser = new StringReverser();

        // Demo 1: Basic string reversal (from transcript example)
        System.out.println("=== Demo 1: Basic String Reversal ===");
        String str = "abcd";
        String result = reverser.reverse(str);

        System.out.println("Original string: " + str);
        System.out.println("Reversed string: " + result);
        System.out.println();

        // Demo 2: Word reversal
        System.out.println("=== Demo 2: Word Reversal ===");
        String word = "Hello";
        String reversedWord = reverser.reverse(word);

        System.out.println("Original word: " + word);
        System.out.println("Reversed word: " + reversedWord);
        System.out.println();

        // Demo 3: Sentence reversal
        System.out.println("=== Demo 3: Sentence Reversal ===");
        String sentence = "Stack in Java";
        String reversedSentence = reverser.reverse(sentence);

        System.out.println("Original sentence: " + sentence);
        System.out.println("Reversed sentence: " + reversedSentence);
        System.out.println();

        // Demo 4: Palindrome check using reversal
        System.out.println("=== Demo 4: Palindrome Check ===");
        checkPalindrome(reverser, "radar");
        checkPalindrome(reverser, "hello");
        checkPalindrome(reverser, "madam");
        checkPalindrome(reverser, "java");
        System.out.println();

        // Demo 5: Performance comparison
        System.out.println("=== Demo 5: Optimized Version ===");
        String longString = "The quick brown fox jumps over the lazy dog";
        System.out.println("Original: " + longString);
        System.out.println("Reversed: " + reverser.reverseOptimized(longString));
        System.out.println();

        // Demo 6: Step-by-step explanation
        System.out.println("=== Demo 6: Step-by-Step Stack Process ===");
        demonstrateStepByStep("abc");
        System.out.println();

        // Interactive mode
        System.out.println("=== Interactive Mode ===");
        System.out.println("Enter strings to reverse (type 'exit' to quit):");

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("\nEnter string: ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }

            String reversed = reverser.reverse(input);
            System.out.println("Reversed: " + reversed);
        }

        scanner.close();
    }

    /**
     * Helper method to check and display if a string is a palindrome
     */
    private static void checkPalindrome(StringReverser reverser, String str) {
        String reversed = reverser.reverse(str);
        boolean isPalindrome = str.equals(reversed);
        System.out.println("\"" + str + "\" is " + (isPalindrome ? "" : "NOT ") + "a palindrome");
    }

    /**
     * Demonstrates the step-by-step stack process for string reversal
     */
    private static void demonstrateStepByStep(String input) {
        System.out.println("Input string: \"" + input + "\"");
        System.out.println();

        System.out.println("Step 1: PUSH each character onto Stack");
        System.out.println("----------------------------------------");

        StringBuilder stackState = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            stackState.append(ch);
            System.out.println("  Push '" + ch + "' -> Stack: [" + stackState + "]");
        }

        System.out.println();
        System.out.println("Step 2: POP each character (LIFO order)");
        System.out.println("----------------------------------------");

        StringBuilder result = new StringBuilder();
        for (int i = input.length() - 1; i >= 0; i--) {
            char ch = input.charAt(i);
            result.append(ch);
            String remaining = input.substring(0, i);
            System.out.println("  Pop '" + ch + "' -> Result: \"" + result + "\", Stack: [" + remaining + "]");
        }

        System.out.println();
        System.out.println("Final reversed string: \"" + result + "\"");
    }
}
