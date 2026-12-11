class Solution {
    public int removeDuplicates(int[] nums) {
        
        int length = nums.length;

        int left = 0;
        int right = 1;

        while(left<right && right<length){
            
            if(nums[left]==nums[right]){
                right++;
            }
            else{
                nums[left+1]=nums[right];
                left++;
                right++;
            }
        }
        return left+1;
    }
}