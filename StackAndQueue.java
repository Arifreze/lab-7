import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class StackAndQueue {

    public static String processLine(String line) {
        Stack<Character> stack = new Stack<>();
        Queue<Character> queue = new LinkedList<>();

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (Character.isLetter(ch)) {
                stack.push(ch);
            } else if (ch == '*') {
                if (!stack.isEmpty()) {
                    queue.offer(stack.pop());
                }
            }
        }

        return formatStack(stack) + " " + formatQueue(queue);
    }

    private static String formatStack(Stack<Character> stack) {
        if (stack.isEmpty()) {
            return "[ ]";
        }
        StringBuilder sb = new StringBuilder("[");
        while (!stack.isEmpty()) {
            sb.append(' ').append(stack.pop());
        }
        sb.append(" ]");
        return sb.toString();
    }

    private static String formatQueue(Queue<Character> queue) {
        if (queue.isEmpty()) {
            return "[ ]";
        }
        StringBuilder sb = new StringBuilder("[");
        while (!queue.isEmpty()) {
            sb.append(' ').append(queue.poll());
        }
        sb.append(" ]");
        return sb.toString();
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            if (!scanner.hasNextLine()) {
                return;
            }
            int t = Integer.parseInt(scanner.nextLine().trim());
            for (int i = 0; i < t && scanner.hasNextLine(); i++) {
                String line = scanner.nextLine();
                System.out.println(processLine(line));
            }
        }
    }
}
