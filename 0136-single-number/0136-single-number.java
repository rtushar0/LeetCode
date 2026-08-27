class Solution {
    public int singleNumber(int[] nums) {
       int l = nums.length;
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < l-i-1; j++) {
                if(nums[j] >nums[j+1]){
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(nums));
        int x = -10;
        for (int i = 0; i < l-1; i+=2) {
            if(nums[i] != nums[i+1]){
                x = nums[i];
                break;
            }
        }
        if(x== -10 && l%2 !=0)
            x = nums[l-1];



        return x;
    }
}