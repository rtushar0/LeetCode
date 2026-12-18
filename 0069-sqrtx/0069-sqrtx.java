class Solution {
    public int mySqrt(int x) {
         long s =0, e =x, m=0;
        while (s<=e){
            m = (s+e)/2;
            if(m*m>x){
                e =m-1;
            }
            if(m*m<x)
                s = m+1;
            if(m*m ==x) {
                return (int)m;
            }
        }
        return (int)e;
    }
}