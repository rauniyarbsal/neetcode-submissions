class Solution {
    public void solve(char[][] board) {
        // thought of multisource DFS approach, where push all those 0 cell which are at the edge of the board. 

        for(int row=0; row < board.length; row++){
            
            if(board[row][0] == 'O') dfs(board, row, 0);

            if(board[row][board[0].length-1] == 'O'){
               dfs(board, row, board[0].length-1);

            }

        }

        for(int col=0; col < board[0].length; col++){
            if(board[0][col] == 'O') dfs(board, 0, col);

            if(board[board.length-1][col] == 'O'){
                dfs(board, board.length-1, col);

            }

        }

        for(int row=0;row < board.length; row++){
            for(int col =0; col < board[0].length; col++){

                if(board[row][col] == 'O') board[row][col] = 'X';

                if(board[row][col] == '#') board[row][col] = 'O';
            }
        }


    }

    public void dfs(char [][]board, int row, int col){
        if(row < 0 || col < 0 || row >= board.length || col >= board[0].length){
            return;
        }

        //temp assign to # so that we know these all cells are connected to 0 cell at edge
        if(board[row][col] == 'O') board[row][col] = '#';
        else return;

        //explore all 4 directions 
        // {-1, 0}, {1, 0}, {0, -1}, {0,1}
        dfs(board, row - 1, col + 0);
        dfs(board, row + 1, col + 0);
        dfs(board, row + 0, col - 1);
        dfs(board, row + 0, col + 1);
    }
}


