class Solution {
    private int[] dirs={-1,0,1,0,-1};
    public int orangesRotting(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int rott=0;
        int fresh=0;
        Queue<int[]>q=new ArrayDeque<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    rott++;
                    q.offer(new int[]{i,j});
                }else if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        int level=-1;
        if(fresh==0)return 0;
        while(!q.isEmpty()){
            int size=q.size();
            for(int k=0;k<size;k++){
            
            int[]curr=q.poll();
            for(int i=0;i<4;i++){
                int nr=curr[0]+dirs[i];
                int nc=curr[1]+dirs[i+1];
                if(nr>=0 && nc>=0 && nr<m && nc<n && grid[nr][nc]==1){
                    grid[nr][nc]=2;
                    fresh--;
                    q.offer(new int[]{nr,nc});
                }
            }
            }
            level++;
        }
        if(fresh==0)return level;
        return -1;
    }
}