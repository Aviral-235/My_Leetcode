class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q=new LinkedList<>();
        int count=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j});
                }
                if(grid[i][j]==1){
                    count++;
                }
            }
        }
        if(count==0){
            return 0;
        }
        boolean visited[][]=new boolean[grid.length][grid[0].length];
        int min=0;
        int dirc[][]={{1,0},{-1,0},{0,1},{0,-1}};
        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){
            int curr[]=q.poll();
            int r=curr[0];
            int c=curr[1];
            visited[r][c]=true;
            for(int dir[]:dirc){
                int nr=r+dir[0];
                int nc=c+dir[1];
                if(nr<grid.length&&nr>=0&&nc<grid[0].length&&nc>=0){
                    if(grid[nr][nc]==1){
                        count--;
                        grid[nr][nc]=2;
                        q.add(new int[]{nr,nc});
                    }
                }
            }
            }
            min++;
        } 
        if(count>0){
            return -1;
        }
        return min-1;
    }
}