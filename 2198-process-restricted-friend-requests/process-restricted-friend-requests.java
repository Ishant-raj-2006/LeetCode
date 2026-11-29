class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
      boolean[] ans = new boolean[requests.length];
      int[] parent = new int[n];
      for(int i=0; i<n; i++){
        parent[i]=i;
      }  
      for(int i=0; i<requests.length; i++){
        int u = find(parent,requests[i][0]);
        int v = find(parent,requests[i][1]);
        boolean valid = true;
        if(u != v){
           for(int[] r : restrictions){
            int a = find(parent,r[0]);
            int b = find(parent, r[1]);
            if((a == u && b == v) || (a==v && b == u)){
                valid = false;
                break;
            }
           } 
        }
        if(valid){
            ans[i] = true;
            parent[u] = v;
        }
      }

      return ans;
    }
    private int find(int[] parent,int x){
        if(parent[x] != x){
            parent[x] = find(parent , parent[x]);
        }
        return parent[x];
    }
}