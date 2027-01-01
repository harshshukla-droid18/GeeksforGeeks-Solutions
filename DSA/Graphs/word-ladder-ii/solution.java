import java.util.*;

class Solution {

    public ArrayList<ArrayList<String>> findSequences(
            String[] words, String s, String e) {

        ArrayList<ArrayList<String>> result = new ArrayList<>();

        HashSet<String> dict = new HashSet<>(Arrays.asList(words));

        if (!dict.contains(e)) {
            return result;
        }

        Queue<String> queue = new LinkedList<>();
        HashMap<String, ArrayList<String>> parents = new HashMap<>();

        queue.offer(s);

        boolean found = false;

        while (!queue.isEmpty() && !found) {

            int size = queue.size();
            HashSet<String> visited = new HashSet<>();

            for (int i = 0; i < size; i++) {

                String word = queue.poll();
                char[] arr = word.toCharArray();

                for (int j = 0; j < arr.length; j++) {

                    char original = arr[j];

                    for (char ch = 'a'; ch <= 'z'; ch++) {

                        if (ch == original) {
                            continue;
                        }

                        arr[j] = ch;
                        String next = new String(arr);

                        if (dict.contains(next)) {

                            parents.putIfAbsent(next, new ArrayList<>());
                            parents.get(next).add(word);

                            if (visited.add(next)) {
                                queue.offer(next);
                            }

                            if (next.equals(e)) {
                                found = true;
                            }
                        }
                    }

                    arr[j] = original;
                }
            }

            // Remove visited words after completing the level
            dict.removeAll(visited);
        }

        if (found) {
            ArrayList<String> path = new ArrayList<>();
            path.add(e);

            dfs(e, s, parents, path, result);
        }

        return result;
    }

    private void dfs(
            String word,
            String start,
            HashMap<String, ArrayList<String>> parents,
            ArrayList<String> path,
            ArrayList<ArrayList<String>> result) {

        if (word.equals(start)) {

            ArrayList<String> sequence = new ArrayList<>(path);
            Collections.reverse(sequence);
            result.add(sequence);

            return;
        }

        if (!parents.containsKey(word)) {
            return;
        }

        for (String parent : parents.get(word)) {

            path.add(parent);

            dfs(parent, start, parents, path, result);

            path.remove(path.size() - 1);
        }
    }
}