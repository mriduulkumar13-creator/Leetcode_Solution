class Solution {
    void backtracking(int index,int []nums,List<List<Integer>>ans){
        
        if(index==nums.length){
            List<Integer> tempList = new ArrayList<>();
            for (int num : nums) {
                tempList.add(num);
            }
        ans.add(tempList);
        return;
        }

        for(int i=index;i<nums.length;i++){
            int temp=nums[i];
            nums[i]=nums[index];
            nums[index]=temp;
            backtracking(index+1,nums,ans);
            temp=nums[i];
            nums[i]=nums[index];
            nums[index]=temp;
        }
       
        
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> list=new ArrayList<>();
        
        backtracking(0,nums,ans);
        return ans;
    }
}