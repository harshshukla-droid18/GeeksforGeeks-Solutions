class Solution {
    public char findKthChar(String s, int k) {
        int n = s.length();

        int maxNodes = n * (n + 1) / 2 + 1;

        int[] children = new int[maxNodes * 26];
        int[] depth = new int[maxNodes];
        long[] weight = new long[maxNodes];

        int nodes = 0;

        // Build Trie containing all unique substrings
        for (int i = 0; i < n; i++) {
            int current = 0;

            for (int j = i; j < n; j++) {
                int c = s.charAt(j) - 'a';
                int index = current * 26 + c;

                if (children[index] == 0) {
                    children[index] = ++nodes;
                    depth[nodes] = depth[current] + 1;
                }

                current = children[index];
            }
        }

        // Calculate subtree weights
        for (int i = nodes; i >= 1; i--) {
            long total = depth[i];
            int base = i * 26;

            for (int c = 0; c < 26; c++) {
                int child = children[base + c];

                if (child != 0) {
                    total += weight[child];
                }
            }

            weight[i] = total;
        }

        // Find kth character
        long pos = k;
        int current = 0;

        char[] path = new char[n];

        while (true) {
            int d = depth[current];

            if (pos <= d) {
                return path[(int) pos - 1];
            }

            pos -= d;

            int base = current * 26;
            boolean found = false;

            for (int c = 0; c < 26; c++) {
                int child = children[base + c];

                if (child == 0) {
                    continue;
                }

                if (pos <= weight[child]) {
                    path[depth[child] - 1] = (char) ('a' + c);
                    current = child;
                    found = true;
                    break;
                }

                pos -= weight[child];
            }

            if (!found) {
                return '\0';
            }
        }
    }
}