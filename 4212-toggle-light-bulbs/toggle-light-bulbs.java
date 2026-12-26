class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] on = new int[100+1];
        for(int i:bulbs) {
            if(on[i]==0) on[i] = 1;
            else on[i] = 0;
        }
        List<Integer> ans = new ArrayList<>();
        for(int i = 1;i<101;i++) {
            if(on[i]==1) ans.add(i);
        }
        Collections.sort(ans);
        return ans;
    }
}