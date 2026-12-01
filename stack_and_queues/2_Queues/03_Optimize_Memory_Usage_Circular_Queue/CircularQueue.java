public class CircularQueue {

    static class RingQueue {
        private final int[] data;
        private int front = 0;
        private int rear = -1;
        private int count = 0;

        RingQueue(int capacity) {
            data = new int[capacity];
        }

        boolean isEmpty() {
            return count == 0;
        }

        boolean isFull() {
            return count == data.length;
        }

        boolean enqueue(int value) {
            if (isFull()) {
                System.out.println("Queue Overflow! Cannot enqueue " + value);
                return false;
            }
            rear = (rear + 1) % data.length;
            data[rear] = value;
            count++;
            return true;
        }

        Integer dequeue() {
            if (isEmpty()) {
                System.out.println("Queue Underflow!");
                return null;
            }
            int value = data[front];
            front = (front + 1) % data.length;
            count--;
            return value;
        }

        void display() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return;
            }
            StringBuilder sb = new StringBuilder("Front -> ");
            for (int i = 0; i < count; i++) {
                sb.append(data[(front + i) % data.length]).append(" ");
            }
            System.out.println(sb + "<- Rear   (front index=" + front + ", rear index=" + rear + ")");
        }
    }

    public static void main(String[] args) {
        RingQueue queue = new RingQueue(4);
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.display();

        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        queue.display();

        System.out.println("Enqueue 50 and 60 reuse the freed space:");
        queue.enqueue(50);
        queue.enqueue(60);
        queue.display();
    }
}
