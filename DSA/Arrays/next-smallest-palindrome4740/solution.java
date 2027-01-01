class Solution {
    public java.util.ArrayList<Integer> nextPalindrome(int[] arr) {
        int n = arr.length;

        java.util.ArrayList<Integer> ans = new java.util.ArrayList<>();

        // Check whether all digits are 9
        boolean allNine = true;

        for (int x : arr) {
            if (x != 9) {
                allNine = false;
                break;
            }
        }

        if (allNine) {
            ans.add(1);
            for (int i = 0; i < n - 1; i++) {
                ans.add(0);
            }
            ans.add(1);
            return ans;
        }

        int[] num = arr.clone();

        int i = n / 2 - 1;
        int j = (n % 2 == 0) ? n / 2 : n / 2 + 1;

        while (i >= 0 && num[i] == num[j]) {
            i--;
            j++;
        }

        boolean leftSmaller = (i < 0 || num[i] < num[j]);

        // Mirror left half
        while (i >= 0) {
            num[j] = num[i];
            i--;
            j++;
        }

        // Increment middle if required
        if (leftSmaller) {
            int carry = 1;

            if (n % 2 == 1) {
                int mid = n / 2;

                num[mid] += carry;
                carry = num[mid] / 10;
                num[mid] %= 10;

                i = mid - 1;
                j = mid + 1;
            } else {
                i = n / 2 - 1;
                j = n / 2;
            }

            while (i >= 0 && carry > 0) {
                num[i] += carry;
                carry = num[i] / 10;
                num[i] %= 10;

                num[j] = num[i];

                i--;
                j++;
            }
        }

        for (int x : num) {
            ans.add(x);
        }

        return ans;
    }
}