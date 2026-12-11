class Solution {
    void backtracking(int index,int []candidates,int target, List<Integer> list,List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(list));
            return;
        }
        if(target<0){
            return;
        }
        for(int i=index;i<candidates.length;i++){
            list.add(candidates[i]);
            backtracking(i,candidates,target-candidates[i],list,ans);
            list.remove(list.size()-1);
        }
        
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> list=new ArrayList<>();
        backtracking(0,candidates,target ,list , ans);
        return ans;
    }
}