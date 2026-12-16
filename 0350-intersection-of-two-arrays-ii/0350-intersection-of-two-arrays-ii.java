class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        
        ArrayList<Integer> arr = new ArrayList<>();

        ArrayList<Integer> ans = new ArrayList<>();

        int n = nums1.length;
        int k = nums2.length;

        for(int i=0;i<k;i++){
            arr.add(nums2[i]);
        }

        for(int i=0;i<n;i++){

           if(arr.contains(nums1[i])){
             ans.add(nums1[i]);
             arr.remove(Integer.valueOf(nums1[i]));
           }
        }

        int[] result = new int[ans.size()];

        for(int i=0; i<ans.size(); i++){
           result[i] = ans.get(i);
        }

        return result;

    }
}