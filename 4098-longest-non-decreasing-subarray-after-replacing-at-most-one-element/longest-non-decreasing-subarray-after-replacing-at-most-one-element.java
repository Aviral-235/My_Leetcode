class Solution {
    public int longestSubarray(int[] nums) {
        int i=0;
        int res=1;
        int prevSubarraySum=0;
        while(i<nums.length){
            int j=i;
            while(j+1<nums.length&&nums[j+1]>=nums[j]){
                j++;
            }

            int len=j-i+1;
            res=Math.max(res,Math.min(nums.length,len+1));

            if(i>=2){
               boolean changeleft= (nums[i-2]<=nums[i]);
               boolean changecurr= ((i+1<nums.length)&&(nums[i-1]<=nums[i+1]));

               if(changeleft||changecurr){
                res=Math.max(res,len+prevSubarraySum);
               }
            }
            prevSubarraySum=len;
            i=j+1;
        }
        return res;
    }
}