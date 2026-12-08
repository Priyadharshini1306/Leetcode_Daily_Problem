class Solution {
    public int maxFrequencyElements(int[] nums) {
        int[] fre = new int[101];
        int max = -1;
        for(int i = 0;i<nums.length;i++) {
            fre[nums[i]]++;
            max = Math.max(max,fre[nums[i]]);
        }
        int count = 0;
        for(int i = 1;i<101;i++) {
            if(fre[i]==max) {
                count += max;
            }
        }
        return count;
    }
}