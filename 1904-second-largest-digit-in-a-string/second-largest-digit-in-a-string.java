class Solution {
    public int secondHighest(String s) {
        List<Integer> l=new ArrayList<>();
        Set<Integer> set=new HashSet<>();

        for(char ch:s.toCharArray()){
            if(ch-'a'<0&&!set.contains(ch-'0')){
                l.add(ch-'0');
                set.add(ch-'0');
            }
        }
        if(l.size()<2){
            return -1;
        }
        Collections.sort(l);
        return l.get(l.size()-2);
    }
}