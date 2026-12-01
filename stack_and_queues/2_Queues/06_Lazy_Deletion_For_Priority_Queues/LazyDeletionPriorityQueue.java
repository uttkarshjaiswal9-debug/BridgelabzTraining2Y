import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

public class LazyDeletionPriorityQueue {

    static class Task {
        int id;
        String name;
        int priority;

        Task(int id, String name, int priority) {
            this.id = id;
            this.name = name;
            this.priority = priority;
        }

        @Override
        public String toString() {
            return "Task " + id + " (" + name + ", priority " + priority + ")";
        }
    }

    static class LazyPriorityQueue {
        private final PriorityQueue<Task> queue = new PriorityQueue<>((a, b) -> a.priority - b.priority);
        private final Set<Integer> deletedIds = new HashSet<>();
        private int liveCount = 0;

        void add(Task task) {
            queue.offer(task);
            liveCount++;
        }

        void markDeleted(int id) {
            if (deletedIds.add(id)) {
                liveCount--;
                System.out.println("Marked task " + id + " as deleted (lazy)");
            }
        }

        private void cleanTop() {
            while (!queue.isEmpty() && deletedIds.contains(queue.peek().id)) {
                Task removed = queue.poll();
                deletedIds.remove(removed.id);
                System.out.println("   (cleanup removed " + removed + ")");
            }
        }

        Task poll() {
            cleanTop();
            if (queue.isEmpty()) {
                return null;
            }
            liveCount--;
            return queue.poll();
        }

        int size() {
            return liveCount;
        }
    }

    public static void main(String[] args) {
        LazyPriorityQueue pq = new LazyPriorityQueue();
        pq.add(new Task(1, "Backup", 3));
        pq.add(new Task(2, "Email", 1));
        pq.add(new Task(3, "Report", 2));
        pq.add(new Task(4, "Cleanup", 4));

        pq.markDeleted(2);
        pq.markDeleted(4);
        System.out.println("Live tasks: " + pq.size() + "\n");

        Task t;
        while ((t = pq.poll()) != null) {
            System.out.println("Processing: " + t);
        }
    }
}
