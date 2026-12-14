class Solution {
    public int countPyramids(int[][] grid) {
        int[][] rev = new int[grid.length][grid[0].length] ;

        for(int i = 0; i<grid.length; i++) {
            for(int j = 0; j<grid[0].length; j++) {
                rev[grid.length-1-i][j] = grid[i][j] ;
            }
        }

        return fun(grid) + fun(rev) ;
    }

    int fun(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int c = 0;

        for(int i = 1; i<n; i++) {
            for(int j = 1; j<m-1; j++) {
                if(grid[i][j] != 0 && grid[i-1][j] != 0) {
                    grid[i][j] = 1 + Math.min(grid[i-1][j-1], grid[i-1][j+1]) ;
                    c+=grid[i][j]-1 ;
                }
            }
        }
        return c ;
    }
}