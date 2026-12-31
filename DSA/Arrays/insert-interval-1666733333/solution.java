class Solution {
    public ArrayList<ArrayList<Integer>> insertInterval(int[][] intervals, int[] newInterval) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        int start = newInterval[0];
        int end = newInterval[1];
        int i = 0;

        // Add intervals that end before the new interval starts
        while (i < intervals.length && intervals[i][1] < start) {
            ArrayList<Integer> temp = new ArrayList<>();
            temp.add(intervals[i][0]);
            temp.add(intervals[i][1]);
            result.add(temp);
            i++;
        }

        // Merge overlapping intervals
        while (i < intervals.length && intervals[i][0] <= end) {
            start = Math.min(start, intervals[i][0]);
            end = Math.max(end, intervals[i][1]);
            i++;
        }

        // Add merged interval
        ArrayList<Integer> merged = new ArrayList<>();
        merged.add(start);
        merged.add(end);
        result.add(merged);

        // Add remaining intervals
        while (i < intervals.length) {
            ArrayList<Integer> temp = new ArrayList<>();
            temp.add(intervals[i][0]);
            temp.add(intervals[i][1]);
            result.add(temp);
            i++;
        }

        return result;
    }
}