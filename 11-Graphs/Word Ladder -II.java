
import java.util.*;

class Solution {
    public List<List<String>> findLadders(
            String beginWord,
            String endWord,
            List<String> wordList) {

        List<List<String>> result = new ArrayList<>();

        Set<String> wordSet = new HashSet<>(wordList);

        if (!wordSet.contains(endWord)) {
            return result;
        }

        Map<String, List<String>> parents = new HashMap<>();
        Set<String> visited = new HashSet<>();

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        visited.add(beginWord);

        boolean found = false;

        while (!queue.isEmpty() && !found) {

            int size = queue.size();
            Set<String> levelVisited = new HashSet<>();

            for (int i = 0; i < size; i++) {

                String word = queue.poll();
                char[] chars = word.toCharArray();

                for (int j = 0; j < chars.length; j++) {

                    char original = chars[j];

                    for (char c = 'a'; c <= 'z'; c++) {

                        if (c == original) continue;

                        chars[j] = c;
                        String next = new String(chars);

                        if (wordSet.contains(next)
                                && !visited.contains(next)) {

                            parents.computeIfAbsent(
                                    next, k -> new ArrayList<>()
                            ).add(word);

                            if (levelVisited.add(next)) {
                                queue.offer(next);
                            }

                            if (next.equals(endWord)) {
                                found = true;
                            }
                        }
                    }

                    chars[j] = original;
                }
            }

            visited.addAll(levelVisited);
        }

        if (found) {
            List<String> path = new ArrayList<>();
            path.add(endWord);

            backtrack(endWord, beginWord, parents, path, result);
        }

        return result;
    }

    private void backtrack(
            String word,
            String beginWord,
            Map<String, List<String>> parents,
            List<String> path,
            List<List<String>> result) {

        if (word.equals(beginWord)) {
            List<String> sequence = new ArrayList<>(path);
            Collections.reverse(sequence);
            result.add(sequence);
            return;
        }

        for (String parent : parents.getOrDefault(
                word, Collections.emptyList())) {

            path.add(parent);

            backtrack(parent, beginWord, parents, path, result);

            path.remove(path.size() - 1);
        }
    }
}
