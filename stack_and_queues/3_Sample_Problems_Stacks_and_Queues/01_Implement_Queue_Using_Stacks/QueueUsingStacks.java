import java.util.Scanner;
import java.util.Stack;

public class QueueUsingStacks {

    static class MyQueue {
        private final Stack<Integer> inStack = new Stack<>();
        private final Stack<Integer> outStack = new Stack<>();

        void enqueue(int x) {
            inStack.push(x);
        }

        private void transfer() {
            if (outStack.isEmpty()) {
                while (!inStack.isEmpty()) {
                    outStack.push(inStack.pop());
                }
            }
        }

        int dequeue() {
            if (isEmpty()) {
                throw new IllegalStateException("Queue Underflow");
            }
            transfer();
            return outStack.pop();
        }

        int peek() {
            if (isEmpty()) {
                throw new IllegalStateException("Queue is empty");
            }
            transfer();
            return outStack.peek();
        }

        boolean isEmpty() {
            return inStack.isEmpty() && outStack.isEmpty();
        }

        int size() {
            return inStack.size() + outStack.size();
        }

        void display() {
            if (isEmpty()) {
                System.out.println("Queue is empty.");
                return;
            }
            StringBuilder sb = new StringBuilder("Front -> ");
            for (int i = outStack.size() - 1; i >= 0; i--) {
                sb.append(outStack.get(i)).append(" ");
            }
            for (int i = 0; i < inStack.size(); i++) {
                sb.append(inStack.get(i)).append(" ");
            }
            sb.append("<- Rear");
            System.out.println(sb);
        }
    }

    static Scanner sc = new Scanner(System.in);

    static int readInt(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, try again.");
            }
        }
    }

    public static void main(String[] args) {
        MyQueue queue = new MyQueue();
        int choice;
        do {
            System.out.println("\n===== QUEUE USING TWO STACKS =====");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Peek (Front)");
            System.out.println("4. Display");
            System.out.println("5. Size");
            System.out.println("0. Exit");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    queue.enqueue(readInt("Enter element: "));
                    System.out.println("Enqueued.");
                    break;
                case 2:
                    if (queue.isEmpty()) {
                        System.out.println("Queue is empty.");
                    } else {
                        System.out.println("Dequeued: " + queue.dequeue());
                    }
                    break;
                case 3:
                    if (queue.isEmpty()) {
                        System.out.println("Queue is empty.");
                    } else {
                        System.out.println("Front element: " + queue.peek());
                    }
                    break;
                case 4:
                    queue.display();
                    break;
                case 5:
                    System.out.println("Size: " + queue.size());
                    break;
                case 0:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
