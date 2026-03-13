/**
 * Use Case 10: Case-Insensitive & Space-Ignored Palindrome Checker
 * Palindrome Checker App
 * Version: 10.0
 * Author: Your Name
 *
 * This use case demonstrates palindrome checking that ignores spaces and letter case.
 */
import java.util.Scanner;

public class UseCase10PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("Palindrome Checker App - Version 10.0");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string to check if it's a palindrome: ");
        String input = scanner.nextLine();

        // Preprocess input: remove non-alphanumeric characters and convert to lowercase
        String cleanedInput = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        // Use two-pointer approach to check palindrome
        boolean isPalindrome = true;
        int left = 0;
        int right = cleanedInput.length() - 1;

        while (left < right) {
            if (cleanedInput.charAt(left) != cleanedInput.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        // Display result
        if (isPalindrome) {
            System.out.println("'" + input + "' is a palindrome (case-insensitive & space-ignored).");
        } else {
            System.out.println("'" + input + "' is NOT a palindrome (case-insensitive & space-ignored).");
        }

        scanner.close();
    }
}