class Solution {
    // static int[][]dirs=new int[][]{{-1,0},{1,0},{0,-1},{0,1}};
    static int[][]dp;
    static int dfs(int x,int y,int[][]grid){
        int m=grid.length,n=grid[0].length;
        if(x<0 || y<0 ||x>=m || y>=n || grid[x][y]==1)return 0;
        if(dp[x][y]!=-1)return dp[x][y];
        if(x==m-1 && y==n-1)return 1;
        return dp[x][y]=dfs(x+1,y,grid)+dfs(x,y+1,grid);
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m=obstacleGrid.length,n=obstacleGrid[0].length;
        dp=new int[m][n];
        for(int i=0;i<m;i++)Arrays.fill(dp[i],-1);
        return dfs(0,0,obstacleGrid);
    }
}