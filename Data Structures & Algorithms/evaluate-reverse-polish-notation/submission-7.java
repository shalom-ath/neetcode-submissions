class Solution {
    public int evalRPN(String[] tokens) {

        Deque<Integer> stack = new ArrayDeque<>();

        for(String token : tokens){

            if(token.length() == 1 && !Character.isDigit(token.charAt(0))){

                int right = stack.pop();
                int left = stack.pop();

                switch(token.charAt(0)){

                    case '+':

                    stack.push(left + right);
                    break;

                    case '-':

                    stack.push(left - right);
                    break;

                    case '*':

                    stack.push(left * right);
                    break;

                    case '/':

                    stack.push(left / right);
                    break;
                   
                    
                }
            }

            else{

                stack.push(Integer.parseInt(token));
            }
        }

        return stack.pop();
        
    }
}
