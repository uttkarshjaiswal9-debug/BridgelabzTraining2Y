import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ZeroSumSubarrays {

    static List<int[]> findZeroSumSubarrays(int[] arr) {
        List<int[]> result = new ArrayList<>();
        Map<Integer, List<Integer>> sumMap = new HashMap<>();

        List<Integer> initial = new ArrayList<>();
        initial.add(-1);
        sumMap.put(0, initial);

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (sumMap.containsKey(sum)) {
                for (int prevIndex : sumMap.get(sum)) {
                    result.add(new int[]{prevIndex + 1, i});
                }
            }
            sumMap.computeIfAbsent(sum, k -> new ArrayList<>()).add(i);
        }
        return result;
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

        List<int[]> result = findZeroSumSubarrays(arr);
        if (result.isEmpty()) {
            System.out.println("No zero-sum subarray found.");
        } else {
            System.out.println("Total zero-sum subarrays: " + result.size());
            for (int[] r : result) {
                StringBuilder sb = new StringBuilder();
                for (int i = r[0]; i <= r[1]; i++) {
                    sb.append(arr[i]).append(i < r[1] ? ", " : "");
                }
                System.out.println("Index " + r[0] + " to " + r[1] + " -> [" + sb + "]");
            }
        }
        sc.close();
    }
}
