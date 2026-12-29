class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        ArrayList<Integer> list = new ArrayList<Integer>();

        int [] num = sort(nums, nums.length-1,0);
        
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] == target){
                list.add(i);
            }
        }
        return list;
    }
    static int[] sort (int[] arr, int i, int j){

        if(i==0)
            return arr;

        if(i>j){

            if(arr[j]>arr[j+1]){
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;
            }
            return sort(arr, i,j+1);

        }
        else{
            return sort(arr, i-1,0);
        }

    }
}