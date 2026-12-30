class Solution {
    public static int getMaxArea(int arr[]) {
        int n = arr.length;
        int[] stack = new int[n];
        int top = -1;

        long maxArea = 0;

        for (int i = 0; i <= n; i++) {
            int currHeight = (i == n) ? 0 : arr[i];

            while (top != -1 && arr[stack[top]] >= currHeight) {
                int height = arr[stack[top--]];

                int width;
                if (top == -1) {
                    width = i;
                } else {
                    width = i - stack[top] - 1;
                }

                long area = (long) height * width;
                maxArea = Math.max(maxArea, area);
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        return (int) maxArea;
    }
}