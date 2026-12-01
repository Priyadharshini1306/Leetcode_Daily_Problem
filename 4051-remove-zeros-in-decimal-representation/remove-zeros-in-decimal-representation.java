class Solution {
    public long removeZeros(long n) {
        long num = 0;
        while(n>0) {
            if(n%10!=0) {
                num = num * 10 + n%10;
            }
            n /= 10;
        }
        n = 0;
        while(num>0) {
            n = n * 10 + num%10;
            num /= 10;
        }
        return n;

    }
}