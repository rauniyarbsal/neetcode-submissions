class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length, cols = heights[0].length;

        //1. maintain pacific and atlantic 2d array
        boolean [][]pacific = new boolean[rows][cols];
        boolean [][]atlantic = new boolean[rows][cols];

        //2. Left -> P, Right -> A
        for(int row=0; row < rows; row++){
            dfs(heights, row, 0, pacific);
            dfs(heights, row, cols-1, atlantic);

        }

        // top -> P, bottom -> A
        for(int col=0; col < cols; col++){
            dfs(heights, 0, col, pacific);
            dfs(heights, rows-1, col, atlantic);

        }

        // now check both array whether both reaches each other or not
        List<List<Integer>> ans = new ArrayList<>();

        for(int i=0; i < rows; i++){
            for(int j=0; j < cols; j++){

                if(pacific[i][j] && atlantic[i][j]) ans.add(Arrays.asList(i, j));
            }
        }

        return ans;
    }

    public void dfs(int [][]heights, int row, int col, boolean [][]visited){
        visited[row][col] = true;

        int [][]directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        for(int []dir: directions){
            int newRow = row + dir[0];
            int newCol = col + dir[1];

            if(newRow < 0 || newCol < 0 || newRow >= heights.length || newCol >= heights[0].length){
                continue;

            }

            if(visited[newRow][newCol]) continue;

            if(heights[newRow][newCol] >= heights[row][col]){
                dfs(heights, newRow, newCol, visited);

            }
        }
    }
}
