class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();

        validParanthesis(n, ans, 0, 0, new StringBuilder());

        return ans;
    }

    public void validParanthesis(int n, List<String> ans, int openCount, 
    int closeCount, StringBuilder sb){
        if(openCount == n && closeCount == n){
            ans.add(sb.toString());
            return;

        }

        if(openCount < n){
            sb.append("(");

            validParanthesis(n, ans, openCount + 1, closeCount, sb);

            sb.deleteCharAt(sb.length() - 1);
        }

        if(closeCount < openCount){
            sb.append(")");

            validParanthesis(n, ans, openCount, closeCount + 1, sb);

            sb.deleteCharAt(sb.length() - 1);
        }


    }
}
