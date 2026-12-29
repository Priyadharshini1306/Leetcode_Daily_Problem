class Solution {
    public int countEven(int num) {
        int cnt = 0;
        for(int i = 1;i<=num;i++) {
            int a = i;
            int sum = 0;
            while(a>0) {
                sum += a%10;
                a /= 10;
            }
            if(sum%2==0) cnt++;
        }
        return cnt;
    }
}