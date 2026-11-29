import java.util.*;
class MinStack {
    Stack<Integer> s=new Stack<>();
    Stack<Integer> min=new Stack<>();
    public MinStack() {
    }
    public void push(int val) {
        s.push(val);
        if(min.isEmpty() || val<=min.peek())
            min.push(val);
    }
    public void pop() {
        int x=s.pop();
        if(x==min.peek())
            min.pop();
    }
    public int top() {
        return s.peek();
    }
    public int getMin() {
        return min.peek();
    }
}
