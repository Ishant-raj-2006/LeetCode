class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();
        for(char c : s.toCharArray()){
            int n = st.length();
            if(n > 0){
                char top = st.charAt(n-1);
                if(Math.abs(c-top) == 1 ||
                (c == 'a' && top == 'z') ||
                (c == 'z' && top == 'a')){
                    st.deleteCharAt(n - 1);
                    continue;
                }
            }
            st.append(c);
        }
        return st.toString();
    }
}