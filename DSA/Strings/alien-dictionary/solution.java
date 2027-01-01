import java.util.*;

class Solution {
    public String findOrder(String[] words) {
        boolean[][] graph = new boolean[26][26];
        int[] indegree = new int[26];
        boolean[] present = new boolean[26];

        int count = 0;

        // Identify all unique characters
        for (String word : words) {
            for (char ch : word.toCharArray()) {
                if (!present[ch - 'a']) {
                    present[ch - 'a'] = true;
                    count++;
                }
            }
        }

        // Build directed graph
        for (int i = 0; i < words.length - 1; i++) {
            String a = words[i];
            String b = words[i + 1];

            int len = Math.min(a.length(), b.length());
            int j = 0;

            while (j < len && a.charAt(j) == b.charAt(j)) {
                j++;
            }

            if (j == len) {
                if (a.length() > b.length()) {
                    return "";
                }
            } else {
                int u = a.charAt(j) - 'a';
                int v = b.charAt(j) - 'a';

                if (!graph[u][v]) {
                    graph[u][v] = true;
                    indegree[v]++;
                }
            }
        }

        // Topological sorting using Kahn's algorithm
        Queue<Integer> queue = new PriorityQueue<>();

        for (int i = 0; i < 26; i++) {
            if (present[i] && indegree[i] == 0) {
                queue.offer(i);
            }
        }

        StringBuilder result = new StringBuilder();

        while (!queue.isEmpty()) {
            int u = queue.poll();
            result.append((char) (u + 'a'));

            for (int v = 0; v < 26; v++) {
                if (graph[u][v]) {
                    indegree[v]--;

                    if (indegree[v] == 0) {
                        queue.offer(v);
                    }
                }
            }
        }

        // Cycle detection
        if (result.length() != count) {
            return "";
        }

        return result.toString();
    }
}