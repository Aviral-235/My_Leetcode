class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        List<Integer> list=new ArrayList<>();
        Map<Integer,Integer> mpp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            list.add(nums[i]);
            mpp.put(nums[i],i);
        }

        for(int arr[]:operations){
            int curr=arr[0];
            int replace=arr[1];

                int idx=mpp.get(curr);
                list.set(idx,replace);
                mpp.remove(curr);
                mpp.put(replace,idx);
            
        }
        for(int i=0;i<nums.length;i++){
            nums[i]=list.get(i);
        }
        return nums;
    }
}