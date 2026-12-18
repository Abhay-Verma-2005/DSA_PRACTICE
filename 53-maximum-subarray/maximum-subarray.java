class Solution {
    public int maxSubArray(int[] nums) {
        int max=Integer.MIN_VALUE;
        int sum=0;
        for(int ele:nums){
            if(sum<0){
                sum=0;
            }
            sum+=ele;
            max=Math.max(sum,max);
        }
        return max;
    }
}