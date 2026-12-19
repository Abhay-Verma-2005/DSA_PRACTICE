class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==0) return 0;
        if(n==1) return nums[0];
        if(n==2) return Math.max(nums[0], nums[1]);
        int [] dp= new int[n+1];
        dp[0]=0;
        dp[1]=nums[0];
        dp[2]=nums[1];
        for(int i=3;i<=n;i++){
            dp[i]=Math.max(dp[i-2],dp[i-3])+nums[i-1];
        }
        for(int e: dp){
            System.out.print(e+" ");
        }
        return Math.max(dp[n-1],dp[n]);
    }
}