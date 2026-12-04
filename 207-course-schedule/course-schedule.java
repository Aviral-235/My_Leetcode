class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            graph.add(new ArrayList<>());
        }
        for(int i=0;i<prerequisites.length;i++){
            
               graph.get(prerequisites[i][0]).add(prerequisites[i][1]);
            
        }
        boolean visited[]=new boolean[numCourses];
        boolean rec[]=new boolean[numCourses];
        for(int i=0;i<numCourses;i++){
            if(visited[i]==false){
                if(hascycle(graph,i,visited,rec)){
                    return false;
                }
            }
        }
        return true;
    }
    boolean hascycle(List<List<Integer>> graph,int u,boolean visited[],boolean rec[]){
        visited[u]=true;
        rec[u]=true;
        for(int v:graph.get(u)){
            if(!visited[v]){
                if(hascycle(graph,v,visited,rec)){
                    return true;
                }
            }
            else if(rec[v]){
                return true;
            }
            
        }
        rec[u]=false;
        return false;
    }
}