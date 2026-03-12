import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class UC6 {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        Stack<Integer> stack = new Stack<>();

        for (int i = 1; i <= 3; i++) {
            queue.offer(i);
            stack.push(i);
        }

        System.out.println("FIFO using Queue:");
        while (!queue.isEmpty()) {
            System.out.print(queue.poll() + " ");
        }

        System.out.println("\nLIFO using Stack:");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
        System.out.println();
    }
}