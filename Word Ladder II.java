import java.util.*;

public class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        List<List<String>> res = new ArrayList<>();
        if (!dict.contains(endWord)) return res;

        // Step 1: BFS to build adjacency map
        Map<String, List<String>> adj = new HashMap<>();
        Map<String, Integer> dist = new HashMap<>();
        bfs(beginWord, endWord, dict, adj, dist);

        // Step 2: DFS to build all paths
        List<String> path = new ArrayList<>();
        path.add(beginWord);
        dfs(beginWord, endWord, adj, dist, path, res);
        return res;
    }

    private void bfs(String begin, String end, Set<String> dict, Map<String, List<String>> adj, Map<String, Integer> dist) {
        Queue<String> queue = new LinkedList<>();
        queue.offer(begin);
        dist.put(begin, 0);

        while (!queue.isEmpty()) {
            String word = queue.poll();
            for (String nei : getNeighbors(word, dict)) {
                adj.computeIfAbsent(word, k -> new ArrayList<>()).add(nei);
                if (!dist.containsKey(nei)) {
                    dist.put(nei, dist.get(word) + 1);
                    queue.offer(nei);
                }
            }
        }
    }

    private void dfs(String cur, String end, Map<String, List<String>> adj, Map<String, Integer> dist,
                     List<String> path, List<List<String>> res) {
        if (cur.equals(end)) {
            res.add(new ArrayList<>(path));
            return;
        }
        if (!adj.containsKey(cur)) return;

        for (String nei : adj.get(cur)) {
            if (dist.get(nei) == dist.get(cur) + 1) { // ensure shortest path
                path.add(nei);
                dfs(nei, end, adj, dist, path, res);
                path.remove(path.size() - 1);
            }
        }
    }

    private List<String> getNeighbors(String word, Set<String> dict) {
        List<String> neighbors = new ArrayList<>();
        char[] chars = word.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            char original = chars[i];
            for (char c = 'a'; c <= 'z'; c++) {
                if (c == original) continue;
                chars[i] = c;
                String next = new String(chars);
                if (dict.contains(next)) neighbors.add(next);
            }
            chars[i] = original;
        }
        return neighbors;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        List<String> wordList = Arrays.asList("hot","dot","dog","lot","log","cog");
        System.out.println(sol.findLadders("hit","cog", wordList));
    }
}
