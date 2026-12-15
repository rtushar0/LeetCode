class Solution {
    public int countPrimeSetBits(int left, int right) {
        int c=0;
        for (int i = left; i <= right ; i++) {
            int co=Integer.bitCount(i);
            switch (co) {
            case 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31 -> c++;
}
        }
        return c;
    }
}