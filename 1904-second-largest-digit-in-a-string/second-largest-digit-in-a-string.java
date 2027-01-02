class Solution {
    public int secondHighest(String s) {
        int fst = -1;
        int snd = -1;
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            if(Character.isDigit(c)){
                int dig = c -'0';
                if(dig > fst){
                    snd = fst;
                    fst = dig;
                }
                else if (dig < fst && dig > snd){
                    snd = dig;
                }
            }
        }
        return snd;
    }
}