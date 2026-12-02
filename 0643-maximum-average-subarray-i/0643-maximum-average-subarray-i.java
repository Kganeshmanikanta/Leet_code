class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double maxSum=Integer.MIN_VALUE;
        if(k<0||nums.length<0){
            return 0;
        }
        int right=0;
        int left=0;
        int windowSum=0;
        for(right=0;right<nums.length;right++){
            windowSum+=nums[right];
            if(right-left+1==k){
                if(windowSum>maxSum){
                    maxSum=windowSum;
                }
                windowSum-=nums[left];
                left++;
            }
        }
        return maxSum/k;
    }
}