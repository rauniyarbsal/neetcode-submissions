class Solution {
    private int startIdx = 0;
    private int maxLen = Integer.MIN_VALUE;

    public String longestPalindrome(String s) {
        int [][]dp = new int[s.length()][s.length()];

        for(int i=0; i < s.length(); i++){
            for(int j=0; j < s.length(); j++){

                if(isPalindrome(s, i , j, dp)){

                    if((j - i  + 1) > maxLen){
                        startIdx = i;
                        maxLen = j - i + 1;

                    }
                }
            }
        }

        return s.substring(startIdx, startIdx + maxLen);
    }

    public boolean isPalindrome(String s, int l, int r, int [][]dp){
        if(l >= r) return true;

        if(dp[l][r] != 0) return dp[l][r] == 1;

        if(s.charAt(l) != s.charAt(r)){
            dp[l][r] = -1;
            return false;

        }

        boolean found = isPalindrome(s, l + 1, r - 1, dp);

        if(found) dp[l][r] = 1;
        else dp[l][r] = -1;

        return dp[l][r] == 1;
    }
}
