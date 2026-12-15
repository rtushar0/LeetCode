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
            System.out.println(co);
            int count =0;
            for (int j = 1; j < co; j++) {
                if(co%j ==0)
                    count ++;
            }
            if(count ==1)
                c++;
        }
        return c;
    }
}