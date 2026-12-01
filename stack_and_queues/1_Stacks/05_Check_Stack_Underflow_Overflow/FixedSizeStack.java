public class FixedSizeStack {

    static class BoundedStack {
        private final int[] data;
        private int top = -1;

        BoundedStack(int capacity) {
            data = new int[capacity];
        }

        boolean isEmpty() {
            return top == -1;
        }

        boolean isFull() {
            return top == data.length - 1;
        }

        boolean push(int value) {
            if (isFull()) {
                System.out.println("Stack Overflow! Cannot push " + value);
                return false;
            }
            data[++top] = value;
            System.out.println("Pushed " + value);
            return true;
        }

        Integer pop() {
            if (isEmpty()) {
                System.out.println("Stack Underflow! Nothing to pop");
                return null;
            }
            return data[top--];
        }

        Integer peek() {
            return isEmpty() ? null : data[top];
        }
    }

    public static void main(String[] args) {
        BoundedStack stack = new BoundedStack(3);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println("Top element: " + stack.peek());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());
    }
}
