class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int n = pairs.length;
        Map<Integer, List<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> deg = new HashMap<>();
        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);
            deg.merge(p[0], 1, Integer::sum);
            deg.merge(p[1], -1, Integer::sum);
        }
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : deg.entrySet()) {
            if (e.getValue() == 1) {
                start = e.getKey();
                break;
            }
        }
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        int[] path = new int[n + 1];
        int idx = n;
        while (!stack.isEmpty()) {
            int u = stack.peek();
            List<Integer> list = adj.get(u);
            if (list != null && !list.isEmpty()) {
                stack.push(list.remove(list.size() - 1));
            } else {
                path[idx--] = stack.pop();
            }
        }
        int[][] res = new int[n][2];
        for (int i = 0; i < n; i++) {
            res[i][0] = path[i];
            res[i][1] = path[i + 1];
        }
        return res;
    }
}