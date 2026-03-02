import java.util.Comparator;
import java.util.NoSuchElementException;

public class MyPriorityQueue<T> implements PriorityQueueADT<T> {

    private T[] queue;
    private int size;
    private Comparator<T> comparator;
    private static final int DEFAULT_CAPACITY = 10;

    @SuppressWarnings("unchecked")
    public MyPriorityQueue(Comparator<T> comparator) {
        this.comparator = comparator;
        this.queue = (T[]) new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    @SuppressWarnings("unchecked")
    public MyPriorityQueue(Comparator<T> comparator, int capacity) {
        if (capacity > MAX_CAPACITY) {
            throw new IllegalArgumentException();
        }
        this.comparator = comparator;
        this.queue = (T[]) new Object[capacity];
        this.size = 0;
    }

    @Override
    public void enqueue(T item) {
        if (item == null) {
            throw new IllegalArgumentException();
        }
        if (size >= queue.length) {
            if (queue.length >= MAX_CAPACITY) {
                throw new IllegalStateException("PriorityQueue is full");
            }
            growArray();
        }

        int insertPos = findInsertPosition(item);
        for (int i = size; i > insertPos; i--) {
            queue[i] = queue[i - 1];
        }
        queue[insertPos] = item;
        size++;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        T item = queue[0];
        for (int i = 0; i < size - 1; i++) {
            queue[i] = queue[i + 1];
        }
        queue[size - 1] = null;
        size--;
        return item;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return queue[0];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Object[] toArray() {
        Object[] result = new Object[size];
        System.arraycopy(queue, 0, result, 0, size);
        return result;
    }

    private int findInsertPosition(T item) {
        int left = 0;
        int right = size;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (comparator.compare(item, queue[mid]) < 0) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    @SuppressWarnings("unchecked")
    private void growArray() {
        int newCapacity = Math.min(queue.length * 2, MAX_CAPACITY);
        T[] newQueue = (T[]) new Object[newCapacity];
        System.arraycopy(queue, 0, newQueue, 0, size);
        queue = newQueue;
    }
}