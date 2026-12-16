class Solution {
    public double myPow(double x, int n) {
        double ans =1, base =x;
        long N=n;
        int f=-1;
        if(N<0){
            N = -N;
            f=1;
        }

        while(N>0){

            if((N&1) ==1){
                ans = ans *base;
            }
            base *= base;
            N = N>>1;
        }
        if(f==1)
        ans = 1/ans;

        return ans;
    }
}