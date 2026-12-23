class Solution {
    public int coinChange(int[] coins, int amount) {
        if(amount==0)
          return 0;
        int [] minNoCoinDp = new int [amount+1];
        for(int i=1;i<=amount;i++){
            minNoCoinDp[i]=Integer.MAX_VALUE;
            for(int coin:coins){
                if(coin<=i && minNoCoinDp[i-coin]!=Integer.MAX_VALUE)
                    minNoCoinDp[i]=Math.min(minNoCoinDp[i],1+minNoCoinDp[i-coin]);
            }
        }
        if(minNoCoinDp[amount]==Integer.MAX_VALUE)
           return -1;
        return minNoCoinDp[amount];
    }
}