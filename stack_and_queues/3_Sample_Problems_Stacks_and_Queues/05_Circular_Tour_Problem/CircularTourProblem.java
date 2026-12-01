import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class CircularTourProblem {

    static int findStartingPump(int[] petrol, int[] distance) {
        int n = petrol.length;
        Queue<Integer> tour = new LinkedList<>();
        int surplus = 0;
        int totalSurplus = 0;

        for (int i = 0; i < n; i++) {
            int net = petrol[i] - distance[i];
            tour.offer(i);
            surplus += net;
            totalSurplus += net;

            while (surplus < 0 && !tour.isEmpty()) {
                int removed = tour.poll();
                surplus -= petrol[removed] - distance[removed];
            }
        }

        if (totalSurplus < 0 || tour.isEmpty()) {
            return -1;
        }
        return tour.peek();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of petrol pumps: ");
        int n = sc.nextInt();

        int[] petrol = new int[n];
        int[] distance = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Pump " + i + " -> petrol: ");
            petrol[i] = sc.nextInt();
            System.out.print("Pump " + i + " -> distance to next pump: ");
            distance[i] = sc.nextInt();
        }

        int start = findStartingPump(petrol, distance);
        if (start == -1) {
            System.out.println("Circular tour is not possible.");
        } else {
            System.out.println("Start the tour from pump index: " + start);
        }
        sc.close();
    }
}
