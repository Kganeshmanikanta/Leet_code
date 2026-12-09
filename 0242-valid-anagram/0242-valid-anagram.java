class Solution {
    public boolean isAnagram(String s, String t) {
        int[] freq=new int[256];
        if(s.length()!=t.length()){
            return false;
        }
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            freq[c]++;
            char c1=t.charAt(i);
            freq[c1]--;
        }
        for(int i=0;i<freq.length;i++){
            if(freq[i]!=0){
                return false;
            }
        }
        return true; 
    }
}