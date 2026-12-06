
class Solution {

    Map<Integer, Stack<Integer>> map = new HashMap<>();
    List<int[]> ans = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {

            int u = p[0];
            int v = p[1];

            map.putIfAbsent(u, new Stack<>());
            map.get(u).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {

            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        Collections.reverse(ans);

        return ans.toArray(new int[ans.size()][]);
    }

    void dfs(int node) {

        Stack<Integer> stack = map.get(node);

        while (stack != null && !stack.isEmpty()) {

            int next = stack.pop();

            dfs(next);

            ans.add(new int[]{node, next});
        }
    }
}
