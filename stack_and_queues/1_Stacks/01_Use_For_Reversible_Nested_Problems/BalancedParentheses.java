import java.util.ArrayDeque;
import java.util.Deque;

public class BalancedParentheses {

    static boolean isBalanced(String expression) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : expression.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char open = stack.pop();
                if ((c == ')' && open != '(') || (c == ']' && open != '[') || (c == '}' && open != '{')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    static String reverse(String text) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : text.toCharArray()) {
            stack.push(c);
        }
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String[] tests = {"{[()]}", "([)]", "((a+b)*c)", "((", "}{", ""};
        System.out.println("--- Balanced Parentheses (nested structure) ---");
        for (String t : tests) {
            System.out.println("\"" + t + "\" -> " + (isBalanced(t) ? "Balanced" : "Not Balanced"));
        }
        System.out.println("\n--- Reversal using Stack ---");
        System.out.println("Hello World -> " + reverse("Hello World"));
    }
}
