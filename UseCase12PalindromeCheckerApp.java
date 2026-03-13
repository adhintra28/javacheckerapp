/**
 * Use Case 12: Advanced Object-Oriented Palindrome Service
 * Palindrome Checker App
 * Version: 12.0
 * Author: Your Name
 *
 * This use case demonstrates an OOP-based service for palindrome checking
 * with multiple strategies (stack, two-pointer, deque).
 */
import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Stack;

public class UseCase12PalindromeCheckerApp {

    // PalindromeCheckerService encapsulates palindrome checking logic
    static class PalindromeCheckerService {

        // Method 1: Using stack
        public boolean checkWithStack(String input) {
            String cleaned = input.replaceAll("\\s+", "").toLowerCase();
            Stack<Character> stack = new Stack<>();
            for (char c : cleaned.toCharArray()) stack.push(c);

            StringBuilder reversed = new StringBuilder();
            while (!stack.isEmpty()) reversed.append(stack.pop());

            return cleaned.equals(reversed.toString());
        }

        // Method 2: Using two-pointer
        public boolean checkWithTwoPointer(String input) {
            String cleaned = input.replaceAll("\\s+", "").toLowerCase();
            int left = 0, right = cleaned.length() - 1;
            while (left < right) {
                if (cleaned.charAt(left) != cleaned.charAt(right)) return false;
                left++; right--;
            }
            return true;
        }

        // Method 3: Using Deque
        public boolean checkWithDeque(String input) {
            String cleaned = input.replaceAll("\\s+", "").toLowerCase();
            Deque<Character> deque = new ArrayDeque<>();
            for (char c : cleaned.toCharArray()) deque.addLast(c);

            while (deque.size() > 1) {
                if (deque.removeFirst() != deque.removeLast()) return false;
            }
            return true;
        }
    }

    public static void main(String[] args) {
        System.out.println("Palindrome Checker App - Version 12.0");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string to check if it's a palindrome: ");
        String input = scanner.nextLine();

        PalindromeCheckerService checker = new PalindromeCheckerService();

        // Run all strategies
        boolean stackResult = checker.checkWithStack(input);
        boolean twoPointerResult = checker.checkWithTwoPointer(input);
        boolean dequeResult = checker.checkWithDeque(input);

        // Display results
        System.out.println("Using Stack: " + (stackResult ? "Palindrome" : "Not Palindrome"));
        System.out.println("Using Two-Pointer: " + (twoPointerResult ? "Palindrome" : "Not Palindrome"));
        System.out.println("Using Deque: " + (dequeResult ? "Palindrome" : "Not Palindrome"));

        scanner.close();
    }
}