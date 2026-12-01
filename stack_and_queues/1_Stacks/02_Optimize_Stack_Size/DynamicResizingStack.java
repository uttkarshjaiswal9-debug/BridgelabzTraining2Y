import java.util.Stack;

public class DynamicResizingStack {

    static class ResizingStack {
        private int[] data = new int[2];
        private int top = -1;

        void push(int value) {
            if (top == data.length - 1) {
                resize(data.length * 2);
            }
            data[++top] = value;
        }

        int pop() {
            if (top == -1) {
                throw new IllegalStateException("Stack Underflow");
            }
            int value = data[top--];
            if (top >= 0 && top + 1 <= data.length / 4) {
                resize(data.length / 2);
            }
            return value;
        }

        private void resize(int newCapacity) {
            int[] copy = new int[newCapacity];
            System.arraycopy(data, 0, copy, 0, top + 1);
            data = copy;
            System.out.println("   (capacity changed to " + newCapacity + ")");
        }

        int size() {
            return top + 1;
        }

        int capacity() {
            return data.length;
        }
    }

    public static void main(String[] args) {
        ResizingStack stack = new ResizingStack();
        System.out.println("Pushing 1 to 9:");
        for (int i = 1; i <= 9; i++) {
            stack.push(i);
            System.out.println("Pushed " + i + " | size=" + stack.size() + " capacity=" + stack.capacity());
        }
        System.out.println("\nPopping 7 elements:");
        for (int i = 0; i < 7; i++) {
            System.out.println("Popped " + stack.pop() + " | size=" + stack.size() + " capacity=" + stack.capacity());
        }

        System.out.println("\nJava's built-in dynamic Stack:");
        Stack<Integer> javaStack = new Stack<>();
        for (int i = 1; i <= 5; i++) {
            javaStack.push(i);
        }
        System.out.println(javaStack);
    }
}
