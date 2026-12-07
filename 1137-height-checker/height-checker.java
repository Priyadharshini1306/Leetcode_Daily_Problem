class Solution {
    public int heightChecker(int[] h) {
        int[] a = new int[h.length];
        for(int i = 0;i<h.length;i++) {
            a[i] = h[i];
        }
        int count = 0;
        Arrays.sort(a);
        for(int i = 0;i<h.length;i++) {
            if(a[i]!=h[i]) {
                count++;
            }
        }
        return count;
    }
}