class Solution {
    public int sumOfEncryptedInt(int[] nums) {
        for(int i = 0;i<nums.length;i++){
            int max = 0;
            int n = nums[i];
            int l = 0;
            while(n>0) {
                max = Math.max(max,n%10);
                n /= 10;
                l++;
            }
            int num = 0;
            while(l-- > 0) {
                num = num * 10 + max; 
            }
            nums[i] = num;

        }
        int sum = 0;
        for(int i:nums) {
            sum += i;
        }
        return sum;
    }
}