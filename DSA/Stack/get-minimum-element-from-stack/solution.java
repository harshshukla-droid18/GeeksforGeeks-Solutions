
class SpecialStack {
    java.util.Stack<Integer> stack;
    java.util.Stack<Integer> minStack;

    SpecialStack() {
        stack = new java.util.Stack<>();
        minStack = new java.util.Stack<>();
    }

    void push(int x) {
        stack.push(x);

        if (minStack.isEmpty() || x <= minStack.peek()) {
            minStack.push(x);
        }
    }

    void pop() {
        if (stack.isEmpty()) {
            return;
        }

        int removed = stack.pop();

        if (removed == minStack.peek()) {
            minStack.pop();
        }
    }

    int peek() {
        if (stack.isEmpty()) {
            return -1;
        }

        return stack.peek();
    }

    boolean isEmpty() {
        return stack.isEmpty();
    }

    int getMin() {
        if (minStack.isEmpty()) {
            return -1;
        }

        return minStack.peek();
    }
}
