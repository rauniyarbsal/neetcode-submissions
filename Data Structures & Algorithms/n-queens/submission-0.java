class Solution {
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
            if(!isSafe(board, row, col)) continue;

            board[row][col] = 'Q'; // choose

            backtrack(board, row + 1, ans); // explore

            board[row][col] = '.'; // backtrack
        }
    }

    public boolean isSafe(char [][]board, int row, int col){
        //1. check for same col
        for(int i=row-1; i >= 0; i--){
            if(board[i][col] == 'Q') return false;

        }

        //2. check for upper left diagonal
        for(int i=row-1, j=col-1; i >= 0 && j >= 0; i--, j--){
            if(board[i][j] == 'Q') return false;

        }

        //3. check for upper right diagonal
        for(int i=row-1, j = col + 1; i >= 0 && j < board[0].length; i--, j++){
            if(board[i][j] == 'Q') return false;

        }

        return true;
    }
}

