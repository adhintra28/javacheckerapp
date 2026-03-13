/**
 * Use Case 13: Palindrome Performance Comparison
 * Palindrome Checker App
 * Version: 13.0
 * Author: Your Name
 *
 * This use case measures the execution time of multiple palindrome checking algorithms.
 */
import java.util.Scanner;
import java.util.Stack;
import java.util.Deque;
import java.util.ArrayDeque;

public class UseCase13PalindromeCheckerApp {

    static class PalindromeCheckerService {

        public boolean checkWithStack(String input) {
            String cleaned = input.replaceAll("\\s+", "").toLowerCase();
            Stack<Character> stack = new Stack<>();
            for (char c : cleaned.toCharArray()) stack.push(c);

            StringBuilder reversed = new StringBuilder();
            while (!stack.isEmpty()) reversed.append(stack.pop());

            return cleaned.equals(reversed.toString());
        }

        public boolean checkWithTwoPointer(String input) {
            String cleaned = input.replaceAll("\\s+", "").toLowerCase();
            int left = 0, right = cleaned.length() - 1;
            while (left < right) {
                if (cleaned.charAt(left) != cleaned.charAt(right)) return false;
                left++; right--;
            }
            return true;
        }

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
        System.out.println("Palindrome Checker App - Performance Comparison (UC13)");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string to check for performance: ");
        String input = scanner.nextLine();

        PalindromeCheckerService checker = new PalindromeCheckerService();

        // Measure stack method
        long startStack = System.nanoTime();
        boolean stackResult = checker.checkWithStack(input);
        long endStack = System.nanoTime();

        // Measure two-pointer method
        long startTwoPointer = System.nanoTime();
        boolean twoPointerResult = checker.checkWithTwoPointer(input);
        long endTwoPointer = System.nanoTime();

        // Measure deque method
        long startDeque = System.nanoTime();
        boolean dequeResult = checker.checkWithDeque(input);
        long endDeque = System.nanoTime();

        // Display results
        System.out.println("\nResults:");
        System.out.println("Stack: " + (stackResult ? "Palindrome" : "Not Palindrome") +
                           " | Time: " + (endStack - startStack) + " ns");
        System.out.println("Two-Pointer: " + (twoPointerResult ? "Palindrome" : "Not Palindrome") +
                           " | Time: " + (endTwoPointer - startTwoPointer) + " ns");
        System.out.println("Deque: " + (dequeResult ? "Palindrome" : "Not Palindrome") +
                           " | Time: " + (endDeque - startDeque) + " ns");

        scanner.close();
    }
}