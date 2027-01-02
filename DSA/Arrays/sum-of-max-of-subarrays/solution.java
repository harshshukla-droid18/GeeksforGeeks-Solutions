class Solution {
    public int sumOfMax(int[] arr) {
        int n = arr.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int[] stack = new int[n];
        int top = -1;

        // Previous Greater Element
        for (int i = 0; i < n; i++) {
            while (top >= 0 && arr[stack[top]] <= arr[i]) {
                top--;
            }

            left[i] = (top == -1) ? -1 : stack[top];
            stack[++top] = i;
        }

        top = -1;

        // Next Greater or Equal Element
        for (int i = n - 1; i >= 0; i--) {
            while (top >= 0 && arr[stack[top]] < arr[i]) {
                top--;
            }

            right[i] = (top == -1) ? n : stack[top];
            stack[++top] = i;
        }

        long sum = 0;

        for (int i = 0; i < n; i++) {
            long leftCount = i - left[i];
            long rightCount = right[i] - i;

            sum += (long) arr[i] * leftCount * rightCount;
        }

        return (int) sum;
    }
}