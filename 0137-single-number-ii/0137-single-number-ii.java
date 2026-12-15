class Solution {
    public int singleNumber(int[] nums) {
        int bitsum [] = new int [32];
        for( int n: nums){
            int sum =0;
            for (int i = 0; i < 32; i++) {
                int bit = (n>>i)&1;
                bitsum[31-i] += bit;
            }
        }
        for (int i = 0; i < 32; i++) {
            bitsum[i] = bitsum[i] % 3;
            if(bitsum[i] >1)
                bitsum[i] =1;
        }
        int num=0;
        System.out.println(Arrays.toString(bitsum));
        for (int i = 0; i < 32; i++) {
            if(bitsum[i] ==1)
                num = num | (1<<(31-i));
        }
        return num;
    }
}