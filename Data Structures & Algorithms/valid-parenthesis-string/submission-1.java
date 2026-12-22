class Solution {
    public boolean checkValidString(String s) {
        int [][]dp = new int[s.length()][s.length() + 1];
        for(int []row: dp) Arrays.fill(row, -1);
        
        return isValid(s, 0, 0, dp);
    }

    public boolean isValid(String s, int idx, int balance, int [][]dp){
        if(balance < 0) return false;

        if(idx == s.length()){
            
            return balance == 0;
        }

        if(dp[idx][balance] != -1) return dp[idx][balance] == 1;

        if(s.charAt(idx) == '('){

            return isValid(s, idx + 1, balance + 1 , dp);

        }else if(s.charAt(idx) == ')'){

            return isValid(s, idx + 1, balance - 1, dp);
        }

        boolean possible = isValid(s, idx + 1, balance + 1, dp) || isValid(s, idx + 1, balance, dp) || 
        isValid(s, idx + 1, balance - 1, dp);

        dp[idx][balance] = possible ? 1 : 0;

        return possible;
    }
}
