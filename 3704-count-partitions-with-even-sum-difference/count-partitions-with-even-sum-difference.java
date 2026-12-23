class Solution {
    public int countPartitions(int[] nums) {
        int even = 0;
        int total = 0;
        for(int i:nums) {
            total += i;
        }
        int left = 0;
        for(int i=0;i<nums.length-1;i++) {
            left += nums[i];
            int right = Math.abs(total-left);
            if(Math.abs(left-right)%2==0) even++;
        }
        return even;
    }
}