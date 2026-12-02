
class Solution {

    int find(int parent[], int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    void union(int parent[], int a, int b) {
        int x = find(parent, a);
        int y = find(parent, b);

        if (x != y) {
            parent[y] = x;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        int parent[] = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

       
        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            union(parent, a, b);
        }

        
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {

            int root = find(parent, i);

            map.putIfAbsent(root, new PriorityQueue<>());

            map.get(root).offer(s.charAt(i));
        }

        
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {

            int root = find(parent, i);

            ans.append(map.get(root).poll());
        }

        return ans.toString();
    }
}
