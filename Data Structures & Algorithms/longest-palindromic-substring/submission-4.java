class Solution {
    public String longestPalindrome(String s) {
        int [][]dp = new int[s.length()][s.length()];

        int startIdx = -1, maxLen = Integer.MIN_VALUE;
        
        for(int i=0;i<s.length();i++){
            for(int j=0; j < s.length(); j++){

                if(isPalindrome(s, i, j, dp)){
                    
                    if((j - i + 1) > maxLen){
                        startIdx = i;
                        maxLen = j - i + 1;

                    }

                }
            }
        }

        return s.substring(startIdx, startIdx + maxLen);
    }

    public boolean isPalindrome(String s, int left, int right, int [][]dp){
        if(left >= right) return true;

        if(dp[left][right] != 0) return dp[left][right] == 1;

        if(s.charAt(left) != s.charAt(right)){
            dp[left][right] = -1;
            return false;

        }

        boolean inside = isPalindrome(s, left + 1, right - 1, dp);

        dp[left][right] = inside ? 1: -1;

        return inside;
    }
}
