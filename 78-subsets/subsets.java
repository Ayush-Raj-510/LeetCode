class Solution {
    public void createsubset(int index,int nums[],List<Integer> currentNumber,List<List<Integer>> ans){
        if(index==nums.length){
            ans.add(new ArrayList<>(currentNumber));
            return;
        }
        currentNumber.add(nums[index]);
        createsubset(index+1,nums,currentNumber,ans);
        currentNumber.remove(currentNumber.size()-1);
        createsubset(index+1,nums,currentNumber,ans);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> currentNumber=new ArrayList<>();
        createsubset(0,nums,currentNumber,ans);
        return ans;
    }
}