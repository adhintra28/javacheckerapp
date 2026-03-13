/**
 * Use Case 11: Object-Oriented Palindrome Service
 * Palindrome Checker App
 * Version: 11.0
 * Author: Your Name
 *
 * This use case demonstrates encapsulating palindrome logic inside a class.
 */
import java.util.Scanner;
import java.util.Stack;

public class UseCase11PalindromeCheckerApp {

    // PalindromeChecker class encapsulates all palindrome logic
    static class PalindromeChecker {
        
        // Method to check if a string is palindrome (ignores case and spaces)
        public boolean checkPalindrome(String input) {
            String cleanedInput = input.replaceAll("\\s+", "").toLowerCase();
            Stack<Character> stack = new Stack<>();

            // Push all characters onto the stack
            for (char c : cleanedInput.toCharArray()) {
                stack.push(c);
            }

            // Pop characters to create reversed string
            StringBuilder reversed = new StringBuilder();
            while (!stack.isEmpty()) {
                reversed.append(stack.pop());
            }

            // Compare original cleaned input with reversed string
            return cleanedInput.equals(reversed.toString());
        }
    }

    public static void main(String[] args) {
        System.out.println("Palindrome Checker App - Version 11.0");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string to check if it's a palindrome: ");
        String input = scanner.nextLine();

        // Create a PalindromeChecker object
        PalindromeChecker checker = new PalindromeChecker();

        // Use the object to check palindrome
        boolean isPalindrome = checker.checkPalindrome(input);

        // Display result
        if (isPalindrome) {
            System.out.println("'" + input + "' is a palindrome (using PalindromeChecker class).");
        } else {
            System.out.println("'" + input + "' is NOT a palindrome (using PalindromeChecker class).");
        }

        scanner.close();
    }
}