class kStacks {
    int[] arr;
    int[] top;
    int[] next;
    int free;

    kStacks(int n, int k) {
        arr = new int[n];
        top = new int[k];
        next = new int[n];

        // Initially all stacks are empty
        for (int i = 0; i < k; i++) {
            top[i] = -1;
        }

        // Create free list
        for (int i = 0; i < n - 1; i++) {
            next[i] = i + 1;
        }

        next[n - 1] = -1;
        free = 0;
    }

    public void push(int x, int i) {
        if (free == -1) {
            return; // Array is full
        }

        int index = free;
        free = next[index];

        arr[index] = x;
        next[index] = top[i];
        top[i] = index;
    }

    public int pop(int i) {
        if (top[i] == -1) {
            return -1;
        }

        int index = top[i];
        top[i] = next[index];

        next[index] = free;
        free = index;

        return arr[index];
    }
}