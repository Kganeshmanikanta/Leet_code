class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int right=0;
        int left=0;
        int count=0;
        int maxCount=0;
        for(right=0;right<nums.length;right++){
            if(nums[right]==1){
                count++;
                if(count>maxCount){
                    maxCount=count;
                }
            }
            if(nums[right]==0){
                
                count=0;

            }
           
            
        }
        return maxCount;
        
    }
}