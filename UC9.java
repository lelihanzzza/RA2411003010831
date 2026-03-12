public class UC9 {
    public static void main(String[] args) {
        String input = "malayalam";
        System.out.println("Input: " + input);
        System.out.println("Is palindrome: " + isPalindromeRecursive(input, 0, input.length() - 1));
    }

    private static boolean isPalindromeRecursive(String text, int left, int right) {
        if (left >= right) {
            return true;
        }
        if (text.charAt(left) != text.charAt(right)) {
            return false;
        }
        return isPalindromeRecursive(text, left + 1, right - 1);
    }
}