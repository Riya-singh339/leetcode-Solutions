import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Create graphs
        List<Set<Integer>> groupGraph = new ArrayList<>();
        List<Set<Integer>> itemGraph = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupGraph.add(new HashSet<>());
        }

        for (int i = 0; i < n; i++) {
            itemGraph.add(new HashSet<>());
        }

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        // Build graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                int u = group[prev];
                int v = group[i];

                if (u != v) {
                    if (groupGraph.get(u).add(v)) {
                        groupIndegree[v]++;
                    }
                } else {
                    if (itemGraph.get(prev).add(i)) {
                        itemIndegree[i]++;
                    }
                }
            }
        }

        // Topological sort of groups
        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree, m);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Topological sort of items
        List<Integer> itemOrder =
            topoSort(itemGraph, itemIndegree, n);

        if (itemOrder.size() != n) {
            return new int[0];
        }

        // Store sorted items group-wise
        List<List<Integer>> itemsByGroup =
            new ArrayList<>();

        for (int i = 0; i < m; i++) {
            itemsByGroup.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            itemsByGroup.get(group[item]).add(item);
        }

        // Construct final answer
        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : itemsByGroup.get(g)) {
                result[index++] = item;
            }
        }

        return result;
    }

    // Kahn's Algorithm
    private List<Integer> topoSort(
        List<Set<Integer>> graph,
        int[] indegree,
        int size) {

        Queue<Integer> q = new LinkedList<>();
        List<Integer> order = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        while (!q.isEmpty()) {

            int node = q.poll();
            order.add(node);

            for (int next : graph.get(node)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return order;
    }
}