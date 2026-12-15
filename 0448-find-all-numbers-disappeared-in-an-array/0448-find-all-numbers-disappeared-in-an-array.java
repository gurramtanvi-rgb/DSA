class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        
        HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> ans = new ArrayList<>();

        int n = nums.length;

        for(int i=0;i<n;i++){

            set.add(nums[i]);
        }

        for(int i=1;i<=n;i++){
           if(!set.contains(i)){
            ans.add(i);
           }
        }
        return ans;
    }
}