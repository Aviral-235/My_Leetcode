class Solution {
    public int findCenter(int[][] edges) {
        int max=0;
        for(int edge[]:edges){
            max=Math.max(edge[0],Math.max(edge[1],max));
        }
        int arr[]=new int[max+1];
        for(int edge[]:edges){
            arr[edge[0]]++;
            arr[edge[1]]++;
        }

        for(int i=1;i<arr.length;i++){
            if(arr[i]==max-1){
                return i;
            }
        }
        return -1;
    }
}