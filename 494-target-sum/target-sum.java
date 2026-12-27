class Solution {

    int[][] dp;

    public int findTargetSumWays(int[] nums, int target) {

        dp = new int[nums.length][2001];

        for(int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(nums, 0, 0, target);
    }

    public int solve(int[] nums, int index, int sum, int target) {

        if(index == nums.length) {
            return sum == target ? 1 : 0;
        }

        if(dp[index][sum + 1000] != -1) {
            return dp[index][sum + 1000];
        }

        int positive = solve(nums, index + 1, sum + nums[index], target);

        int negative = solve(nums, index + 1, sum - nums[index], target);

        return dp[index][sum + 1000] = positive + negative;
    }
}