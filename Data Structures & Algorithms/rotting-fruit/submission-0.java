class Solution {
    public int orangesRotting(int[][] grid) {
        // we have roteen oranges with us , we will use a bfs with minutes , put every rotten in hte queue and count fresh at one traversal
        if(grid == null  || grid.length ==0) return 0; 
        int n = grid.length;
        int m  = grid[0].length;
        int fresh = 0;
        Deque<int[]> q = new ArrayDeque<>(); // containing r,c od rotten orange
            for(int i = 0;i<n;i++){
            for(int j=0;j<m;j++){
                // rotten in queue and count fresh
                if(grid[i][j] == 2) q.offer(new int[]{i,j});
                if(grid[i][j] ==1) fresh++;
            }
        }

        if(fresh == 0) return 0;

        // BFS on the oranges with minutes 1
        int minutes = 0;
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

        while(!q.isEmpty() && fresh>0){
            minutes++; // every bfs infesion happens at once 
            int size = q.size(); // as bfs should be with the size of initial queue , we add to queue while int he loop 
            for(int k =0;k<size;k++){
                int[] cell = q.poll();
                // move to 4 direction from there 
                for(int[] d : dirs){
                    int nr = cell[0] + d[0], nc = cell[1] + d[1];
                    // don't run loop in negative cases 
                    if(nr<0 || nc<0 || nr>=n || nc >= m || grid[nr][nc] != 1) continue;
                    // meaning its fresh and roit it 
                    grid[nr][nc] = 2;
                    fresh--;
                    q.offer(new int[]{nr,nc});
                }
            }
        }

        return fresh == 0 ? minutes : -1;
    }
}