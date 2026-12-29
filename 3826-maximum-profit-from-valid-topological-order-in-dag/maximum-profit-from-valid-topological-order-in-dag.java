class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] pre = new int[n];

        // Build prerequisite masks
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        int total = 1 << n;

        int[] dp = new int[total];

        // Initialize with minimum values
        Arrays.fill(dp, Integer.MIN_VALUE);

        dp[0] = 0;

        // Traverse all masks
        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == Integer.MIN_VALUE)
                continue;

            // Current position
            int pos = Integer.bitCount(mask) + 1;

            // Try selecting every unprocessed node
            for (int node = 0; node < n; node++) {

                // Check whether node is already processed
                if ((mask & (1 << node)) != 0)
                    continue;

                // Check whether all prerequisites are completed
                if ((pre[node] & mask) == pre[node]) {

                    int newMask = mask | (1 << node);

                    int profit = dp[mask] + score[node] * pos;

                    dp[newMask] = Math.max(
                        dp[newMask],
                        profit
                    );
                }
            }
        }

        return dp[total - 1];
    }
}