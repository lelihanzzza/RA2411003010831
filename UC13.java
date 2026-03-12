import java.util.Stack;

public class UC13 {
    public static void main(String[] args) {
        String input = "Able was I ere I saw Elba";
        String normalized = input.replaceAll("\\s+", "").toLowerCase();
        int iterations = 100000;

        long reverseTime = benchmarkReverse(normalized, iterations);
        long pointerTime = benchmarkTwoPointer(normalized, iterations);
        long stackTime = benchmarkStack(normalized, iterations);

        System.out.println("Input: " + input);
        System.out.println("Iterations per algorithm: " + iterations);
        System.out.println("Reverse-string approach (ns): " + reverseTime);
        System.out.println("Two-pointer approach (ns): " + pointerTime);
        System.out.println("Stack approach (ns): " + stackTime);
    }

    private static long benchmarkReverse(String text, int iterations) {
        long start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            byReverse(text);
        }
        return System.nanoTime() - start;
    }

    private static long benchmarkTwoPointer(String text, int iterations) {
        long start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            byTwoPointer(text);
        }
        return System.nanoTime() - start;
    }

    private static long benchmarkStack(String text, int iterations) {
        long start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            byStack(text);
        }
        return System.nanoTime() - start;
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