class Solution {
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        int tin[]=new int[n];
        int low[]=new int[n];
        boolean visited[]=new boolean[n];
        List<List<Integer>> graph=new ArrayList<>();
        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }
        for(int i=0;i<connections.size();i++){
            int a=connections.get(i).get(0);
            int b=connections.get(i).get(1);
            
            graph.get(a).add(b);
            graph.get(b).add(a);
        }
        List<List<Integer>> ans=new ArrayList<>();
        dfs(0,-1,tin,low,graph,visited,ans);

        return ans;
    }
    int timer=1;
    int idx=0;

    void dfs(int node,int parent,int tin[],int low[],List<List<Integer>> graph,boolean visited[],List<List<Integer>> ans){
        visited[node]=true;
        tin[node]=timer;
        low[node]=timer++;

        for(int v:graph.get(node)){
            if(v==parent){
                continue;
            }
            if(!visited[v]){
                dfs(v,node,tin,low,graph,visited,ans);

                low[node]=Math.min(low[node],low[v]);
                if(low[v]>tin[node]){
                    ans.add(new ArrayList<>());
                    ans.get(idx).add(node);
                    ans.get(idx).add(v);
                    idx++;
                }
            }
            else{
                low[node]=Math.min(low[node],tin[v]);
            }
        }
    }
}