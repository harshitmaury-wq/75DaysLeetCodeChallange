class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int[] par = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            par[i] = i;
        }

        // 1. Build connected components using Union-Find
        for (List<Integer> pair : pairs) {
            union(par, rank, pair.get(0), pair.get(1));
        }

        // 2. Group characters into a PriorityQueue (min-heap) per component
        Map<Integer, PriorityQueue<Character>> componentMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = findParent(par, i);
            componentMap.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(s.charAt(i));
        }

        // 3. Reconstruct the string using each index's component root
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int root = findParent(par, i);
            sb.append(componentMap.get(root).poll());
        }

        return sb.toString();
    }

    private int findParent(int[] par, int a) {
        if (par[a] == a) return a;
        return par[a] = findParent(par, par[a]);
    }

    private void union(int[] par, int[] rank, int a, int b) {
        int rootA = findParent(par, a);
        int rootB = findParent(par, b);
        if (rootA == rootB) return;

        if (rank[rootA] > rank[rootB]) {
            par[rootB] = rootA;
        } else if (rank[rootA] < rank[rootB]) {
            par[rootA] = rootB;
        } else {
            par[rootB] = rootA;
            rank[rootA]++;
        }
    }
}
