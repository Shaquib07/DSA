class Solution {
    public int[] twoSum(int[] numbers, int target) {
         int left=0, right=numbers.length-1;
        int [] index= new int[2];
        while(left<right){
            if(numbers[left]+numbers[right]==target){
                index[0]=left+1;
                index[1]=right+1;
                break;
            }
            else if(numbers[left]+numbers[right]>target){
                right=right-1;
            }
            else if(numbers[left]+numbers[right]<target){
                left=left+1;
            }      
        }
        return index;
    }
}