class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        if(k<0||arr.length<0){
            return 0;
        }
        int windowCount=0;
        int windowSum=0;
        int right=0;
        int left=0;
        for(right=0;right<arr.length;right++){
            windowSum+=arr[right];
            if(right-left+1==k){
                
                int avg=windowSum/k;
               
                if(avg>=threshold){
                    windowCount++;
                }
                windowSum-=arr[left];
                left++;
            }
        }
        return windowCount;

        
    }
}