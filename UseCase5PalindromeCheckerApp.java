/**
 * Use Case 5: Stack-Based Palindrome Checker
 * Palindrome Checker App
 * Version: 5.0
 * Author: Your Name
 *
 * This use case demonstrates palindrome checking using a Stack.
 */
import java.util.Scanner;
import java.util.Stack;

public class UseCase5PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("Palindrome Checker App - Version 5.0");
        Scanner scanner = new Scanner(System.in);

        // Prompt user for input
        System.out.print("Enter a string to check if it's a palindrome: ");
        String input = scanner.nextLine();

        // Remove spaces and convert to lowercase
        String cleanedInput = input.replaceAll("\\s+", "").toLowerCase();

        // Use Stack to reverse characters
        Stack<Character> stack = new Stack<>();
        for (char c : cleanedInput.toCharArray()) {
            stack.push(c);
        }

        // Compare original string with reversed string from stack
        boolean isPalindrome = true;
        for (char c : cleanedInput.toCharArray()) {
            if (c != stack.pop()) {
                isPalindrome = false;
                break;
            }
        }

        // Display result
        if (isPalindrome) {
            System.out.println("'" + input + "' is a palindrome.");
        } else {
            System.out.println("'" + input + "' is NOT a palindrome.");
        }

        scanner.close();
    }
}