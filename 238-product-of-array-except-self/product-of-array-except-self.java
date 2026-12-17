class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] suf= new int[nums.length];
        suf[nums.length-1]=1;
        for(int i=nums.length-2;i>=0;i--){
            suf[i]=suf[i+1]*nums[i+1];
        }
        int mul=1;
        for(int i=1;i<nums.length;i++){
            mul=mul*nums[i-1];
            suf[i]=suf[i]*mul;
        }
        return suf;
    }
}