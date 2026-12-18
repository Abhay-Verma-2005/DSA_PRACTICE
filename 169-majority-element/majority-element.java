class Solution {
    public int majorityElement(int[] nums) {
        int val=nums[0];
        int curr=0;
        for(int e:nums){
            if(e==val) curr++;
            else curr--;
            if(curr<0){
                curr=0;
                val=e;
            }
        }
        return val;
    }
}