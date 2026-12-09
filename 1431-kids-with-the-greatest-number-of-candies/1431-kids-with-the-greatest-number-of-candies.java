class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> set = new ArrayList<>();
        int max = 0;
        for(int i : candies){
            max = Math.max(max,i);
        }
        for(int i=0;i<candies.length;i++){
            if(candies[i] + extraCandies >= max){
                set.add(true);

            }
            else{
                set.add(false);
            }
        }
        return set;
    }
}