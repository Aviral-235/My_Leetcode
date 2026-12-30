class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        Map<String,Integer> mpp=new LinkedHashMap<>();
        for(String x:arr){
            mpp.put(x,mpp.getOrDefault(x,0)+1);
        }

        List<String> list=new ArrayList<>();

        for (Map.Entry<String, Integer> entry : mpp.entrySet()) {
            String key = entry.getKey();
            int value = entry.getValue();

            if(value==1){
                list.add(key);
            }
        }
        if(list.size()<k){
            return "";
        }
        return list.get(k-1);
    }
}