import java.util.Arrays;

class Solution {
    public static int binarySearchPosition(int[] arr, int size, int target) {
        int low = 0;
        int high = size - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == target)
                return mid;
            else if (arr[mid] < target)
                low = mid + 1;
            else
                high = mid - 1;
        }

        return low; 
    }

    public int maxEnvelopes(int[][] envelopes) {
        if (envelopes == null || envelopes.length == 0) return 0;

        Arrays.sort(envelopes, (a, b) -> {
            if (a[0] != b[0])
                return a[0] - b[0];
            else
                return b[1] - a[1]; 
        });

        int[] heights = new int[envelopes.length];
        for (int i = 0; i < envelopes.length; i++) {
            heights[i] = envelopes[i][1];
        }

        int[] lis = new int[heights.length];
        int length = 0;

        for (int h : heights) {
            int pos = binarySearchPosition(lis, length, h);
            lis[pos] = h;
            if (pos == length) {
                length++;
            }
        }

        return length;
    }
}
