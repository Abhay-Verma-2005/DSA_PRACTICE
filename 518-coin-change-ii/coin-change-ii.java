class Solution {
    public int change(int amount, int[] coins) {
        int[][] dp = new int[coins.length][amount+1];
        for(int[] ele: dp) Arrays.fill(ele,-1);
        return solve(coins,amount,0,dp);
    }
    public int solve(int[] coins, int amt,int i,int[][] dp){
        if(amt==0) return 1;
        if(amt<0 || i>=coins.length) return 0;
        if(dp[i][amt]!=-1) return dp[i][amt];
        int take=solve(coins,amt-coins[i],i,dp);
        int nottake=solve(coins,amt,i+1,dp);
        return dp[i][amt]=take+nottake;
    }
}