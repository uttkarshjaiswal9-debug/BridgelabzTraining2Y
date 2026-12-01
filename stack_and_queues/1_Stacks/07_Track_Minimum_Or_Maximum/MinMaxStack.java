import java.util.ArrayDeque;
import java.util.Deque;

public class MinMaxStack {

    static class MinMax {
        private final Deque<Integer> main = new ArrayDeque<>();
        private final Deque<Integer> minStack = new ArrayDeque<>();
        private final Deque<Integer> maxStack = new ArrayDeque<>();

        void push(int value) {
            main.push(value);
            if (minStack.isEmpty() || value <= minStack.peek()) {
                minStack.push(value);
            }
            if (maxStack.isEmpty() || value >= maxStack.peek()) {
                maxStack.push(value);
            }
        }

        int pop() {
            if (main.isEmpty()) {
                throw new IllegalStateException("Stack Underflow");
            }
            int value = main.pop();
            if (value == minStack.peek()) {
                minStack.pop();
            }
            if (value == maxStack.peek()) {
                maxStack.pop();
            }
            return value;
        }

        int getMin() {
            return minStack.peek();
        }

        int getMax() {
            return maxStack.peek();
        }

        boolean isEmpty() {
            return main.isEmpty();
        }
    }

    public static void main(String[] args) {
        MinMax stack = new MinMax();
        int[] values = {5, 3, 8, 1, 9, 2};
        for (int v : values) {
            stack.push(v);
            System.out.println("Pushed " + v + " | min=" + stack.getMin() + " max=" + stack.getMax());
        }
        System.out.println();
        while (!stack.isEmpty()) {
            int popped = stack.pop();
            String info = stack.isEmpty() ? "stack is empty" : "min=" + stack.getMin() + " max=" + stack.getMax();
            System.out.println("Popped " + popped + " | " + info);
        }
    }
}
