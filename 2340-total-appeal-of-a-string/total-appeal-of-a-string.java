class Solution {
    public long appealSum(String s) {
        int lastAppearance[]=new int[26];
        Arrays.fill(lastAppearance,-1);
        long count=0;

        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);

            long left= i-lastAppearance[c-'a'];
            long right=s.length()-i;
            count+=left*right;

            lastAppearance[c-'a']=i;
        }
        return count;
    }
}