class Solution {
    public long subArrayRanges(int[] nums) {
       long res=0;
       for(int i=0; i<nums.length; i++){
        int s=nums[i];
        int l=nums[i];
        for(int j=i+1; j<nums.length; j++){
            l=Math.max(l,nums[j]);
            s=Math.min(s,nums[j]);
            res+=(l-s);
        }
       }
        return res;
    }
}