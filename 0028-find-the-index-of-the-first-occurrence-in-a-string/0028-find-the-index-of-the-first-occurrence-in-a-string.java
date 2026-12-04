class Solution {
    public int strStr(String haystack, String needle) {
      
        int k=needle.length();
        if(k>haystack.length()){
            return -1;
        }
        int right=0;
        int left=0;
        String window="";
        for(right=0;right<haystack.length();right++){
            window+=haystack.charAt(right);
            if(right-left+1==k){
                if(window.equals(needle)){
                    return left;
                }
                window=window.substring(1);
                left++;
            }
        }
        return -1;
        
    }
}