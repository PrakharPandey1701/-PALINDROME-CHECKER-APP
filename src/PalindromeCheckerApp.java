
public class PalindromeCheckerApp {

    /**
     * Recursive method to check palindrome
     * @param str - input string
     * @param start - starting index
     * @param end - ending index
     * @return true if palindrome, false otherwise
     */
    public static boolean isPalindromeRecursive(String str, int start, int end) {
        // Base condition: If start >= end, all characters matched
        if (start >= end) {
            return true;
        }

        // If characters at start and end do not match
        if (str.charAt(start) != str.charAt(end)) {
            return false;
        }

        // Recursive call for next inner pair
        return isPalindromeRecursive(str, start + 1, end - 1);
    }

    public static void main(String[] args) {

        String input = "deified";

        System.out.println("Input String: " + input);

        boolean result = isPalindromeRecursive(input, 0, input.length() - 1);

        if (result) {
            System.out.println("Result: It is a Palindrome.");
        } else {
            System.out.println("Result: It is NOT a Palindrome.");
        }

        System.out.println("Program executed successfully.");
    }
}