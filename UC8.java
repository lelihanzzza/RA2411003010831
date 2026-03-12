public class UC8 {
    private static class Node {
        char value;
        Node next;

        Node(char value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        String input = "radar";
        Node head = buildList(input);

        System.out.println("Input: " + input);
        System.out.println("Is palindrome: " + isPalindromeLinkedList(head));
    }

    private static Node buildList(String text) {
        Node dummy = new Node('\0');
        Node tail = dummy;
        for (char c : text.toCharArray()) {
            tail.next = new Node(c);
            tail = tail.next;
        }
        return dummy.next;
    }

    private static boolean isPalindromeLinkedList(Node head) {
        if (head == null || head.next == null) {
            return true;
        }

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        Node secondHalf = reverse(slow);
        Node firstHalf = head;
        Node check = secondHalf;

        while (check != null) {
            if (firstHalf.value != check.value) {
                return false;
            }
            firstHalf = firstHalf.next;
            check = check.next;
        }
        return true;
    }

    private static Node reverse(Node head) {
        Node prev = null;
        Node current = head;

        while (current != null) {
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }
}