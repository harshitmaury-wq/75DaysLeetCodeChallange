class Solution {
    int[] dx = {1, -1, 0 , 0} ;
    int[] dy = {0, 0, 1, -1} ;
    public int[][] findFarmland(int[][] land) {

        List<int[]> list = new ArrayList<>() ;

        
        int[][] vis = new int[land.length][land[0].length] ;

        for(int i = 0; i<land.length; i++) {
            for(int j = 0; j<land[0].length; j++) {
                if(vis[i][j] == 0 && land[i][j] == 1) {
                    int ni = i;
                    while(ni < land.length && land[ni][j]==1) ni++;
                    int[] arr = bfs(land,vis,i,j, ni-1 , j) ;
                   
                    list.add(new int[]{i,j,arr[0],arr[1]}) ;
                }
            }
        }

        int[][] ans = new int[list.size()][];
        for(int i = 0; i<ans.length; i++) ans[i] = list.get(i) ;

        return ans ;
        
    }

    int[] bfs (int[][] land, int[][]vis, int x, int y, int rx, int ry) {
        Queue<int[]> q = new LinkedList<>() ;

        vis[x][y] = 1 ;
        int r = x, c = y ;

        

        q.add(new int[]{x,y}) ;

        while(!q.isEmpty()) {
            int[] t = q.remove() ;
        

            for(int i = 0; i<4; i++) {
                int nx = t[0] + dx[i] ;
                int ny = t[1] + dy[i] ;
                if(nx < land.length && ny < land[0].length && nx>=0 && ny >=0 && vis[nx][ny] == 0 && land[nx][ny]==1 && nx<=rx && ny >= ry) {
                    vis[nx][ny] = 1 ;
                    if(nx >= r && ny >= c) {r = nx; c = ny ;}
                    q.add(new int[]{nx, ny}) ;
                }
            }
        }
        return new int[]{r,c} ;
    }
}