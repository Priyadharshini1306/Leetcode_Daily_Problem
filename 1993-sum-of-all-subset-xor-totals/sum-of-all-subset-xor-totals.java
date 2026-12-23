class Solution {
    public int subsetXORSum(int[] nums) {
        List<List<Integer>> subset = new ArrayList<>();
        helper(0,nums,new ArrayList<>(),subset);
        int sum = 0;
        for(List<Integer> ls : subset) {
            int xor = 0;
            for(int i:ls) {
                xor = xor ^ i;
            }
            sum += xor;
        }
        return sum;


    }
    void helper(int i,int[] nums,List<Integer> temp,List<List<Integer>> subset) {
        if(i==nums.length) {
            subset.add(new ArrayList<>(temp));
            return;
        }
        //notpick
        helper(i+1,nums,temp,subset);
        //pick
        temp.add(nums[i]);
        helper(i+1,nums,temp,subset);
        temp.remove(temp.size()-1);
    }
}