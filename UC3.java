public class UC3 {
    public static void main(String[] args) {
        String input = "level";
        String reversed = new StringBuilder(input).reverse().toString();

        System.out.println("Input: " + input);
        System.out.println("Reversed: " + reversed);
        System.out.println("Is palindrome: " + input.equals(reversed));
    }
}