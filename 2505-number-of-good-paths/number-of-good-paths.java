class Solution {
    public int numberOfGoodPaths(int[] vals, int[][] edges) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        Set<Integer> set=new HashSet<>();
        Map<Integer,List<Integer>> mpp=new HashMap<>();
        DSU dsu=new DSU(vals.length);
        int sortedEdges[][]=new int[edges.length][3];
        int ans=vals.length;

        for(int i=0;i<edges.length;i++){
            int temp=Math.max(vals[edges[i][0]],vals[edges[i][1]]);
            sortedEdges[i][0]=edges[i][0];
            sortedEdges[i][1]=edges[i][1];
            sortedEdges[i][2]=temp;
        }
        Arrays.sort(sortedEdges, (rowA, rowB) -> Integer.compare(rowA[2], rowB[2]));

        for(int i=0;i<vals.length;i++){
            if(!set.contains(vals[i])){
                pq.add(vals[i]);
                set.add(vals[i]);
            }
            mpp.computeIfAbsent(vals[i],k->new ArrayList<>()).add(i);
        }
        int idx=0;
        while(!pq.isEmpty()){
            int val=pq.poll();
            while (idx < sortedEdges.length && sortedEdges[idx][2] <= val) {
                dsu.update(sortedEdges[idx][0], sortedEdges[idx][1]);
                idx++;
            }
            Map<Integer,Integer> freq=new HashMap<>();
            for(int node: mpp.get(val)){
            int root=dsu.find(node);
            freq.put(root,freq.getOrDefault(root,0)+1);
        }

            for(int count: freq.values()){
            ans+=count*(count-1)/2;
        }
        }
        

        
        return ans;
    }
}

class DSU{
    int parent[];
    int size[];
    DSU(int n){
        parent=new int[n];
        size=new int[n];

        for(int i=0;i<n;i++){
            parent[i]=i;
            size[i]=1;
        }
    }

    int find(int x){
        if(parent[x]!=x){
            parent[x]=find(parent[x]);
        }
        return parent[x];
    }

    void update(int a,int b){
        int pa=find(a);
        int pb=find(b);

        if(pa==pb){
            return;
        }
        if(size[pa]>size[pb]){
            parent[pb]=pa;
            size[pa]+=size[pb];
        }
        else{
            parent[pa]=pb;
            size[pb]+=size[pa];
        }
    }
}