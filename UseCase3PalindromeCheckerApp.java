/**
 * Use Case 3: Palindrome Check Using String Reverse
 * Palindrome Checker App
 * Version: 3.0
 * Author: Your Name
 *
 * This use case demonstrates checking a palindrome by reversing a string.
 */
import java.util.Scanner;

public class UseCase3PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("Palindrome Checker App - Version 3.0");
        Scanner scanner = new Scanner(System.in);

        // Prompt user for input
        System.out.print("Enter a string to check if it's a palindrome: ");
        String input = scanner.nextLine();

        // Remove spaces and convert to lowercase for uniformity
        String cleanedInput = input.replaceAll("\\s+", "").toLowerCase();

        // Reverse the string using a loop
        String reversed = "";
        for (int i = cleanedInput.length() - 1; i >= 0; i--) {
            reversed += cleanedInput.charAt(i);
        }

        // Compare original and reversed
        if (cleanedInput.equals(reversed)) {
            System.out.println("'" + input + "' is a palindrome.");
        } else {
            System.out.println("'" + input + "' is NOT a palindrome.");
        }

        scanner.close();
    }
}