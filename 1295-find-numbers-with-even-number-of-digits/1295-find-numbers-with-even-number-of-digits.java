class Solution {
    public int findNumbers(int[] nums) {
        
    int count=0;
    for(int i=0;i<nums.length;i++){
        int rem=0;
        int count1=0;
        while(nums[i]!=0){
            rem=rem%10;
            count1++;
            nums[i]=nums[i]/10;
        }

        if(count1%2==0){
            count++;
        }
    }
    return count;
    }
}