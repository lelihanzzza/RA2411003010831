import java.util.ArrayDeque;
import java.util.Deque;

public class UC7 {
    public static void main(String[] args) {
        String input = "refer";
        System.out.println("Input: " + input);
        System.out.println("Is palindrome: " + isPalindromeUsingDeque(input));
    }

    private static boolean isPalindromeUsingDeque(String text) {
        Deque<Character> deque = new ArrayDeque<>();
        for (char c : text.toCharArray()) {
            deque.addLast(c);
        }

        while (deque.size() > 1) {
            if (!deque.removeFirst().equals(deque.removeLast())) {
                return false;
            }
        }
        return true;
    }
}