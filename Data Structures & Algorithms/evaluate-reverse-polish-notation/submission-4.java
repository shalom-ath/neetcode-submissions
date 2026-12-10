class Solution {
    public int evalRPN(String[] tokens) {

        int[] stack = new int[tokens.length];

        int top = 0;

        for(String token : tokens){

            if(token.length() == 1 && !Character.isDigit(token.charAt(0))){

                int right = stack[--top];
                int left = stack[--top];

                switch(token.charAt(0)){

                    case '+':

                    stack[top++] = left + right;
                    break;

                    case '-':

                    stack[top++] = left - right;
                    break;

                    case '*':

                    stack[top++] = left * right;
                    break;

                    case '/':

                    stack[top++] = left / right;
                    break;

                }
            }

            else{

                stack[top++] = Integer.parseInt(token);
            }
        }

        return stack[0];
        
    }
}
