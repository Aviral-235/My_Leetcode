class Solution {
    public int minimumHammingDistance(int[] source, int[] target, int[][] allowedSwaps) {
        DSU dsu=new DSU(1_00_001);
        for(int edge[]:allowedSwaps){
            dsu.union(edge[0],edge[1]);
        }
        Map<Integer,Map<Integer,Integer>> mpp=new HashMap<>();
        for(int i=0;i<source.length;i++){
            int root=dsu.find(i);
            mpp.computeIfAbsent(root,k->new HashMap<>()).merge(source[i],1,Integer::sum);
        }
        int count=0;
        for(int i=0;i<target.length;i++){
            Map<Integer,Integer> freq=mpp.get(dsu.find(i));
            int c=freq.getOrDefault(target[i],0);
            if(c>0){
                freq.put(target[i],c-1);
            }
            else{
                count++;
            }
        }
        return count;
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