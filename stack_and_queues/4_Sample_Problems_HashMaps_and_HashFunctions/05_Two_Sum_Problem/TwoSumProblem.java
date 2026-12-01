import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TwoSumProblem {

    static int[] twoSum(int[] arr, int target) {
        Map<Integer, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int needed = target - arr[i];
            if (indexMap.containsKey(needed)) {
                return new int[]{indexMap.get(needed), i};
            }
            indexMap.put(arr[i], i);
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

        int[] result = twoSum(arr, target);
        if (result == null) {
            System.out.println("No two indices found with sum " + target);
        } else {
            System.out.println("Indices: [" + result[0] + ", " + result[1] + "]");
            System.out.println("Values : " + arr[result[0]] + " + " + arr[result[1]] + " = " + target);
        }
        sc.close();
    }
}
