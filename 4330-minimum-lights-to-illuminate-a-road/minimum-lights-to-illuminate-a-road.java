class Solution {
    public int minLights(int[] lights) {
       int n = lights.length;
       int reach = -1;
       for(int i=0; i<n; i++){
        if(lights[i] > 0){
            reach = Math.max(reach , i + lights[i]);
        }
        else if(i<= reach){
            lights [i] = -1;
        }
       } 
       int left = n, gap = 0, ans = 0;
       for(int i= n-1; i>=0; i--){
        if(lights[i] > 0){
            left = Math.min(left,i-lights[i]);
        }
        if(lights[i] == 0 && i< left){
            gap++;
        }
        else {
            ans += (gap + 2)/3;
            gap =0;
        }
       }
       return ans + (gap + 2) / 3;
    }
}