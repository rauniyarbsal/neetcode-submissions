class Solution {
    private int startIdx = 0;
    private int maxLen = Integer.MIN_VALUE;

    public String longestPalindrome(String s) {

        for(int i=0; i < s.length(); i++){
            //odd length palindrome
            isPalin(s, i, i);

            //even length palindrome
            isPalin(s, i, i + 1);


        }

        return s.substring(startIdx, startIdx + maxLen);
    }

    public void isPalin(String s, int left, int right){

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
