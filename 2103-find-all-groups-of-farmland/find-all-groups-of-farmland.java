class Solution {
    public int[][] findFarmland(int[][] land) {
        int res[][]=new int[2][4];
        List<List<Integer>> list=new ArrayList<>();
        int idx=0;
        for(int i=0;i<land.length;i++){
            for(int j=0;j<land[0].length;j++){
                if(land[i][j]==1){
                    list.add(new ArrayList<>());
                    land[i][j]=0;
                    bfs(land,list,idx,i,j);
                    idx++;
                }
            }
        }
        int arr[][]=new int[list.size()][4];

        for(int i=0;i<list.size();i++){
            for(int j=0;j<4;j++){
                arr[i][j]=list.get(i).get(j);
            }
        }
        return arr;
    }

    void bfs(int grid[][],List<List<Integer>> list,int idx,int i,int j){

        list.get(idx).add(i);
        list.get(idx).add(j);
        int rf=i;
        int cf=j;
        int dirc[][]={{-1,0},{1,0},{0,1},{0,-1}};

        Queue<int[]> q=new LinkedList<>();
        q.add(new int[]{i,j});

        while(q.isEmpty()==false){
            int curr[]=q.poll();
            int r=curr[0];
            int c=curr[1];
            
        for(int dir[]:dirc){
            int nr=r+dir[0];
            int nc=c+dir[1];
            if(nr>=0&&nr<grid.length&&nc>=0&&nc<grid[0].length&&grid[nr][nc]==1){
                rf=Math.max(rf,nr);
                cf=Math.max(cf,nc);
                grid[nr][nc]=0;
                q.add(new int[]{nr,nc});

            }
        }
    }
        list.get(idx).add(rf);
        list.get(idx).add(cf);
    }
}