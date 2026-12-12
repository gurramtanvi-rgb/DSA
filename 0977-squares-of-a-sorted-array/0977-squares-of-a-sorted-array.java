class Solution {
    public int[] sortedSquares(int[] nums) {
        
        int left = 0;
        int right = nums.length-1;
        int[] ans = new int[nums.length];
        int index = nums.length-1;

        while(left<=right){
            int s1 = nums[left] * nums[left];
            int s2 = nums[right] * nums[right];

            if(s1>s2){
                ans[index] = s1;
                left++;
            }
            else{
                ans[index] = s2;
                right--;
            }
            index--;   
        }
        return ans;
    }
}