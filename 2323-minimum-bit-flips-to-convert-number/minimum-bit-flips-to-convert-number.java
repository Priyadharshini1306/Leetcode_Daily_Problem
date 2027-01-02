class Solution {
    public int minBitFlips(int start, int goal) {
        int ans = start ^ goal;
        String s = Integer.toBinaryString(ans);
        int count = 0;
        for(int i = 0;i<s.length();i++) {
            if(s.charAt(i)=='1') count++;
        }
        return count;
    }
}