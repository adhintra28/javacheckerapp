/**
 * Use Case 8: Linked List Based Palindrome Checker
 * Palindrome Checker App
 * Version: 8.0
 * Author: Your Name
 *
 * This use case demonstrates palindrome checking using a singly linked list.
 */
import java.util.Scanner;

public class UseCase8PalindromeCheckerApp {

    // Node class for singly linked list
    static class Node {
        char data;
        Node next;

        Node(char data) {
            this.data = data;
            this.next = null;
        }
    }

    // Function to build linked list from string
    private static Node buildLinkedList(String str) {
        Node head = null;
        Node tail = null;
        for (char c : str.toCharArray()) {
            Node newNode = new Node(c);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }
        return head;
    }

    // Function to reverse linked list
    private static Node reverseList(Node head) {
        Node prev = null;
        Node current = head;
        while (current != null) {
            Node nextTemp = current.next;
            current.next = prev;
            prev = current;
            current = nextTemp;
        }
        return prev;
    }

    // Function to check palindrome using linked list
    private static boolean isPalindrome(Node head) {
        if (head == null || head.next == null) return true;

        // Find middle using slow and fast pointers
        Node slow = head;
        Node fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse second half
        Node secondHalfStart = reverseList(slow.next);

        // Compare both halves
        Node firstHalf = head;
        Node secondHalf = secondHalfStart;
        boolean palindrome = true;
        while (secondHalf != null) {
            if (firstHalf.data != secondHalf.data) {
                palindrome = false;
                break;
            }
            firstHalf = firstHalf.next;
            secondHalf = secondHalf.next;
        }

        // Restore the second half (optional)
        slow.next = reverseList(secondHalfStart);

        return palindrome;
    }

    public static void main(String[] args) {
        System.out.println("Palindrome Checker App - Version 8.0");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string to check if it's a palindrome: ");
        String input = scanner.nextLine();

        // Remove spaces and convert to lowercase
        String cleanedInput = input.replaceAll("\\s+", "").toLowerCase();

        // Build linked list
        Node head = buildLinkedList(cleanedInput);

        // Check palindrome
        if (isPalindrome(head)) {
            System.out.println("'" + input + "' is a palindrome.");
        } else {
            System.out.println("'" + input + "' is NOT a palindrome.");
        }

        scanner.close();
    }
}