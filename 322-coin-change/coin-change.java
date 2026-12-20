class Solution {
    public int coinChange(int[] coins, int amt) {
        int[] dp = new int[amt+1];
        Arrays.fill(dp,amt+1);
        dp[0]=0;
        for(int i=1;i<=amt;i++){
            for(int ele: coins){
                if(i<ele) continue;
                dp[i]=Math.min(dp[i],dp[i-ele]+1);
            }
        }
        if(dp[amt]>amt) return -1;
        return dp[amt];
    }
}
