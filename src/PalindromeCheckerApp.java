
public class PalindromeCheckerApp {


    public static boolean isPalindrome(String str) {
        // Normalize string: remove non-alphanumeric characters and convert to lowercase
        String normalized = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        int start = 0;
        int end = normalized.length() - 1;

        while (start < end) {
            if (normalized.charAt(start) != normalized.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }

        return true;
    }

    public static void main(String[] args) {

        String input = "A man a plan a canal Panama";

        System.out.println("Input String: " + input);

        if (isPalindrome(input)) {
            System.out.println("Result: It is a Palindrome (case-insensitive, spaces ignored).");
        } else {
            System.out.println("Result: It is NOT a Palindrome.");
        }

        System.out.println("Program executed successfully.");
    }
}