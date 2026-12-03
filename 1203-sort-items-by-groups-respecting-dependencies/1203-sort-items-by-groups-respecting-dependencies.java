import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Assign separate groups to -1 items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m;
                m++;
            }
        }

        // Step 2: Create two graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Step 3: Build graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {

                    // Same group: item dependency
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;

                } else {

                    // Different groups: group dependency
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Store items group-wise
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int i = 0; i 
        < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        
        List<Integer> groupOrder = topoSort(
            groupGraph, groupIndegree, getAllNodes(m)
        );

        if (groupOrder.size() != m) {
            return new int[0];
        }

        
        List<Integer> answer = new ArrayList<>();

        for (int g : groupOrder) {

            List<Integer> items = groupItems.get(g);

            List<Integer> itemOrder = topoSort(
                itemGraph, itemIndegree, items
            );

            if (itemOrder.size() != items.size()) {
                return new int[0];
            }

            answer.addAll(itemOrder);
        }

        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = answer.get(i);
        }

        return result;
    }

    
    public List<Integer> topoSort(
        List<List<Integer>> graph,
        int[] indegree,
        List<Integer> nodes
    ) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int node : nodes) {
            if (indegree[node] == 0) {
                queue.add(node);
            }
        }

        while (!queue.isEmpty()) {

            int curr = queue.poll();
            result.add(curr);

            for (int next : graph.get(curr)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.add(next);
                }
            }
        }

        return result;
    }

    
    public List<Integer> getAllNodes(int m) {

        List<Integer> nodes = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            nodes.add(i);
        }

        return nodes;
    }
}