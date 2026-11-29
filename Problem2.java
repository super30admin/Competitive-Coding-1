// Time Complexity: O(log n) for insert and remove, O(1) for getMin.
// Space Complexity: O(n), as we use an array to store heap elements.

// Approach: Insert the element at the end of the heap and keep swapping
// it with its parent until the min heap property is satisfied.
// To remove the minimum element, replace the root with the last element
// and keep swapping it with its smallest child until the heap is valid.

class MinHeap {
    int[] heap;
    int size;

    public MinHeap(int capacity) {
        heap = new int[capacity];
        size = 0;
    }

    public void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    public void insert(int val) {
        if (size == heap.length) {
            return;
        }

        heap[size] = val;
        int i = size;
        size++;

        while (i > 0) {
            int parent = (i - 1) / 2;

            if (heap[parent] <= heap[i]) {
                break;
            }

            swap(i, parent);
            i = parent;
        }
    }

    public int getMin() {
        if (size == 0) {
            throw new IllegalStateException("Heap is empty");
        }

        return heap[0];
    }

    public int remove() {
        if (size == 0) {
            throw new IllegalStateException("Heap is empty");
        }

        int min = heap[0];
        heap[0] = heap[size - 1];
        size--;

        heapify(0);

        return min;
    }

    public void heapify(int i) {
        while (i < size) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;

            if (left < size && heap[left] < heap[smallest]) {
                smallest = left;
            }

            if (right < size && heap[right] < heap[smallest]) {
                smallest = right;
            }

            if (smallest == i) {
                break;
            }

            swap(i, smallest);
            i = smallest;
        }
    }
}
