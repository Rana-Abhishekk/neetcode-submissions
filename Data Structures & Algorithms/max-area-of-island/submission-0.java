class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        
        // initialise ad false if requried.probably its default is false, probably not required as we can mark the count zero 
        int n = grid.length;
        int m = grid[0].length;
        // if(n==1 && m ==0) return 0;
        // if(m==1 && n==0) return 0;
        int max = 0;
        for(int i =0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 1){
                    int count = sink(grid,i,j,visited);
                    max = Math.max(count,max);
                }
            }
        }
        return max;
    }

    public int sink(int[][] grid, int r, int c, boolean[][] visited){
        if(r<0|| c<0 || r>=grid.length ||  c>=grid[0].length || grid[r][c] != 1) return 0;
        grid[r][c] = 0; // as its obviously 1

        //move to the four directions and get hte count from them and then add ours
        return 1 + sink(grid, r+1, c, visited)
                + sink(grid, r, c+1, visited)
                + sink(grid, r-1, c, visited)
                +sink(grid, r, c-1, visited);
    }
}