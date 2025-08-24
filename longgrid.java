class Solution {
    int[][] move = {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};
    int MOD = 1_000_000_007;

    private int findPath(int R, int C, int[][] dp, int row, int col, int[][] grid) {
        if (dp[row][col] != -1) 
            return dp[row][col];

        int count = 1;  // Each cell is a path itself

        for (int[] m : move) {
            int adjr = row + m[0];
            int adjc = col + m[1];

            if (adjr >= 0 && adjr < R && adjc >= 0 && adjc < C && grid[adjr][adjc] > grid[row][col]) {
                count = (count + findPath(R, C, dp, adjr, adjc, grid)) % MOD;
            }
        }

        return dp[row][col] = count;
    }

    public int countPaths(int[][] grid) {
        int R = grid.length;
        int C = grid[0].length;
        int[][] dp = new int[R][C];

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                dp[i][j] = -1;
            }
        }

        int sum = 0;
        for (int row = 0; row < R; row++) {
            for (int col = 0; col < C; col++) {
                sum = (sum + findPath(R, C, dp, row, col, grid)) % MOD;
            }
        }

        return sum;
    }
}
