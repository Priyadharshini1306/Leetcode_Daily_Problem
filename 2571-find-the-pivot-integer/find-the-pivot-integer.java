class Solution {
    public int pivotInteger(int n) {
        int total = 0;
        for(int i =1;i<=n;i++) total += i;
        int left = 0;
        for(int i = 1;i<=n;i++) {
            int cur = total - left;
            left += i;
            if(left==cur) {
                return i;
            }
        }
        return -1;
    }
}