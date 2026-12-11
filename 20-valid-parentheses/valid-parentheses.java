class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack= new Stack<>();
        /*boolean ans=true;
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            if(stack.isEmpty() && (ch==')' || ch=='}' || ch==']'))
               ans=false;
            else if(ch=='(' || ch=='{' || ch=='[')
                stack.push(ch);
            else if( !stack.isEmpty() &&(ch==')' || ch=='}' || ch==']')){
                char popVal= stack.pop();
               
                if(( ch==')' && popVal!='(') || (ch=='}' && popVal != '{') || (ch==']' && popVal != '['))
                   ans=false;

            }    
        }
        if(!stack.isEmpty())
            ans= false;
        
        return ans;*/

        for( char ch : s.toCharArray()){
            if(ch=='(')
              stack.push(')');
            else if(ch=='{')
               stack.push('}');
            else if(ch=='[')
               stack.push(']');
            else if(stack.isEmpty() || stack.pop()!=ch)
               return false;
        }
        return stack.isEmpty();
    }
}