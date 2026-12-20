class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        //loop over, if open push to stack, if close check the top ,if matching bracket pop and continue.
        for(char c: s.toCharArray()){
            if(c == '(' || c == '{' || c=='['){
                stack.push(c);
            }else if(c==')' && !stack.isEmpty() && stack.peek()== '('){
                stack.pop();
                continue;
            }else if(c=='}' && !stack.isEmpty() && stack.peek()== '{'){
                stack.pop();
                continue;
            }else if(c==']' && !stack.isEmpty() && stack.peek()== '['){
                stack.pop();
                continue;
            }else{
                return false;
            }
        }
        if(!stack.isEmpty()){
            return false;
        }
        return true;
    }
}
