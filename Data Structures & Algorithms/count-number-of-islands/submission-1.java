class Solution {
    public int numIslands(char[][] grid) {
        int maxNumIsland = 0;

        for(int i=0; i < grid.length; i++){
            for(int j=0; j < grid[0].length; j++){

                if(grid[i][j] == '1'){

                    exploreIsland(grid, i, j);
                    maxNumIsland++;
                }
            }
        }
        
        return maxNumIsland;
    }

    public void exploreIsland(char [][]grid, int i, int j){
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || 
        grid[i][j] == '0'){
            return;

        }

        grid[i][j] = '0'; 

        //explore all 4 directions
        exploreIsland(grid, i - 1, j);
        exploreIsland(grid, i + 1, j);
        exploreIsland(grid, i, j - 1);
        exploreIsland(grid, i, j + 1);
    }
}
