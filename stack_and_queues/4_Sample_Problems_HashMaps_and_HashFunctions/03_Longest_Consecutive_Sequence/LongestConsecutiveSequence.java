import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LongestConsecutiveSequence {

    static int[] longestConsecutive(int[] arr) {
        Map<Integer, Boolean> map = new HashMap<>();
        for (int num : arr) {
            map.put(num, true);
        }

        int bestLength = 0;
        int bestStart = 0;

        for (int num : map.keySet()) {
            if (!map.containsKey(num - 1)) {
                int length = 1;
                while (map.containsKey(num + length)) {
                    length++;
                }
                if (length > bestLength) {
                    bestLength = length;
                    bestStart = num;
                }
            }
        }
        return new int[]{bestLength, bestStart};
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

        if (n == 0) {
            System.out.println("Length of longest consecutive sequence: 0");
        } else {
            int[] res = longestConsecutive(arr);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < res[0]; i++) {
                sb.append(res[1] + i).append(i < res[0] - 1 ? ", " : "");
            }
            System.out.println("Length of longest consecutive sequence: " + res[0]);
            System.out.println("Sequence: [" + sb + "]");
        }
        sc.close();
    }
}
