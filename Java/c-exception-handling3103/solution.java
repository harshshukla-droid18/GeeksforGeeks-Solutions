class Solution {
    public int findMin(int a, int b) {
        int sum = a + b;
        int diff = a - b;
        int product = a * b;

        int min = Math.min(sum, Math.min(diff, product));

        if (b != 0) {
            int division = a / b;
            min = Math.min(min, division);
        }

        return min;
    }
}