class Solution {
    void backtracking(int index,int[]nums, List<List<Integer>> ans){
        if(index==nums.length){
            List<Integer> tempList = new ArrayList<>();
            for (int num : nums) {
                tempList.add(num);
            }
        ans.add(tempList);
        return;
        }
        Set<Integer> placed = new HashSet<>();

        for(int i=index;i<nums.length;i++){
             if (placed.contains(nums[i])) {
                continue;
            }
            placed.add(nums[i]);
            int temp=nums[i];
            nums[i]=nums[index];
            nums[index]=temp;
            backtracking(index+1,nums,ans);
            temp=nums[i];
            nums[i]=nums[index];
            nums[index]=temp;
        }
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        
        backtracking(0,nums, ans);
        return ans;
    }
}