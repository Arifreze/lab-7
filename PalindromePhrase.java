import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class PalindromePhrase {

    public static boolean isPalindrome(String phrase) {
        Stack<Character> stack = new Stack<>();
        Queue<Character> queue = new LinkedList<>();

        for (int i = 0; i < phrase.length(); i++) {
            char ch = phrase.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                char normalized = Character.toLowerCase(ch);
                stack.push(normalized);
                queue.offer(normalized);
            }
        }

        while (!stack.isEmpty() && !queue.isEmpty()) {
            if (!stack.pop().equals(queue.poll())) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            if (!scanner.hasNextLine()) {
                return;
            }
            int t = Integer.parseInt(scanner.nextLine().trim());
            for (int i = 0; i < t && scanner.hasNextLine(); i++) {
                String line = scanner.nextLine();
                System.out.println(isPalindrome(line) ? "Yes" : "No");
            }
        }
    }
}
