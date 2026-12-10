class Solution {
    public void solve(char[][] board) {
        // thought of multisource BFS approach, where push all those 0 cell which are at the edge of the board. 

        Queue<int[]> q = new LinkedList<>();

        for(int row=0; row < board.length; row++){
            
            if(board[row][0] == 'O') q.offer(new int[]{row, 0});

            if(board[row][board[0].length-1] == 'O'){
                q.offer(new int[]{row, board[0].length-1});

            }

        }

        for(int col=0; col < board[0].length; col++){
            if(board[0][col] == 'O') q.offer(new int[]{0, col});

            if(board[board.length-1][col] == 'O'){
                q.offer(new int[]{board.length-1, col});

            }

        }

        while(!q.isEmpty()){

            int []getEdgeCell = q.poll();

            dfs(board, getEdgeCell[0], getEdgeCell[1]);
        }

        for(int row=0;row < board.length; row++){
            for(int col =0; col < board[0].length; col++){
                if(board[row][col] == 'X' || board[row][col] == '#') continue;

                if(board[row][col] == 'O') board[row][col] = 'X';
            }
        }

        for(int row=0;row < board.length; row++){
            for(int col =0; col < board[0].length; col++){
                if(board[row][col] == '#'){
                    board[row][col] = 'O';

                }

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
