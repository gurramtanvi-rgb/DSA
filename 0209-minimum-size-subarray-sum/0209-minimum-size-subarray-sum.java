class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        int count = 0;

        int left = 0;
        int right = 0;
        int k = 0;
        int ans = Integer.MAX_VALUE;

        int n = nums.length;
        int sum = 0;

        while(right<n){

            sum = sum + nums[right];

            while(sum>=target){
              k = right-left+1;
              ans = Math.min(ans,k);

              sum = sum - nums[left];
              left++;
            }
            right++;
        }
        if(ans<Integer.MAX_VALUE){
            return ans;
        }
        return 0;
    }
}