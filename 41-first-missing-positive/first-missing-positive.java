class Solution {
    public int firstMissingPositive(int[] nums) {
        int index, n=nums.length;
        for(index=0;index<n;index++){
            if(nums[index]<=0 || nums[index]>n)
               nums[index]=n+1;
        }

        for(index=0;index<n;index++){
            int num=Math.abs(nums[index]);
            if(num>n)
              continue;
            if(nums[num-1]>0)
               nums[num-1]=-nums[num-1];  
        }
        for(index=0;index<n;index++){
            if(nums[index]>0)
              return index+1;
        }
        return n+1;
    }
}