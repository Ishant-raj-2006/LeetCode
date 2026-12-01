class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long left = 1,right = 2000000000L;
        long lcmAB = lcm(a,b);
        long lcmBC = lcm(b,c);
        long lcmAC = lcm(a,c);
        long lcmABC = lcm(lcmAB,c);
        while(left<right){
            long mid = left + (right - left) /2;
            long count = mid / a + mid / b + mid / c  
            - mid /lcmAB 
            - mid / lcmBC 
            - mid / lcmAC
            + mid / lcmABC;
            if(count >= n){
                right = mid ;
            }
            else{
                left = mid +1;
            }
        }
        return (int) left;
    }
    private long gcd(long a, long b){
        while(b != 0){
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
    private long lcm(long a , long b){
        return a / gcd(a,b) * b; 
    }
}