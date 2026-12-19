class Solution {
    public int rob(int[] nums) {
        if(nums.length==0) return 0;
        if(nums.length==1) return nums[0];
        int a=hob(nums,0,nums.length-2);
        int b=hob(nums,1,nums.length-1);
        return Math.max(a,b);
    }
    public int hob(int[] arr , int s , int e){
        int n= e-s+1;
        if(n==0) return 0;
        int [] dp = new int[n+1];
        dp[0]=0;
        dp[1]=arr[s];
        for(int i=1;i<n;i++){
            dp[i+1]=Math.max(dp[i-1]+arr[s+i],dp[i]);
        }
        System.out.println();
        return dp[n];
    }
}