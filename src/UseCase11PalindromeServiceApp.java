

public class UseCase11PalindromeServiceApp {

    public static void main(String[] args) {

        PalindromeChecker checker = new PalindromeChecker();

        String input = "No lemon, no melon";

        System.out.println("Input String: " + input);

        boolean result = checker.checkPalindrome(input);

        if (result) {
            System.out.println("Result: It is a Palindrome.");
        } else {
            System.out.println("Result: It is NOT a Palindrome.");
        }

        System.out.println("Program executed successfully.");
    }
}