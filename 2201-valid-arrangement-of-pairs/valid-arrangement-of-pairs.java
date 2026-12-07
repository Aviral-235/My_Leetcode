class Solution {
    public int[][] validArrangement(int[][] pairs) {
         Map<Integer,ArrayDeque<Integer>> adj=new HashMap<>();
         Map<Integer,Integer> in=new HashMap<>();
         Map<Integer,Integer> out=new HashMap<>();
        for(int p[]:pairs){
            adj.computeIfAbsent(p[0],k->new ArrayDeque<Integer>()).add(p[1]);
            in.put(p[1],in.getOrDefault(p[1],0)+1);
            out.put(p[0],out.getOrDefault(p[0],0)+1);
        }
        int start=pairs[0][0];
        for(int u:out.keySet()){
            if(in.getOrDefault(u,0)-out.get(u)==-1){
                start=u;
                break;
            }
        }

        Stack<Integer> st=new Stack<>();
        List<Integer> path=new ArrayList<>();
        st.push(start);
        while(st.isEmpty()==false){
            int u=st.peek();
            ArrayDeque<Integer> p=adj.get(u);
            if(p!=null&&p.isEmpty()==false){
                st.push(p.poll());
            }
            else{
                path.add(st.pop());
            }
        }
        Collections.reverse(path);

        int ans[][]=new int[pairs.length][2];
        for(int i=0;i<path.size()-1;i++){
            ans[i][0]=path.get(i);
            ans[i][1]=path.get(i+1);
        }
        return ans;
    }
}