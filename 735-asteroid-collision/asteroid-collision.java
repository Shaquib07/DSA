class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        Stack<Integer> stack= new Stack<>();

        for(int i=0;i<asteroids.length;i++){
            int current=asteroids[i];
            boolean destroy=false;

            //we have to pop() on in case when stack peek is -ve and current asteroids is -ve 
            while(!stack.isEmpty() && current<0 && stack.peek()>0){
                if (stack.peek()< Math.abs(current)){
                    stack.pop();
                }
                else if(stack.peek()==Math.abs(current))
                { 
                    stack.pop();
                    destroy=true;
                    break; //both removed so terminate the loop for next element
                }
                else{
                    destroy=true;
                    break;
                }
            }  
            if(!destroy){
                stack.push(current);
            }
        }
        int [] ans = new int [stack.size()];
        for(int j=stack.size()-1;j>=0;j--){
            ans[j]=stack.pop();
        }
        return ans;
    }
}