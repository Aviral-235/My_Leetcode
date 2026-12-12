class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int arr[]=new int[3];
        int i=0;
        int jl=0;
        int jr=nums.length-1;

        while(i<3&&(jl<=jr)){
            if(Math.abs(nums[jl])>Math.abs(nums[jr])){
                arr[i]=nums[jl];
                jl++;
            }
            else{
                arr[i]=nums[jr];
                jr--;
            }
            i++;
        }

        int neg=0;
        for(int x:arr){
            if(x<0){
                neg++;
            }
        }
        int smallest=Integer.MAX_VALUE;
        int sidx=0;
        int sign=0;
        for(int id=0;id<3;id++){
            if(Math.abs(arr[id])<smallest){
                sidx=id;
                smallest=Math.abs(arr[id]);
                if(arr[id]<0){
                    sign=1;
                }
                else{
                    sign=0;
                }
            }
        }
        if(sign==1){
            neg--;
        }
        long prod=1;

        if(neg%2==0){
            prod=1_000_00;
            for(int id=0;id<3;id++){
                if(id!=sidx) prod*=arr[id];
            }
        }
        else{
            prod=-1_000_00;
            for(int id=0;id<3;id++){
               if(id!=sidx) prod*=arr[id];
            }
        }
        return prod;
    }
}