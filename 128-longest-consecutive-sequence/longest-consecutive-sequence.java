class Solution {
    public int longestConsecutive(int[] nums) {
    //     Map<Integer,Integer> map=new HashMap<>();
    //     for(int i=0;i<nums.length;i++){
    //         map.put(nums[i], i);
    //     }      
    //     int maxcount=0;
    //     for(int num : nums){
    //         int counter=0;
    //         while(map.containsKey(num)){
    //             counter++;
    //             num--;
    //         }
    //         maxcount=Math.max(maxcount,counter);
    //     }
    // return maxcount;
    
        int count=0,maxCount=0;
        if(nums.length>0){
            Set <Integer> set = new HashSet<>();
            for(int n : nums){
                set.add(n);
            }
            for(Integer num : set){
                if(!set.contains(num-1)){
                    count=1;
                    while(set.contains(num+count))
                        count++;
                    maxCount=(count>maxCount)? count:maxCount;
                }
            }
        }
        return maxCount;     
    }
}