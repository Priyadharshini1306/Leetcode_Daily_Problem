class Solution {
    public boolean validDigit(int n, int x) {
        boolean b = false;
        boolean a = false;
        while(n>0) {
            if(n%10==x) a = true;
            if(n<10 && n%10!=x) b = true;
            n /= 10;
        }
        return a && b;
    }
}