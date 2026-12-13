class Solution {
    public int orangesRotting(int[][] grid) {
        /*
            thought of multisource BFS approach using queue where spread is happen in parallel, so
           I'll first scan through grid, and insert all rotten fruit into queue. And, then I'll take
           out each one of rotten fruit and began exploring from this cell in every 4 directions and
           if I find any fresh fruits  I'll mark it as rotten and insert it into queue and increment
           the timer. Will run this logic, until queue is empty. At the end, will scan each row in
           grid and if any row is having fresh fruits then will return -1 as it's impossible to make
           remaining fresh fruits rotten.

            T.C = O(m * n)
            S.C = O(m * n)
        */

        Queue<int[]> q = new LinkedList<>();

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 2)
                    q.offer(new int[] {i, j});
            }
        }

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        int minTime = 0;

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                int[] rottenFruit = q.poll();

                int row = rottenFruit[0];
                int col = rottenFruit[1];

                for (int[] dir : directions) {
                    int newRow = row + dir[0];
                    int newCol = col + dir[1];

                    if (newRow < 0 || newCol < 0 || newRow >= grid.length
                        || newCol >= grid[0].length || grid[newRow][newCol] != 1) {
                        continue;
                    }

                    grid[newRow][newCol] = 2;

                    q.offer(new int[] {newRow, newCol});
                }
            }

            if(!q.isEmpty()) minTime++;
        }

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1)
                    return -1;
            }
        }

        return minTime;
    }
}
