import java.util.ArrayDeque;
import java.util.Deque;

public class ReverseString {
    public String reverse(String input) {
        char[] array = input.toCharArray();
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : array) {
            stack.offerFirst(c);
        }
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pollFirst());

        }
        return result.toString();
    }
}
