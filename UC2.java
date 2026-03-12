public class UC2 {
    public static void main(String[] args) {
        String value = "madam";
        boolean isPalindrome = isPalindromeSimple(value);

        System.out.println("Hardcoded string: " + value);
        System.out.println("Is palindrome: " + isPalindrome);
    }

    private static boolean isPalindromeSimple(String text) {
        return text.equals(new StringBuilder(text).reverse().toString());
    }
}