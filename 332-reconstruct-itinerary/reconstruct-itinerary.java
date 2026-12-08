class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String,PriorityQueue<String>> mpp=new HashMap<>();
        Map<String,Integer> in=new HashMap<>();
        Map<String,Integer> out=new HashMap<>();

        for(int i=0;i<tickets.size();i++){
            mpp.computeIfAbsent(tickets.get(i).get(0),k->new PriorityQueue<>()).add(tickets.get(i).get(1));

            in.put(tickets.get(i).get(1),in.getOrDefault(tickets.get(i).get(1),0)+1);
            out.put(tickets.get(i).get(0),in.getOrDefault(tickets.get(i).get(0),0)+1);
        }
        List<String> path=new ArrayList<>();
        Stack<String> st=new Stack<>();
        st.push("JFK");
        while(!st.isEmpty()){
            String s=st.peek();
            PriorityQueue<String> pq=mpp.get(s);
            if(pq!=null&&!pq.isEmpty()){
                st.push(pq.poll());
            }
            else{
                path.add(st.pop());
            }
        }
        Collections.reverse(path);
        return path;
    }
}