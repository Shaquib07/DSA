class Solution {
    public int majorityElement(int[] nums) {
        // HashMap<Integer,Integer> majority = new HashMap<>();
        // int size=nums.length,i,count,ans=nums[0];
        // if(size==1)
        //     return ans;
        // for (i=0;i<size;i++)
        // {
        //      if(!majority.containsKey(nums[i]))
        //      {
        //         majority.put(nums[i],1);
        //      }
        //      else{
        //         count = majority.get(nums[i]);
        //         majority.put(nums[i],count+1);
        //      }
        //      if(majority.get(nums[i])>size/2){
        //         ans=nums[i];
        //         break;
        //      }
        // }
        // return ans;/

        int count=0, candidate=0;
        for(int i=0;i<nums.length;i++){
            if(count==0)
              candidate=nums[i];

            if(nums[i]==candidate)
              count++;
            else
              count--;

        }
        return candidate;
    }
}