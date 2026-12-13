class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        for(int i=0;i<s.length()-1;i+=2){
            char newchar=shift(s.charAt(i),s.charAt(i+1));
            sb.setCharAt(i+1,newchar);
        }
        return sb.toString();
    }
    char shift(char a,char b){
        int x=b-'0';
        x+=a;
        char replace=(char) x;
        return replace;
    }
}