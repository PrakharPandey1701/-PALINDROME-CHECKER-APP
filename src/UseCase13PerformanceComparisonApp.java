
import java.util.Deque;
import java.util.LinkedList;
import java.util.Stack;

public class UseCase13PerformanceComparisonApp {

    // Stack-based palindrome
    public static boolean stackPalindrome(String input) {
        String normalized = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        Stack<Character> stack = new Stack<>();
        for (char ch : normalized.toCharArray()) stack.push(ch);
        for (char ch : normalized.toCharArray()) if (ch != stack.pop()) return false;
        return true;
    }

    // Deque-based palindrome
    public static boolean dequePalindrome(String input) {
        String normalized = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        Deque<Character> deque = new LinkedList<>();
        for (char ch : normalized.toCharArray()) deque.addLast(ch);
        while (deque.size() > 1) if (deque.removeFirst() != deque.removeLast()) return false;
        return true;
    }

    // Recursive palindrome
    public static boolean recursivePalindrome(String str, int start, int end) {
        if (start >= end) return true;
        if (str.charAt(start) != str.charAt(end)) return false;
        return recursivePalindrome(str, start + 1, end - 1);
    }

    public static void main(String[] args) {

        String input = "A man a plan a canal Panama";
        String normalized = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        System.out.println("Input String: " + input);

        // Stack Strategy
        long startTime = System.nanoTime();
        boolean stackResult = stackPalindrome(input);
        long endTime = System.nanoTime();
        System.out.println("Stack Strategy: " + (stackResult ? "Palindrome" : "Not Palindrome") +
                " | Time: " + (endTime - startTime) + " ns");

        // Deque Strategy
        startTime = System.nanoTime();
        boolean dequeResult = dequePalindrome(input);
        endTime = System.nanoTime();
        System.out.println("Deque Strategy: " + (dequeResult ? "Palindrome" : "Not Palindrome") +
                " | Time: " + (endTime - startTime) + " ns");

        // Recursive Strategy
        startTime = System.nanoTime();
        boolean recursiveResult = recursivePalindrome(normalized, 0, normalized.length() - 1);
        endTime = System.nanoTime();
        System.out.println("Recursive Strategy: " + (recursiveResult ? "Palindrome" : "Not Palindrome") +
                " | Time: " + (endTime - startTime) + " ns");

        System.out.println("Performance comparison executed successfully.");
    }
}