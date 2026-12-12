class Solution {
    public char[][] rotateTheBox(char[][] b) {
        int n = b[0].length;
        int m = b.length;
        char[][] a = new char[n][m];
        for(char[] ch:a)
            Arrays.fill(ch,'.');
        int c2 = 0;
        int r2 = a.length-1;
        for(int r1 = m-1;r1>=0;r1--) {
            for(int c1 = n -1;c1>=0;c1--) {
                if(b[r1][c1]=='#') {
                    a[r2][c2] = '#';
                    r2--;
                }
                else if(b[r1][c1]=='*') {
                    a[c1][c2] = '*';
                    r2 = c1 - 1;
                }
            }
            r2 = n -1;
            c2++;

        } 
        return a;
        
    }
}