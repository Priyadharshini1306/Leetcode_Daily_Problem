class Solution {
    public int orangesRotting(int[][] grid) {
        int r = grid.length;
        if(grid == null || r == 0) return -1;
        int c = grid[0].length;
        int[][] time = new int[r][c];
        for(int i = 0;i<r;i++) {
            Arrays.fill(time[i],Integer.MAX_VALUE);
        }

        for(int i = 0;i<r;i++) {
            for(int j = 0;j<c;j++) {
                if(grid[i][j]==2) {
                    dfs(grid,time,i,j,0);
                }
            }
        }
        int ans = 0;
        for(int i = 0;i<r;i++) {
            for(int j = 0;j<c;j++) {
                if(grid[i][j]==1) {
                    if(time[i][j]==Integer.MAX_VALUE) return -1;
                    ans = Math.max(time[i][j],ans);
                }
            }
        }
        return ans;
    }
    void dfs(int[][] grid,int[][] time,int i,int j,int currenttime) {
        if(i<0||j<0||i>=grid.length||j>=grid[0].length||currenttime>=time[i][j]||grid[i][j]==0) return;
        time[i][j] = currenttime;
        dfs(grid,time,i+1,j,currenttime+1);
        dfs(grid,time,i-1,j,currenttime+1);
        dfs(grid,time,i,j+1,currenttime+1);
        dfs(grid,time,i,j-1,currenttime+1);
    }
}