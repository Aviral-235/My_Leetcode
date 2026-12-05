class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        int idx=0;
        for(int i=0;i<s.length();i++){
            char curr=s.charAt(i);
           
            if(sb.length()>0){
                char prev=sb.charAt(sb.length()-1);
                if(adj(curr,prev)){
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }                   
            }
            sb.append(curr);
        }
        return sb.toString();
    }

    boolean adj(char c1,char c2){
         int ch1=c1-'a';
            int ch2=c2-'a';
            if((Math.abs(ch1-ch2)==1)||(c1=='a'&&c2=='z')||(c1=='z'&&c2=='a')){
                return true;
            }
            return false;
    }
}