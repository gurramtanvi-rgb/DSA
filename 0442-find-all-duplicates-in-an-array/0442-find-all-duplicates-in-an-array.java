class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        ArrayList<Integer> l = new ArrayList<>();

        map.forEach((key, value) -> {

            if(value>1){
                l.add(key);
            }
        });
        return l;

    }
}