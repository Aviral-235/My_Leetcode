class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set=new HashSet<>();
        List<Integer> list=new ArrayList<>();

        for(int i=0;i<bulbs.size();i++){
            if(!set.contains(bulbs.get(i))){
                set.add(bulbs.get(i));
                continue;
            }
            set.remove(bulbs.get(i));
        }
        for(int bulb:set){
            list.add(bulb);
        }
        Collections.sort(list);
        return list;
    }
}