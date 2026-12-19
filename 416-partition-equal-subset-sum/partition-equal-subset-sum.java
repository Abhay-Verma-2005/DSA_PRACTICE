class Solution {
    public boolean canPartition(int[] nums) {
        int tar=0;
        for(int ele: nums){
            tar+=ele;
        }
        if(tar%2==1) return false;
        tar=tar/2;
        int n=nums.length;
        Boolean[][] dp= new Boolean[n][tar+1];
        return solve(nums,0,tar,dp);
    }
    public boolean solve(int[] nums, int i, int tar,Boolean[][] dp){
        if(i>=nums.length || tar<0) return false;
        if(tar==0) return true;
        if(dp[i][tar]!=null) return dp[i][tar];
        boolean a=solve(nums,i+1,tar-nums[i],dp);
        boolean b=solve(nums,i+1,tar,dp);
        return dp[i][tar]= a || b;


    }
}