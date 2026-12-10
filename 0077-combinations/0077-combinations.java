class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> list= new ArrayList<>();
        backtracking(1,n,k,list,ans);
        return ans;
    }
    void backtracking(int index,int n,int k,List<Integer> list, List<List<Integer>> ans){
        if(list.size()==k){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i=index;i<=n;i++){
            list.add(i);
            backtracking(i+1,n,k,list,ans);
            list.remove(list.size()-1);
        }
    }
}