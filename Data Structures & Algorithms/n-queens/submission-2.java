class Solution {

    Set<Integer> cols = new HashSet<>();
    Set<Integer> posDiag = new HashSet<>();
    Set<Integer> negDiag = new HashSet<>();

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();

        char [][]board = new char[n][n];

        for(char []row: board) Arrays.fill(row, '.');

        backtrack(board, 0, ans);
        
        return ans;
    }

    public void backtrack(char [][]board, int row, List<List<String>> ans){
        if(row == board.length){
            List<String> temp = new ArrayList<>();

            for(char []r: board){
                temp.add(new String(r));

            }

            ans.add(temp);
            return;
        }

        for(int col=0; col < board[0].length; col++){
            if(cols.contains(col) || posDiag.contains(row + col) ||
            negDiag.contains(row - col)) continue;

            board[row][col] = 'Q'; // choose

            cols.add(col);
            posDiag.add(row + col);
            negDiag.add(row - col);

            backtrack(board, row + 1, ans); // explore

            board[row][col] = '.'; // backtrack

            cols.remove(col);
            posDiag.remove(row + col);
            negDiag.remove(row - col);
        }
    }

}

