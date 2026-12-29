class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int indegree[]=new int[n];
        int memo[]=new int[1<<n];
        Arrays.fill(memo,-1);

        List<List<Integer>> graph=new ArrayList<>();
        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }
        for(int edge[]:edges){
            graph.get(edge[0]).add(edge[1]);
            indegree[edge[1]]++;
        }

        int ans=solve(0,indegree,score,graph,n,memo);
        return ans;
    }

    int solve(int mask,int indegree[],int score[],List<List<Integer>> graph,int n,int memo[]){
        if (mask == (1 << n) - 1) {
            return 0;
        }

        int maxProfit=Integer.MIN_VALUE;
        int pos=Integer.bitCount(mask)+1;

        if(memo[mask]!=-1){
            return memo[mask];
        }
        for(int i=0;i<n;i++){
            if((mask&(1<<i))!=0){
                continue;
            }
            if(indegree[i]!=0){
                continue;
            }
            for(int u:graph.get(i)){
                indegree[u]--;
            }
            maxProfit=Math.max(maxProfit,(pos*score[i])+solve(mask|(1<<i),indegree,score,graph,n,memo));
            //backtracking
            for(int u:graph.get(i)){
                indegree[u]++;
            }
        }
        return memo[mask]=maxProfit;
    }

}