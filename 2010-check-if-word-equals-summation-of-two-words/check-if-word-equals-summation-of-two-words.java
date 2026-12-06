class Solution {
    public boolean isSumEqual(String f, String s, String t) {
        int num1 = 0;
        int num2 = 0;
        int num3 = 0;
        int i = 0;
        while(i<f.length()) {
            num1 = (num1 * 10) + f.charAt(i)-'a';
            i++;
        }
        i = 0;
        while(i<s.length()) {
            num2 = (num2 * 10) + s.charAt(i)-'a';
            i++;
        }
        i = 0;
        while(i<t.length()) {
            num3 = (num3 * 10) + t.charAt(i)-'a';
            i++;
        }
        return num1+num2==num3;


    }
}