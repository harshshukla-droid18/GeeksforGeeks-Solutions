class Solution {
    public double minMaxDist(int[] stations, int k) {
        double low = 0;
        double high = 0;

        for (int i = 1; i < stations.length; i++) {
            high = Math.max(high, stations[i] - stations[i - 1]);
        }

        for (int iter = 0; iter < 100; iter++) {
            double mid = low + (high - low) / 2.0;
            int required = 0;

            for (int i = 1; i < stations.length; i++) {
                double gap = stations[i] - stations[i - 1];

                required += (int) Math.ceil(gap / mid) - 1;

                if (required > k) {
                    break;
                }
            }

            if (required <= k) {
                high = mid;
            } else {
                low = mid;
            }
        }

        return high;
    }
}