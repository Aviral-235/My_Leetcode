class Solution {
    public int minimumAverageDifference(int[] nums) {
        long arr[]=new long[1_00_000];
        Arrays.fill(arr,Long.MAX_VALUE);
        long sum=0;
        for(int x:nums){
            sum+=x;
        }
        long sumTillIdx=0;
        for(int i=0;i<nums.length;i++){
            sumTillIdx+=nums[i];
            long avgTillIdx=sumTillIdx/(i+1);
            sum-=nums[i];
            long avgRem=0;
            if(nums.length-i-1>0){
                avgRem=sum/(nums.length-i-1);
            }
            arr[i]=Math.abs(avgTillIdx-avgRem);
        }
        long minAvg=Long.MAX_VALUE;
        int ans=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<minAvg){
                ans=i;
                minAvg=arr[i];
            }
        }
        return ans;
    }
}