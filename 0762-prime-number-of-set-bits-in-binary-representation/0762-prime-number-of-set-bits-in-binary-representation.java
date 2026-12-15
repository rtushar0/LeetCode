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
            switch (co) {
            case 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31 -> c++;
}
        }
        return c;
    }
}