class Solution {
    public int smallestDivisor(int[] nums, int t) {
        int low = 1;
        int high = 0;
        for(int i = 0;i<nums.length;i++) {
            high = Math.max(nums[i],high);
        }
        while(low<=high) {
            int mid = low + (high - low)/2;
            if(check(nums,mid,t)) {
                high = mid-1;
            } else {
                low = mid+1;
            }
        }
        return low;
    }
    static boolean check(int[] nums,int mid,int t) {
        int sum = 0;
        for(int i:nums) {
            sum += Math.ceil((double)i/mid);
        }
        return sum<=t;
    }
}