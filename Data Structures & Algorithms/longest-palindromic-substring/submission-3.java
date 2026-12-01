class Solution {
    public String longestPalindrome(String s) {

        int startIdx = -1, maxLen = Integer.MIN_VALUE;
        
        for(int i=0;i<s.length();i++){
            for(int j=0; j < s.length(); j++){

                if(isPalindrome(s, i, j)){
                    
                    if((j - i + 1) > maxLen){
                        startIdx = i;
                        maxLen = j - i + 1;

                    }

                }
            }
        }

        return s.substring(startIdx, startIdx + maxLen);
    }

    public boolean isPalindrome(String s, int i, int j){

        while(i <= j){
            if(s.charAt(i) != s.charAt(j)) return false;

            i++;
            j--;

        }


        return true;
    }
}
