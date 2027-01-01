class Solution {
    public ArrayList<String> permutation(String s) {
        ArrayList<String> ans = new ArrayList<>();

        char[] arr = s.toCharArray();
        java.util.Arrays.sort(arr);

        int repeat = 1;
        int freq = 1;

        for (int i = 1; i <= arr.length; i++) {
            if (i < arr.length && arr[i] == arr[i - 1]) {
                freq++;
            } else {
                for (int j = 2; j <= freq; j++) {
                    repeat *= j;
                }
                freq = 1;
            }
        }

        do {
            String p = new String(arr);

            for (int i = 0; i < repeat; i++) {
                ans.add(p);
            }

        } while (nextPermutation(arr));

        return ans;
    }

    private boolean nextPermutation(char[] arr) {
        int i = arr.length - 2;

        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }

        if (i < 0) return false;

        int j = arr.length - 1;

        while (arr[j] <= arr[i]) {
            j--;
        }

        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        int l = i + 1;
        int r = arr.length - 1;

        while (l < r) {
            temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
            l++;
            r--;
        }

        return true;
    }
}