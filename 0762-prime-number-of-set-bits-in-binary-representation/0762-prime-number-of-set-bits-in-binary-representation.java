class Solution {
    public int countPrimeSetBits(int left, int right) {
        int c=0;
        for (int i = left; i <= right ; i++) {
            int co= 0;
            int n =i;
            while(n>0){
                if((n&1) == 1)
                    co++;
                n =n>>1;
            }
             if(co==2 ||co==3 ||co==5 ||co==7 ||co==11 ||co==13 ||co==17 ||co==19 ||co==23 ||co==29 ||co==31)
                c++;
        }
        return c;
    }
}