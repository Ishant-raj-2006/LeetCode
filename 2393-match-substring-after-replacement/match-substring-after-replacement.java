class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[128][128];
        for(char[] m : mappings){
            map[m[0]][m[1]] = true;
        }
        for(int i=0; i<=s.length() - sub.length(); i++){
            boolean match = true;
            for(int j=0; j<sub.length(); j++){
                char a = sub.charAt(j);
                char b = s.charAt(i+j);
                if(a !=b && !map[a][b]){
                    match = false;
                    break;
                }
            }
            if(match){
                return true;
            }
        }
        return false;
    }
}