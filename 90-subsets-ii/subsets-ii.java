class Solution {
    void solve(int i,int[] nums,List<Integer> temp,HashSet<List<Integer>> ans) {
        if(i==nums.length) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[i]);
        solve(i+1,nums,temp,ans);
        temp.remove(temp.size()-1);
        solve(i+1,nums,temp,ans);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        HashSet<List<Integer>> ans = new HashSet<>();
        solve(0,nums,new ArrayList<>(),ans);
        return new ArrayList<>(ans);
    }
}