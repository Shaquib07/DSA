class Solution {
    public boolean isHappy(int n) {
        Set<Integer> checkCyclic = new HashSet<Integer>();
        int r=0;
        while(checkCyclic.add(n)){
            int squareSum=0;
            while(n>0){
                r=n%10;
                squareSum+=r*r;
                n=n/10;
            }
            if(squareSum==1)
                return true;
            else
                n=squareSum; 
            
        }
        return false;
    }
}