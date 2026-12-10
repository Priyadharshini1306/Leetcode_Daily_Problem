class Solution {
    public int findCircleNum(int[][] a) {
        int[] visited = new int[a.length];
        int num = 0;
        for(int i =0 ;i<a.length;i++) {
            if(visited[i]==0) {
                helper(a,visited,i);
                num++;
            }
        }
        return num;

    }
    void helper(int[][] a,int[] visited,int i) {
        for(int j = 0;j<a.length;j++) {
            if(a[i][j]==1 && visited[j]==0) {
                visited[j] = 1;
                helper(a,visited,j);
            }
        }
    } 
}