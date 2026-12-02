class Solution {
    public boolean equationsPossible(String[] equations) {
        int n=26;
        
        DSU dsu=new DSU(n);
        for(int i=0;i<equations.length;i++){
            if(equations[i].charAt(1)=='='&&equations[i].charAt(2)=='='){
                dsu.union(equations[i].charAt(0)-'a',equations[i].charAt(3)-'a');
            }
        }
        for(int i=0;i<equations.length;i++){
            if(equations[i].charAt(1)=='!'&&equations[i].charAt(2)=='='){
                int check1=dsu.find(equations[i].charAt(0)-'a');
                int check2=dsu.find(equations[i].charAt(3)-'a');
                if(check1==check2){
                    return false;
                }
            }
        }
        return true;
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

    void union(int x,int y){
        int a=find(x);
        int b=find(y);
        if(a==b){
            return;
        }
        if(size[a]>size[b]){
            parent[b]=a;
            size[a]+=size[b];
            return;
        }
        parent[a]=b;
        size[b]+=size[a];
    }
}