
public class DynamicStack<T> {

    private Object[] stack;
    private int top;

    public DynamicStack(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Initial capacity must be greater than zero");
        }
        stack = new Object[initialCapacity];
        top = -1;
    }

    public void push(T value) {
        if (top == stack.length - 1) {
            resize(stack.length * 2);
        }
        stack[++top] = value;
    }

    public T pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }

        T value = (T) stack[top];
        stack[top--] = null;

        if (top + 1 > 0 && top + 1 == stack.length / 4) {
            resize(stack.length / 2);
        }

        return value;
    }

    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }

        return (T) stack[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int size() {
        return top + 1;
    }

    private void resize(int newCapacity) {
        Object[] newStack = new Object[newCapacity];
        System.arraycopy(stack, 0, newStack, 0, top + 1);
        stack = newStack;
    }
}


