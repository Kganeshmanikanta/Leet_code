class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int minLen=Integer.MAX_VALUE;
        
        int right=0;
        int left=0;
        int windowSum=0;
        for(right=0;right<nums.length;right++){
            windowSum+=nums[right];
            while(windowSum>=target){
                int len=right-left+1;
                if(len<minLen){
                    minLen=len;
                }
                windowSum-=nums[left];
                left++;
            }
        }

        if(minLen==Integer.MAX_VALUE){
            return 0;
        }
        return minLen;
        
    }
}