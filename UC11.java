public class UC11 {
    public static void main(String[] args) {
        PalindromeService service = new PalindromeService();
        String input = "civic";

        System.out.println("Input: " + input);
        System.out.println("Is palindrome: " + service.isPalindrome(input));
    }
}

class PalindromeService {
    public boolean isPalindrome(String text) {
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
}