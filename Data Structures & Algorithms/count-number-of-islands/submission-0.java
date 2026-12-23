class Solution {
    private static final int[][] DIRS = {{1,0},{-1,0},{0,1},{0,-1}};

    public int numIslands(char[][] grid) {
        // it can be a dfs with a loop as soon as you find a grid with 1 , apply sink bfs on 4 sides wherever you go sink the island by making it 0 return from places with zeo and bounded 
        int count =0;
        for(int i=0;i<grid.length;i++){
            for(int j=0; j<grid[0].length;j++){
                if(grid[i][j] == '1') {count++;
                sink(grid,i,j);}
            }
        }
        return count;
    }

    public void sink(char[][] g, int sr,int sc){
        ArrayDeque<int[]> q = new ArrayDeque<>();
        g[sr][sc] = '0';
        q.offer(new int[]{sr, sc});
        while(!q.isEmpty()){
            int[] curr = q.poll();
            for(int[] d : DIRS){
                int r = curr[0] + d[0], c = curr[1] + d[1];
                if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != '1') continue;
                g[r][c] = '0';
                q.offer(new int[]{r,c});
            }
        }

    }
}