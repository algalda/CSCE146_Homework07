public class sheepHeap<T extends Comparable<T>> {
    private T[] heap;
    private int lastIndex; // index of first null slot; also element count

    public sheepHeap(int capacity) {
        init(capacity);
    }

    private void init(int capacity) {
        if (capacity > 0) {
            this.lastIndex = 0;
            this.heap = (T[]) new Comparable[capacity];
        }
    }

    public void insert(T value) {
        if (lastIndex >= heap.length) {
            return;
        }
        heap[lastIndex] = value;
        lastIndex++;
        heapifyUp();
    }

    public T extractMin() { //
        if (lastIndex == 0) {
            return null;
        }
        T min = heap[0];
        heap[0] = heap[lastIndex - 1];
        heap[lastIndex - 1] = null;
        lastIndex--;
        heapifyDown();
        return min;
    }

    private void heapifyUp() {
        int index = lastIndex - 1; // newly inserted element
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            if (heap[index].compareTo(heap[parentIndex]) < 0) {
                swap(index, parentIndex);
                index = parentIndex;
            } else {
                break;
            }
        }
    }

    private void heapifyDown() {
        int index = 0;
        while (index < lastIndex) {
            int leftChildIndex = 2 * index + 1;
            int rightChildIndex = 2 * index + 2;
            int smallestIndex = index;

            if (leftChildIndex < lastIndex && heap[leftChildIndex].compareTo(heap[smallestIndex]) < 0) {
                smallestIndex = leftChildIndex;
            }
            if (rightChildIndex < lastIndex && heap[rightChildIndex].compareTo(heap[smallestIndex]) < 0) {
                smallestIndex = rightChildIndex;
            }
            if (smallestIndex != index) {
                swap(index, smallestIndex);
                index = smallestIndex;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        T temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    public int getSize() {
        return lastIndex;
    }

    public boolean isEmpty() {
        return lastIndex == 0;
    }

    public T delete() {
        if (lastIndex == 0) {
            return null;
        }
        T ret = heap[lastIndex - 1];
        heap[lastIndex - 1] = null;
        lastIndex--;
        heapifyDown();
        return ret;
    }
}
