public class UC10 {
    public static void main(String[] args) {
        String input = "Never Odd Or Even";
        System.out.println("Input: " + input);
        System.out.println("Is palindrome (ignore spaces and case): " + isPalindromeIgnoreSpaceCase(input));
    }

    private static boolean isPalindromeIgnoreSpaceCase(String text) {
        String normalized = text.replaceAll("\\s+", "").toLowerCase();
        int left = 0;
        int right = normalized.length() - 1;

        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}