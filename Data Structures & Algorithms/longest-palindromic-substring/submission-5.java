class Solution {
    int startIdx = 0;
    int maxLen = 1;

    public String longestPalindrome(String s) {
        
        for(int i=0; i < s.length(); i++){

            //odd length palindrome
            expand(s, i, i);

            //even length palindrome
            expand(s, i, i+1);


        }

        return s.substring(startIdx, startIdx + maxLen);
    }

    public void expand(String s, int left, int right){

        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
            int currLen = right - left + 1;

            if(currLen > maxLen){
                startIdx = left;
                maxLen = currLen;

            }

            left--;
            right++;
        }
    }
}
