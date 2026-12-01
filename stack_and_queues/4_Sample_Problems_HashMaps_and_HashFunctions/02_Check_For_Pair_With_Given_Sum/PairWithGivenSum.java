import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PairWithGivenSum {

    static int[] findPair(int[] arr, int target) {
        Map<Integer, Integer> visited = new HashMap<>();
        for (int current : arr) {
            int needed = target - current;
            if (visited.containsKey(needed)) {
                return new int[]{needed, current};
            }
            visited.put(current, 1);
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target sum: ");
        int target = sc.nextInt();

        int[] pair = findPair(arr, target);
        if (pair == null) {
            System.out.println("No pair found with sum " + target);
        } else {
            System.out.println("Pair exists: (" + pair[0] + ", " + pair[1] + ") -> " + pair[0] + " + " + pair[1] + " = " + target);
        }
        sc.close();
    }
}
