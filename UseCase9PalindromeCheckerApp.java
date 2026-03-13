/**
 * Use Case 9: Advanced Palindrome Checker
 * Palindrome Checker App
 * Version: 9.0
 * Author: Your Name
 *
 * This use case demonstrates advanced palindrome checking techniques,
 * potentially combining multiple data structures for optimal performance.
 */
import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;

public class UseCase9PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("Palindrome Checker App - Version 9.0");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string to check if it's a palindrome: ");
        String input = scanner.nextLine();

        // Preprocess input: remove spaces and lowercase
        String cleanedInput = input.replaceAll("\\s+", "").toLowerCase();

        // Example: Using Deque for optimized palindrome check
        Deque<Character> deque = new ArrayDeque<>();
        for (char c : cleanedInput.toCharArray()) {
            deque.addLast(c);
        }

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