class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        if(n<=1)
          return 1;
        int [] subsequenceDp = new int [n];

        for(int i=1;i<n;i++){
            for(int j=0;j<i;j++){
                if(nums[j]<nums[i])
                    subsequenceDp[i]=Math.max(subsequenceDp[i],1+subsequenceDp[j]);
            }
        }
        int res=0;
        for(int k=0;k<n;k++){
          res= Math.max(res,subsequenceDp[k]);
        }
        return res+1; 
    }
}