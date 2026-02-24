
public class PalindromeContext {

    private PalindromeStrategy strategy;

    // Inject strategy at runtime
    public void setStrategy(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean executeStrategy(String input) {
        if (strategy == null) {
            throw new IllegalStateException("PalindromeStrategy not set");
        }
        return strategy.isPalindrome(input);
    }
}