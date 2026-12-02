class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        DSU dsu=new DSU(n);
        for(List<Integer> pair:pairs){
            dsu.union(pair.get(0),pair.get(1));
        }
        Map<Integer,PriorityQueue<Character>> mpp=new HashMap<>();
        for(int i=0;i<n;i++){
            int root=dsu.find(i);
            mpp.computeIfAbsent(root,k->new PriorityQueue<>()).add(s.charAt(i));
        }

        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            sb.append(mpp.get(dsu.find(i)).poll());
        }
        return sb.toString();
    }

}

class DSU{
    int parent[];
    int rank[];

    DSU(int n){
         parent=new int[n];
         rank=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
            rank[i]=1;
        }
    }

    public int find(int x){
        if(parent[x]!=x){
            parent[x]=find(parent[x]);
        }
        return parent[x];
    }

    public void union(int x,int y){
        int a=find(x);
        int b=find(y);
        if(a==b){
            return;
        }
        if(rank[a]>rank[b]){
            parent[b]=a;
            rank[a]+=rank[b];
            return;
        }
        parent[a]=b;
        rank[b]+=rank[a];
    }
}