class Solution {
    public int minSteps(String s, String t) {
        int[] hash = new int[26];
        int[] hash1 = new int[26];
        for(int i = 0;i<s.length();i++) {
            hash[s.charAt(i)-'a']++;
            hash1[t.charAt(i)-'a']++;
        }
        int count = 0,count1 = 0;
        for(int i = 0;i<s.length();i++) {
            if(hash1[s.charAt(i)-'a']>0) {
                count++;
                hash1[s.charAt(i)-'a']--;
            }
            if(hash[t.charAt(i)-'a']>0) {
                count1++;
                hash[t.charAt(i)-'a']--;
            }
        }
        return count>count1?s.length()-count1:s.length()-count;
    }
}