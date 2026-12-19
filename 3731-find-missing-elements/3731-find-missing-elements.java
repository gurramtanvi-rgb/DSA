class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        
        ArrayList<Integer> ans = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i < nums.length; i++){
            set.add(nums[i]);
        }
        
        int max = nums[0];

        for(int i = 0; i < nums.length; i++){
            max = Math.max(max, nums[i]);
        }
        
        int min = nums[0];

        for(int i = 0; i < nums.length; i++){
            min = Math.min(min, nums[i]);
        }

        for(int i=min;i<=max;i++){
            if(!set.contains(i)){
                ans.add(i);
            }
        }

        return ans;

    }
}