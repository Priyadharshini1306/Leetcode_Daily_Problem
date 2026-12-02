class Solution {
    public boolean squareIsWhite(String s) {
        int num = s.charAt(1)-'0';
        char a = s.charAt(0);
        if(num%2!=0) {
            if(a=='a'||a=='c'||a=='e'||a=='g') return false;
            else return true;
        }
        if(a=='a'||a=='c'||a=='e'||a=='g') return true;
        return false;
    }
}