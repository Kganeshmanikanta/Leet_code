class Solution {
    public int maxVowels(String s, int k) {
        if(k>s.length()){
            return 0;
        }
        int vowelCount=0;
      
        int right=0;
        int left=0;
        int maxVowelCount=Integer.MIN_VALUE;

        for(right=0;right<s.length();right++){
            if(isVowel(s.charAt(right))){
                vowelCount++;
            }            
            if(right-left+1==k){
                if(vowelCount>maxVowelCount){
                  
                  maxVowelCount=vowelCount;
                }
                if(isVowel(s.charAt(left))){
                    vowelCount--;

                }
                left++;
            }
          

        }
        return maxVowelCount;
        
    }
    public boolean isVowel(char a){
        if(a=='a'||a=='e'||a=='i'||a=='o'||a=='u'||a=='A'||a=='E'||a=='I'||a=='O'||a=='U'){
            return true;
        }
        return false;
    }
}