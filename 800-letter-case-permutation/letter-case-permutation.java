class Solution {
    void solve(int i,String s,StringBuilder sb,HashSet<String> ans) {
        if(i==s.length()) {
            ans.add(new String(sb));
            return;
        }
        //upper
        sb.append(Character.toUpperCase(s.charAt(i)));
        solve(i+1,s,sb,ans);
        sb.deleteCharAt(sb.length()-1);
        //lower
        sb.append(Character.toLowerCase(s.charAt(i)));
        solve(i+1,s,sb,ans);
        sb.deleteCharAt(sb.length()-1);
        
    }
    public List<String> letterCasePermutation(String s) {
        HashSet<String> ans = new HashSet<>();
        StringBuilder sb = new StringBuilder();
        solve(0,s,sb,ans);
        return new ArrayList<>(ans);
    }
}