class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            graph.add(new ArrayList<>());
        }
        for(int i=0;i<prerequisites.length;i++){
            graph.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }
        Queue<Integer> q=new LinkedList<>();
        int indegree[]=new int[numCourses];
        for(int i=0;i<numCourses;i++){
            for(int u:graph.get(i)){
                indegree[u]++;
            }
        }
        int count=0;
        int ans[]=new int[numCourses];
        for(int i=0;i<numCourses;i++){
            if(indegree[i]==0){
                q.add(i);
                count++;
            }
        }
        int idx=0;
        
        while(!q.isEmpty()){
            int u=q.poll();
            ans[idx]=u;
            idx++;
            for(int v:graph.get(u)){
                indegree[v]--;
                if(indegree[v]==0){
                    q.add(v);
                    count++;
                }
            }
        }
        if(count!=numCourses){
            return new int[0];
        }
        return ans;
    }
}