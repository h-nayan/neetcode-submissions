class MinStack {

    private Deque<Integer> stk;
    private Deque<Integer> minStk;

    public MinStack() {
        stk = new ArrayDeque<>();
        minStk = new ArrayDeque<>();
    }
    
    public void push(int val) {
        stk.push(val);

        if (minStk.isEmpty() || val <= minStk.peek()) {
            minStk.push(val);
        }
    }
    
    public void pop() {
        Integer popped = stk.pop();

        if (popped.equals(minStk.peek())) {
            minStk.pop();
        }
    }
    
    public int top() {
        return stk.peek();
    }
    
    public int getMin() {
        return minStk.peek();
    }
}
