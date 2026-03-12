import java.util.Stack;

public class UC12 {
    private enum Algorithm {
        REVERSE_STRING,
        TWO_POINTER,
        STACK_BASED
    }

    public static void main(String[] args) {
        String input = "rotor";
        Algorithm selected = Algorithm.STACK_BASED;

        System.out.println("Input: " + input);
        System.out.println("Selected algorithm: " + selected);
        System.out.println("Is palindrome: " + checkPalindrome(input, selected));
    }

    private static boolean checkPalindrome(String text, Algorithm algorithm) {
        return switch (algorithm) {
            case REVERSE_STRING -> byReverse(text);
            case TWO_POINTER -> byTwoPointer(text);
            case STACK_BASED -> byStack(text);
        };
    }

    private static boolean byReverse(String text) {
        return text.equals(new StringBuilder(text).reverse().toString());
    }

    private static boolean byTwoPointer(String text) {
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    private static boolean byStack(String text) {
        Stack<Character> stack = new Stack<>();
        for (char c : text.toCharArray()) {
            stack.push(c);
        }

        for (char c : text.toCharArray()) {
            if (c != stack.pop()) {
                return false;
            }
        }
        return true;
    }
}