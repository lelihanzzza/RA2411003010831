import java.util.Stack;

public class UC5 {
    public static void main(String[] args) {
        String input = "noon";
        System.out.println("Input: " + input);
        System.out.println("Is palindrome: " + isPalindromeUsingStack(input));
    }

    private static boolean isPalindromeUsingStack(String text) {
        Stack<Character> stack = new Stack<>();
        for (char c : text.toCharArray()) {
            stack.push(c);
        }

        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        return text.equals(reversed.toString());
    }
}