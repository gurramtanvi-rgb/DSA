class Solution {
    public int[] runningSum(int[] nums) {
        
        int length = nums.length;
        int[] ans = new int[length];

        
        int sum = 0;

        for(int i=0;i<length;i++){
           sum = sum + nums[i];
           ans[i] = sum;
        }
        return ans;
    }
}