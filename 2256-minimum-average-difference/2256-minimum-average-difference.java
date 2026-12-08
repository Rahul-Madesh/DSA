class Solution {
    public int minimumAverageDifference(int[] nums) {
        long arr = 0,a=0;
        int l=nums.length;
        for(int i=0;i<l;i++){
            arr += nums[i];
        }
        long ls = 0;
        long minval = Long.MAX_VALUE;
        int index = 0;
        long val =0;
        for(int i=0;i<l;i++){
            ls += nums[i];
            arr -= nums[i];
            long left = ls/(i+1);
            long right = 0 ;
        
            if(i != l-1){
                right = arr /(l-i-1);
            }
            val = Math.abs(left - right);
            if(val < minval){
                minval = val;
                index = i;
            }
            if(minval == 0){
                index = i;
                return index;
            }
        }
        return index;
    }
}