public class BoundedQueue {

    static class FixedQueue {
        private final int[] data;
        private int front = 0;
        private int size = 0;

        FixedQueue(int capacity) {
            data = new int[capacity];
        }

        boolean isEmpty() {
            return size == 0;
        }

        boolean isFull() {
            return size == data.length;
        }

        boolean enqueue(int value) {
            if (isFull()) {
                System.out.println("Queue Overflow! Cannot enqueue " + value);
                return false;
            }
            data[(front + size) % data.length] = value;
            size++;
            System.out.println("Enqueued " + value);
            return true;
        }

        Integer dequeue() {
            if (isEmpty()) {
                System.out.println("Queue Underflow! Nothing to dequeue");
                return null;
            }
            int value = data[front];
            front = (front + 1) % data.length;
            size--;
            return value;
        }
    }

    public static void main(String[] args) {
        FixedQueue queue = new FixedQueue(3);
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.enqueue(4);

        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
    }
}
