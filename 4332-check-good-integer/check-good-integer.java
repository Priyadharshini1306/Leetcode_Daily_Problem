class Solution {
    public boolean checkGoodInteger(int n) {
        int digitsum = 0;
        int sqrsum = 0;
        while(n>0) {
            digitsum += n%10;
            sqrsum += (n%10)*(n%10);
            n /= 10;
        }
        if(sqrsum-digitsum>=50) return true;
        return false;
    }
}