class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int l=0,r=0,windowSum=0,size=Integer.MAX_VALUE;
        while(r<nums.length){
            windowSum=windowSum+nums[r];
            while(windowSum>=target){
                size=Math.min(size,r-l+1);
                windowSum=windowSum-nums[l];
                l++;
            }
            r++;
        }
        if(size==Integer.MAX_VALUE)
            return 0;
        return size;
    }
}