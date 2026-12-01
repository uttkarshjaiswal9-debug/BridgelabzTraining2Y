import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueTypesDemo {

    public static void main(String[] args) {
        System.out.println("--- Simple Queue (FIFO) ---");
        Queue<String> simple = new LinkedList<>();
        simple.offer("A");
        simple.offer("B");
        simple.offer("C");
        System.out.print("Served in order: ");
        while (!simple.isEmpty()) {
            System.out.print(simple.poll() + " ");
        }

        System.out.println("\n\n--- Deque (add / remove from both ends) ---");
        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("B");
        deque.addFirst("A");
        deque.addLast("C");
        deque.addLast("D");
        System.out.println("Deque: " + deque);
        System.out.println("Removed first: " + deque.pollFirst());
        System.out.println("Removed last : " + deque.pollLast());
        System.out.println("Deque now    : " + deque);

        System.out.println("\n--- Priority Queue (lowest number = highest priority) ---");
        PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> x[0] - y[0]);
        pq.offer(new int[]{3, 'C'});
        pq.offer(new int[]{1, 'A'});
        pq.offer(new int[]{2, 'B'});
        System.out.print("Processed by priority: ");
        while (!pq.isEmpty()) {
            int[] item = pq.poll();
            System.out.print("(priority " + item[0] + ", task " + (char) item[1] + ") ");
        }
        System.out.println();
    }
}
