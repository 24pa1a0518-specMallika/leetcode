class Solution {
    public int dominantIndex(int[] nums) {
        int n=nums.length;
        int max=-1;
        int smax=-1;
        int maxindx=0;
       for(int i=0;i<n;i++){
            if(max<nums[i]){
                smax=max;
                max=nums[i];
                maxindx=i;
            }else if(smax<nums[i]){
                smax=nums[i];
            }
       }
       if(smax*2<=max){
        return maxindx;
       }else{
        return -1;
       }

    }
}