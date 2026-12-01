import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class FifoTaskScheduler {

    static void runTasks(Queue<String> tasks) {
        int order = 1;
        while (!tasks.isEmpty()) {
            System.out.println(order++ + ". Executing: " + tasks.poll());
        }
    }

    static List<Integer> bfs(List<List<Integer>> graph, int start) {
        List<Integer> visitOrder = new ArrayList<>();
        boolean[] visited = new boolean[graph.size()];
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);
        visited[start] = true;
        while (!queue.isEmpty()) {
            int node = queue.poll();
            visitOrder.add(node);
            for (int next : graph.get(node)) {
                if (!visited[next]) {
                    visited[next] = true;
                    queue.offer(next);
                }
            }
        }
        return visitOrder;
    }

    public static void main(String[] args) {
        System.out.println("--- Task Scheduling (FIFO) ---");
        Queue<String> tasks = new LinkedList<>();
        tasks.offer("Send Email");
        tasks.offer("Generate Report");
        tasks.offer("Backup Database");
        runTasks(tasks);

        System.out.println("\n--- Breadth First Search ---");
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            graph.add(new ArrayList<>());
        }
        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {2, 4}, {3, 5}, {4, 5}};
        for (int[] e : edges) {
            graph.get(e[0]).add(e[1]);
            graph.get(e[1]).add(e[0]);
        }
        System.out.println("BFS from node 0: " + bfs(graph, 0));
    }
}
