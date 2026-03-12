public class UC4 {
    public static void main(String[] args) {
        String input = "racecar";
        System.out.println("Input: " + input);
        System.out.println("Is palindrome: " + isPalindromeByCharArray(input));
    }

    private static boolean isPalindromeByCharArray(String text) {
        char[] chars = text.toCharArray();
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            if (chars[left] != chars[right]) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}