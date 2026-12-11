class Solution {
    public void rotate(int[] nums, int k) {
        
        int length = nums.length;
        int left = 0;
        int right = length - 1;

        k = k%length;

        if(length == 0) return;
        
        while(left<right){
            int temp = nums[right];
            nums[right]=nums[left];
            nums[left]=temp;

            left++;
            right--;
        }

        left = 0;
        right = k-1;

        while(left<right){
            int temp = nums[right];
            nums[right]=nums[left];
            nums[left]=temp;

            left++;
            right--;
        }

        left = k;
        right = length-1;

        while(left<right){
            int temp = nums[right];
            nums[right]=nums[left];
            nums[left]=temp;

            left++;
            right--;
        }

    }
}