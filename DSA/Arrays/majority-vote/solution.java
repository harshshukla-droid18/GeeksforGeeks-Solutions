class Solution {
    public java.util.ArrayList<Integer> findMajority(int[] arr) {

        int n = arr.length;

        int candidate1 = 0, candidate2 = 0;
        int count1 = 0, count2 = 0;

        // Step 1: Find two possible candidates
        for (int num : arr) {

            if (num == candidate1 && count1 > 0) {
                count1++;
            }
            else if (num == candidate2 && count2 > 0) {
                count2++;
            }
            else if (count1 == 0) {
                candidate1 = num;
                count1 = 1;
            }
            else if (count2 == 0) {
                candidate2 = num;
                count2 = 1;
            }
            else {
                count1--;
                count2--;
            }
        }

        // Step 2: Verify candidates
        count1 = 0;
        count2 = 0;

        for (int num : arr) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
        }

        // Step 3: Store valid results
        java.util.ArrayList<Integer> result = new java.util.ArrayList<>();

        if (count1 > n / 3) {
            result.add(candidate1);
        }

        if (count2 > n / 3) {
            result.add(candidate2);
        }

        java.util.Collections.sort(result);

        return result;
    }
}