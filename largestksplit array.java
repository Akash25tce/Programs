import java.util.*;

public class Hello {
    public static boolean isPossible(int[] arr, int K, int maxSum) {
        int count = 1, sum = 0;
        for (int num : arr) {
            if (sum + num > maxSum) {
                count++;
                sum = num;
                if (count > K) return false;
            } else {
                sum += num;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(), K = sc.nextInt();
        int[] arr = new int[N];
        int maxElem = 0, totalSum = 0;

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
            maxElem = Math.max(maxElem, arr[i]);
            totalSum += arr[i];
        }

        int low = maxElem, high = totalSum, ans = totalSum;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (isPossible(arr, K, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        System.out.println(ans);
    }
}
