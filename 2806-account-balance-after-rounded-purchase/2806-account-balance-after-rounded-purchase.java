class Solution {
    public int accountBalanceAfterPurchase(int purchaseAmount) {
        
        int rem = purchaseAmount%10;
        int res;

        if(rem==0){
            res = 100 - purchaseAmount;
        }
        else if(rem==5){
            res = 100 - (purchaseAmount+5);
        }
        else if(rem<5){
            res = 100 - (purchaseAmount-rem);
        }
        else{
            res = 100 - (purchaseAmount+(10-rem));
        }
        return res;
    }
}