import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;

public class SafeDequeue {

    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();

        System.out.println("--- Unsafe: operating on an empty queue ---");
        System.out.println("poll() on empty queue returns: " + queue.poll());
        try {
            queue.remove();
        } catch (NoSuchElementException e) {
            System.out.println("remove() on empty queue threw NoSuchElementException");
        }

        System.out.println("\n--- Safe: check isEmpty() before dequeue ---");
        queue.offer(10);
        queue.offer(20);
        while (true) {
            if (queue.isEmpty()) {
                System.out.println("Queue is empty, nothing to dequeue");
                break;
            }
            System.out.println("Dequeued: " + queue.poll());
        }
    }
}
