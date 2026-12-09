class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        List<String> list=new ArrayList<>();
        for(int i=0;i<s.length()-sub.length()+1;i++){
            StringBuilder sb=new StringBuilder();
            for(int j=i;j<i+sub.length();j++){
                sb.append(s.charAt(j));
            }
            list.add(sb.toString());
        }
        

            Map<Character,Set<Character>> mpp=new HashMap<>();
            for(int j=0;j<mappings.length;j++){
                mpp.computeIfAbsent(mappings[j][0],k->new HashSet<Character>()).add(mappings[j][1]);
            }

        for(int i=0;i<list.size();i++){
            boolean flag=true;
            String subString=list.get(i);
            for(int k=0;k<subString.length();k++){
                Set<Character> check=mpp.get(sub.charAt(k));
                if(subString.charAt(k)==sub.charAt(k)){
                    continue;
                }
                
                else if(check!=null&&check.contains(subString.charAt(k))){
                    continue;
                }
                else{
                    flag=false;
                    break;
                }
            }
            if(flag){
                return true;
            }
        }
        return false;
    }
}