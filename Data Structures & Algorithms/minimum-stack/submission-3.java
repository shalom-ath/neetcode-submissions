class MinStack {

    Deque<Integer> stack;
    Deque<Integer> minstack;

    public MinStack() {

        stack = new ArrayDeque<>();
        minstack = new ArrayDeque<>();
        
    }
    
    public void push(int val) {

        stack.push(val);
        
        
        if(minstack.isEmpty() || val <= minstack.peek()){

            minstack.push(val);
        }
        
    }
    
    public void pop() {

        int poppedvalue = stack.pop();

        if(poppedvalue == minstack.peek()){

            minstack.pop();
        }
        
    }
    
    public int top() {

        return stack.peek();
        
    }
    
    public int getMin() {

        return minstack.peek();
        
    }
}
