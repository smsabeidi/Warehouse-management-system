import java.util.NoSuchElementException;

public class MyStack<T> implements StackADT<T> {

    private T[] stack;
    private int top;
    private static final int DEFAULT_CAPACITY = 10;

    @SuppressWarnings("unchecked")
    public MyStack() {
        stack = (T[]) new Object[DEFAULT_CAPACITY];
        top = -1;
    }

    @SuppressWarnings("unchecked")
    public MyStack(int capacity) {
        if (capacity > MAX_CAPACITY) {
            throw new IllegalArgumentException("Capacity exceeds maximum");
        }
        stack = (T[]) new Object[capacity];
        top = -1;
    }

    @Override
    public void push(T item) {
        if (item == null) {
            throw new IllegalArgumentException();
        }
        if (top + 1 >= stack.length) {
            if (stack.length >= MAX_CAPACITY) {
                throw new IllegalStateException();
            }
            growArray();
        }
        stack[++top] = item;
    }

    @Override
    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        T item = stack[top];
        stack[top] = null;
        top--;
        return item;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return stack[top];
    }

    @Override
    public boolean isEmpty() {
        return top == -1;
    }

    @Override
    public int size() {
        return top + 1;
    }

    @Override
    public Object[] toArray() {
        Object[] result = new Object[size()];
        for (int i = 0; i < size(); i++) {
            result[i] = stack[i];
        }
        return result;
    }

    @SuppressWarnings("unchecked")
    private void growArray() {
        int newCapacity = Math.min(stack.length * 2, MAX_CAPACITY);
        T[] newStack = (T[]) new Object[newCapacity];
        System.arraycopy(stack, 0, newStack, 0, stack.length);
        stack = newStack;
    }
}