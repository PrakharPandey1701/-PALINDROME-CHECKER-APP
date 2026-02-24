
import java.util.Stack;

public class PalindromeChecker {

    // Private internal data structure (stack)
    private Stack<Character> stack;

    // Constructor
    public PalindromeChecker() {
        stack = new Stack<>();
    }


    public boolean checkPalindrome(String input) {
        // Clear stack
        stack.clear();

        // Normalize input (case-insensitive, remove spaces)
        String normalized = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        // Push characters to stack
        for (int i = 0; i < normalized.length(); i++) {
            stack.push(normalized.charAt(i));
        }

        // Pop characters and compare
        for (int i = 0; i < normalized.length(); i++) {
            if (normalized.charAt(i) != stack.pop()) {
                return false;
            }
        }

        return true;
    }
}