class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sum = 0;
        for(int e : nums) sum += e;

        if(Math.abs(target) > sum || (sum + target) % 2 != 0) return 0;

        int s = (sum + target) / 2;
        Integer[][] dp = new Integer[nums.length][s + 1];

        return solve(0, s, nums, dp);
    }

    public int solve(int i, int sum, int[] nums, Integer[][] dp) {
        if(i == nums.length) return sum == 0 ? 1 : 0;

        if(dp[i][sum] != null) return dp[i][sum];

        int take = 0;
        if(nums[i] <= sum)
            take = solve(i + 1, sum - nums[i], nums, dp);

        int skip = solve(i + 1, sum, nums, dp);

        return dp[i][sum] = take + skip;
    }
}