class Solution {
    public int findMirrorException(int[] nums) {
        int n = nums.length;
       HashSet<Integer> set = new HashSet<>();
       for(int nm : nums){
        set.add(nm);
       }
        for(int i=0 ; i<n ;i++){
            int original = nums[i];
            int temp = nums[i];
         
             int sum=0;
             while(temp>0){
                int digit = temp%10;
                sum = sum * 10 + digit;
                temp /= 10;
             }
             if(!set.contains(sum)){
                return nums[i];
             }
             
        }
        return -1;
    }
}