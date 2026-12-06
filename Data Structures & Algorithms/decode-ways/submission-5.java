class Solution {
    public int numDecodings(String s) {
        int []dp = new int[s.length()];
        Arrays.fill(dp, -1);
        
        return decodeWays(s, 0, dp);
    }

    public int decodeWays(String s, int idx, int []dp){
        if(idx >= s.length()){
            return 1;

        }

        if(dp[idx] != -1) return dp[idx];

        if(s.charAt(idx) == '0'){
            dp[idx] = 0;
            return dp[idx];

        }

        // 2 cases
        int consumeOneDigit = decodeWays(s, idx + 1, dp);

        int consumeTwoDigit = 0;

        if(idx + 1 < s.length()){
            int num = (s.charAt(idx) - '0') * 10 + s.charAt(idx + 1) - '0';

            if(num >= 10 && num <= 26){
                consumeTwoDigit = decodeWays(s, idx + 2, dp);

            }

        }

        dp[idx] = consumeOneDigit + consumeTwoDigit;
        return dp[idx];
    }
}
