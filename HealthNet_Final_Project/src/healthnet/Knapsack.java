package healthnet;

class Knapsack {
    public static int solve(int[] cost, int[] value, int budget) {
        int n = cost.length;
        int[][] dp = new int[n + 1][budget + 1];

        for (int i = 1; i <= n; i++) {
            for (int b = 1; b <= budget; b++) {
                if (cost[i - 1] <= b) {
                    dp[i][b] = Math.max(value[i - 1] + dp[i - 1][b - cost[i - 1]], dp[i - 1][b]);
                } else {
                    dp[i][b] = dp[i - 1][b];
                }
            }
        }
        return dp[n][budget];
    }
}
