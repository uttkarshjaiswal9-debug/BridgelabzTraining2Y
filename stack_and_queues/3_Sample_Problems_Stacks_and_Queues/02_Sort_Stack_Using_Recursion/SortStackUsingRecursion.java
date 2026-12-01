import java.util.Scanner;
import java.util.Stack;

public class SortStackUsingRecursion {

    static void sortStack(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return;
        }
        int top = stack.pop();
        sortStack(stack);
        insertSorted(stack, top);
    }

    static void insertSorted(Stack<Integer> stack, int element) {
        if (stack.isEmpty() || stack.peek() <= element) {
            stack.push(element);
            return;
        }
        int top = stack.pop();
        insertSorted(stack, element);
        stack.push(top);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        Stack<Integer> stack = new Stack<>();
        System.out.println("Enter " + n + " elements (pushed from left to right):");
        for (int i = 0; i < n; i++) {
            stack.push(sc.nextInt());
        }

        System.out.println("Stack before sorting (bottom -> top): " + stack);
        sortStack(stack);
        System.out.println("Stack after sorting  (bottom -> top): " + stack);
        System.out.println("Top element (largest): " + (stack.isEmpty() ? "none" : stack.peek()));
        sc.close();
    }
}
