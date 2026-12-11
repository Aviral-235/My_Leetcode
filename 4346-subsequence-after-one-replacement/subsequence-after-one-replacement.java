class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int i1=0;
        int i0=0;
        int j=0;
        while(j<t.length()&&i1<s.length()){
            char c=t.charAt(j);
            if(c==s.charAt(i1)){
                i1++;
            }
            i1=Math.max(i1,i0+1);
            if(c==s.charAt(i0)){
                i0++;
            }
            j++;
        }
        return i1==s.length();
    }
}