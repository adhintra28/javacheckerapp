/**
 * Use Case 2: Palindrome Validation
 * Palindrome Checker App
 * Version: 2.0
 * Author: Your Name
 *
 * This use case checks if a given string is a palindrome.
 */
import java.util.Scanner;

public class UseCase2PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("Palindrome Checker App - Version 2.0");
        Scanner scanner = new Scanner(System.in);

        // Prompt user for input
        System.out.print("Enter a string to check if it's a palindrome: ");
        String input = scanner.nextLine();

        // Remove spaces and convert to lowercase for uniformity
        String cleanedInput = input.replaceAll("\\s+", "").toLowerCase();

        // Check if palindrome
        if (isPalindrome(cleanedInput)) {
            System.out.println("'" + input + "' is a palindrome.");
        } else {
            System.out.println("'" + input + "' is NOT a palindrome.");
        }

        scanner.close();
    }

    // Method to check if a string is palindrome
    private static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}