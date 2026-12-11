class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if(n > m ) return false;
        int a =0; 
        int b =0;
        for(int j=0; j<m; j++){
            if(b<n && s.charAt(b) == t.charAt(j)){
                b++;
            }
            // if(b<n && s.charAt(b) == t.charAt(j)){
            //     b++;
            // }
            b = Math.max(b,a+1);
            // if(b >=n) return true;
            if(a<n && s.charAt(a) == t.charAt(j)){
                a++;
            }
        }
        return b>=n;
    }
}