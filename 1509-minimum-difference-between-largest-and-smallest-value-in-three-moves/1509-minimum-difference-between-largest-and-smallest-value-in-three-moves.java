class Solution {
    public int minDifference(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        if(n<=4){
            return 0;
        }
        int d = nums[n-4] - nums[0];
        int a = nums[n-3] - nums[1];
        int b = nums[n-2] - nums[2];
        int c = nums[n-1] - nums[3];
        int x = Math.min(Math.min(d,a),Math.min(b,c));
        return x;
    }
}