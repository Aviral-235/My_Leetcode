class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int diff[]=new int[n+1];

        for(int i=0;i<n;i++){
            if(lights[i]!=0){
                int L=Math.max(0,i-lights[i]);
                int R=Math.min(n-1,i+lights[i]);
                diff[L]++;
                diff[R+1]--;
            }
        }

        boolean done[]=new boolean[n];
        int curr=0;
        for(int i=0;i<n;i++){
            curr+=diff[i];
            done[i]=curr>0;
        }

        int idx=0;
        int ans=0;
        while(idx<n){
            if(done[idx]){
                idx++;
                continue;
            }
            int place=Math.min(idx+1,n-1);
            ans++;
            int right=Math.min(n-1,place+1);
            idx=right+1;
        }
        return ans;
    }
}