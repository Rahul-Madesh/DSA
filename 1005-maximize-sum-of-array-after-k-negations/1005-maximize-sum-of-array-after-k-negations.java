class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        for(int i=0;i<nums.length && k>0 ;i++){
            if(nums[i]<0){
                nums[i] = -nums[i];
                k--;
            }
        }
        int sum = 0;
        int min = Math.abs(nums[0]);
        for(int val : nums){
            sum += val;
            min = Math.min(min,Math.abs(val));
        }
        if(k%2==1){
            sum -= 2*min;
        }
        return sum;
    }
}