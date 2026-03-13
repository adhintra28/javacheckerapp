/**
 * Use Case 4: Character Array Based Palindrome Check
 * Palindrome Checker App
 * Version: 4.0
 * Author: Your Name
 *
 * This use case demonstrates palindrome checking using a char array
 * and the two-pointer technique.
 */
import java.util.Scanner;

public class UseCase4PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("Palindrome Checker App - Version 4.0");
        Scanner scanner = new Scanner(System.in);

        // Prompt user for input
        System.out.print("Enter a string to check if it's a palindrome: ");
        String input = scanner.nextLine();

        // Remove spaces and convert to lowercase for uniformity
        String cleanedInput = input.replaceAll("\\s+", "").toLowerCase();

        // Convert to character array
        char[] chars = cleanedInput.toCharArray();

        // Two-pointer approach
        boolean isPalindrome = true;
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            if (chars[left] != chars[right]) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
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