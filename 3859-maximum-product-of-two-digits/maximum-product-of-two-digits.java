class Solution {
    public int maxProduct(int n) {
        int len = 0;
        int a = n;
        while(n>0) {
            len++;
            n/=10;
        }
        int[] ans = new int[len];
        int k = 0;
        while(a>0) {
            ans[k++] = a%10;
            a/=10;
        }
        int max = -1;
        for(int i = 0;i<len-1;i++) {
            for(int j = i+1;j<len;j++) {
                max = Math.max(ans[i]*ans[j],max);
            }
        }
        return max;
    }
}