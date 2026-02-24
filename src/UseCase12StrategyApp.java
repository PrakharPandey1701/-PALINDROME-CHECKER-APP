

public class UseCase12StrategyApp {

    public static void main(String[] args) {

        String input = "Was it a car or a cat I saw";

        PalindromeContext context = new PalindromeContext();

        // Choose Stack strategy
        context.setStrategy(new StackPalindromeStrategy());
        System.out.println("Using Stack Strategy:");
        System.out.println(input + " -> " + (context.executeStrategy(input) ? "Palindrome" : "Not Palindrome"));

        // Choose Deque strategy
        context.setStrategy(new DequePalindromeStrategy());
        System.out.println("Using Deque Strategy:");
        System.out.println(input + " -> " + (context.executeStrategy(input) ? "Palindrome" : "Not Palindrome"));

        System.out.println("Program executed successfully.");
    }
}
