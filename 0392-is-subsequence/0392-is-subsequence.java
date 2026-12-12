class Solution {
    public boolean isSubsequence(String s, String t) {
        
        int m = 0;
        int n = 0;
        int count = 0;

        while(n<t.length()){
             if(m<s.length() && t.charAt(n)==s.charAt(m)){
                count++;
                m++;
             }
             n++;
        }
        if(count==s.length()){
            return true;
        }
        return false;
    }
}