class Solution {
    public List<List<Integer>> combinationSum(int[] arr, int t) {
        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> cur = new ArrayList<>();
        solve(0,arr,t,cur,ans);
        return ans;
    }
    void solve(int i,int[] arr,int t,ArrayList<Integer> cur,List<List<Integer>> ans)
    {
        if(t==0) {
            ans.add(new ArrayList<>(cur));
            return;
        }
        if(i==arr.length) {
            return;
        }
        //pick
        if(arr[i]<=t) {
            cur.add(arr[i]);
            solve(i,arr,t-arr[i],cur,ans);
            cur.remove(cur.size()-1);
        }
        //not pick
        solve(i+1,arr,t,cur,ans);
    }
}