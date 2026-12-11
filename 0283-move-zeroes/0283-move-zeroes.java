class Solution {
    public void moveZeroes(int[] nums) {
        
        int left = 0;
        int right = 1;
        int length = nums.length;

        while(right<length){

            if(nums[left]==0 && nums[right]!=0){
                int temp = nums[left];
                nums[left]=nums[right];
                nums[right]=temp;

                left++;
            }
            if(nums[left]!=0){
                left++;
            }
            right++;
        }
    }
}