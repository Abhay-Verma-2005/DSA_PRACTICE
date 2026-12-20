class Solution {
    int ans=Integer.MAX_VALUE;
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount+1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        solve(coins,amount,0,dp);
        if(ans==Integer.MAX_VALUE) return -1;
        return ans;
    }
    public void solve(int[] arr, int amt, int steps, int[]dp){
        if(amt==0){
            ans=Math.min(ans,steps);
            return;
        }
        if(amt<0) return;
        if(dp[amt]<=steps) return;
        dp[amt]=steps;
        for(int i=0;i<arr.length;i++){
            solve(arr, amt-arr[i], steps+1,dp);
        }
    }
}