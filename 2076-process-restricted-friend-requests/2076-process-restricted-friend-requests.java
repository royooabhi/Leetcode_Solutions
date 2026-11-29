
class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        int[] parent = new int[n];
        int[] rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = find(parent, requests[i][0]);
            int v = find(parent, requests[i][1]);

            boolean valid = true;

            if (u != v) {
                for (int[] r : restrictions) {
                    int a = find(parent, r[0]);
                    int b = find(parent, r[1]);

                    if ((a == u && b == v) || (a == v && b == u)) {
                        valid = false;
                        break;
                    }
                }
            }

            if (valid) {
                union(parent, rank, u, v);
                ans[i] = true;
            }
        }

        return ans;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    private void union(int[] parent, int[] rank, int x, int y) {
        int rootX = find(parent, x);
        int rootY = find(parent, y);

        if (rootX == rootY) return;

        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }
}
