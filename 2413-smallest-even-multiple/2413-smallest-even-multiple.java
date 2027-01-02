class Solution {
    public int smallestEvenMultiple(int n) {
        
        int k = Math.min(n,2);
        int m = Math.max(n,2);

        while(k!=0){

            int r = m % k;
            m = k;
            k = r;
        }

        int ans = (n*2)/m;

        return ans;
    }
}