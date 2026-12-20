class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long c=0;
        for(int i=0;i<n;i++){
            int max = nums[i];
            int min = Integer.MAX_VALUE;
            for(int j=i; j<n;j++){
                max = Math.max(max,nums[j]);
                min = Math.min(min,nums[j]);
                c += max - min;
            }
        }
        return c;
    }
}