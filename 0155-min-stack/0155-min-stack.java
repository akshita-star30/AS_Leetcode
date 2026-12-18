class MinStack {
    Stack<Integer> st1;
    Stack<Integer> st2;

    public MinStack() {
        this.st1 = new Stack<>();
        this.st2 = new Stack<>();
    }
    
    public void push(int value) {
        st1.push(value);
      
        if (st2.isEmpty() || value <= st2.peek()) {
            st2.push(value);
        }
    }
    
    public void pop() {
        if (st1.isEmpty()) {
            return;
        }
        int popped = st1.pop();
     
        if (!st2.isEmpty() && popped == st2.peek()) {
            st2.pop();
        }
    }
    
    public int top() {
        return st1.peek();
    }
    
    public int getMin() {
        return st2.peek();
    }
}
