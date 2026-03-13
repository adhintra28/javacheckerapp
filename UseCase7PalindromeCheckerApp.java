/**
 * Use Case 7: Deque-Based Optimized Palindrome Checker
 * Palindrome Checker App
 * Version: 7.0
 * Author: Your Name
 *
 * This use case demonstrates palindrome checking using a Deque for optimized comparison.
 */
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class UseCase7PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("Palindrome Checker App - Version 7.0");
        Scanner scanner = new Scanner(System.in);

        // Prompt user for input
        System.out.print("Enter a string to check if it's a palindrome: ");
        String input = scanner.nextLine();

        // Remove spaces and convert to lowercase
        String cleanedInput = input.replaceAll("\\s+", "").toLowerCase();

        // Initialize Deque
        Deque<Character> deque = new ArrayDeque<>();
        for (char c : cleanedInput.toCharArray()) {
            deque.addLast(c);
        }

        // Compare front and rear characters
        boolean isPalindrome = true;
        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) {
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