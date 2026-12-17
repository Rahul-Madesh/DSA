class Solution {
    public void f(int i,int target,List<Integer> temp,List<List<Integer>> ans,int[] candidates){
        if(target==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(i==candidates.length) return;
        if(candidates[i]<=target){
            temp.add(candidates[i]);
            f(i,target-candidates[i],temp,ans,candidates);
            temp.remove(temp.size()-1);
            
        }
        f(i + 1, target, temp, ans, candidates);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        f(0,target,temp,ans,candidates);
        return ans;
    }

}