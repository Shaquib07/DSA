class Solution {
    public int coinChange(int[] coins, int amount) {
        //edge case
        if(amount==0)
          return 0;
        //storing min no of coins need to make amount (i.e index=amount)  
        int [] minNoCoinDp = new int [amount+1];
        for(int i=1;i<=amount;i++){
            minNoCoinDp[i]=Integer.MAX_VALUE;
            for(int coin:coins){
                //finding min from only eligible coin from coins array (coin<=i)
                if(coin<=i && minNoCoinDp[i-coin]!=Integer.MAX_VALUE)
                    minNoCoinDp[i]=Math.min(minNoCoinDp[i],1+minNoCoinDp[i-coin]);
            }
        }
        if(minNoCoinDp[amount]==Integer.MAX_VALUE)
           return -1;
        return minNoCoinDp[amount];
    }
}